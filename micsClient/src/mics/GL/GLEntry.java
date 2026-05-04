package mics.GL;

import java.awt.*;
import java.awt.event.*;
import java.math.*;
import java.text.*;
import javax.swing.*;
import javax.swing.event.*;
import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jb.util.*;
import com.borland.jbcl.layout.*;
import mics.*;
import micsClient.*;
import datafiles.*;
import tools.*;

public class GLEntry extends TaskInFrame
{
	static Font				Tahoma11		= new Font("Tahoma", 0, 11);

	private boolean			newRecord		= false;
	private float			tDR				= 0;
	private float			tCR				= 0;
	private float			oDR				= 0;
	private float			oCR				= 0;
	DecimalFormat			decFormatter	= new DecimalFormat("###,###,###,###.00");

//Account Chart Master
	private AccountMaster	ChartMaster		= new AccountMaster();
	private ClientProvider	ChartMaster_Provider;

// Open Period Table
	private PeriodsFile		PeriodsTable	= new PeriodsFile();
	private ClientProvider	PeriodsTable_Provider;

//GL Journal Code
	private GLJCode			glJCode			= new GLJCode();
	private ClientProvider	glJCode_Provider;
	private ClientResolver	glJCode_Resolver;

//Query GL Header
	private TableDataSet	QglHeader		= new TableDataSet();
	private ClientProvider	QglHeader_Provider;

//GL Header
	private GLHeader		glHeader		= new GLHeader();
	private ClientProvider	glHeader_Provider;
	private ClientResolver	glHeader_Resolver;

//GL Detail
	private GLDetail		glDetail		= new GLDetail();
	private ClientProvider	glDetail_Provider;
	private ClientResolver	glDetail_Resolver;

	private MicsMenuBar		jMenuBar = new MicsMenuBar(TBProp.tc_CLOSE | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_TABDELETE | TBProp.tc_CANCEL);
	private MicsToolBar		jToolBar = new MicsToolBar(TBProp.tc_CLOSE | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_TABDELETE | TBProp.tc_CANCEL);

//Inquire Items
	private JMenuItem		jmInq_Tran		= new JMenuItem();

//Components
	private BorderLayout	bdrL_Body		= new BorderLayout();
	private XYLayout		xYL_Foot		= new XYLayout();
	private XYLayout		xYL_Head		= new XYLayout();

	private JPanel			jPanel_Head		= new JPanel();
	private JPanel			jPanel_Body		= new JPanel();
	private JPanel			jPanel_Detail	= new JPanel();
	private JPanel			jPanel_Foot		= new JPanel();

	private TableScrollPane tSP_glDetail	= new TableScrollPane();
	private BorderLayout	bdrL_Detail		= new BorderLayout();
	private JdbTable		jdb_glDetail	= new JdbTable();

	private JLabel			jL_New			= new JLabel();
	private JLabel			jL_Status		= new JLabel();
	private JLabel			jL_JCode		= new JLabel();
	private JdbNavComboBox	jdb_JCode		= new JdbNavComboBox();
	private JLabel			jL_Tran			= new JLabel();
	private NumberField		jTF_Tran		= new NumberField();
	private TBLabel			jInq_Tran		= new TBLabel();
	private JLabel			jL_Date			= new JLabel();
	private JdbTextField	jdb_Date		= new JdbTextField();
	private JLabel			jL_Ref			= new JLabel();
	private JdbTextField	jdb_Ref			= new JdbTextField();
	private JLabel			jL_Part			= new JLabel();
	private JScrollPane		jsp_Part		= new JScrollPane();
	private JdbTextArea		jdb_Part		= new JdbTextArea();

	private JLabel			jL_Total		= new JLabel();
	private JTextField		jTF_DR			= new JTextField();
	private JTextField		jTF_CR			= new JTextField();

	public GLEntry()
	{
		try
		{
			jbInit();
			glJCode_Provider = new ClientProvider("select GL_JCODE, GL_JDESC, GL_RECS from GLCode", null);
			glJCode_Resolver = new ClientResolver(glJCode_Provider.getSQLQuery(), null, new String[] {"GL_JCODE"});
			glJCode.setProvider(glJCode_Provider);
			glJCode.setResolver(glJCode_Resolver);
			glJCode.open();

		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void jbInit() throws Exception
	{
		setTitle("General Ledger Entry");
		setBounds(0, 0, 540, 360);
		setIconifiable(true);
		setMaximizable(true);
		setResizable(true);
		setClosable(true);
		setJMenuBar(jMenuBar);
		addInternalFrameListener(new InternalFrameAdapter()
		{
			public void internalFrameClosing(InternalFrameEvent e)
			{
				this_internalFrameClosing(e);
				System.gc();
			}
		});

// Chart of Acounts Master
		ChartMaster.setColumns(new Column[] {ChartMaster.AC_CODE, ChartMaster.AC_NAME});

// GL Journal Codes
		glJCode.setSort(new SortDescriptor("", new String[] {"GL_JDESC"}, new boolean[] {false, }, null, 0));
		glJCode.setColumns(new Column[] {glJCode.GL_JCODE, glJCode.GL_JDESC, glJCode.GL_RECS});

// GL Header
		glHeader.GL_JCODE.setPickList(new PickListDescriptor(glJCode, new String[] {"GL_JCODE"}, new String[] {"GL_JDESC"}, new String[] {"GL_JCODE"}, "GL_JDESC", false));
		glHeader.GL_DATE.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void validate(DataSet dataSet, Column column, Variant variant) throws Exception, DataSetException
			{
				GLH_DATE_validate(dataSet, column, variant);
			}
		});

		glHeader.setColumns(new Column[] {glHeader.GL_JCODE, glHeader.GL_TRNO, glHeader.GL_DATE, glHeader.GL_REF, glHeader.GL_PART, glHeader.GL_POST, glHeader.GL_CANCEL});
		glHeader.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void changed(DataSet dataSet, Column column, Variant variant)
			{
				GLData_changed();
			}
		});

// GL Detail
		glDetail.GL_JCODE.setVisible(TriStateProperty.FALSE);
		glDetail.GL_TRNO.setVisible(TriStateProperty.FALSE);
		glDetail.GL_SEQ.setVisible(TriStateProperty.FALSE);
		glDetail.GL_DESC.setEditable(false);
		glDetail.GL_DESC.setWidth(25);
		glDetail.GL_DR.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void changed(DataSet dataSet, Column column, Variant variant)
			{
				GL_DR_changed(dataSet, column, variant);
			}
		});
		glDetail.GL_DR.setWidth(10);
		glDetail.GL_CR.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void changed(DataSet dataSet, Column column, Variant variant)
			{
				GL_CR_changed(dataSet, column, variant);
			}
		});
		glDetail.GL_CR.setWidth(10);
		glDetail.GL_POST.setVisible(TriStateProperty.FALSE);

		glDetail.setColumns(new Column[] {glDetail.GL_JCODE, glDetail.GL_TRNO, glDetail.GL_SEQ, glDetail.GL_ACCT, glDetail.GL_DESC, glDetail.GL_DR, glDetail.GL_CR, glDetail.GL_POST});
		glDetail.addCalcFieldsListener(new CalcFieldsListener()
		{
			public void calcFields(ReadRow readRow, DataRow dataRow, boolean boolean1)
			{
				glDetail_calcFields(readRow, dataRow, boolean1);
			}
		});
		glDetail.addNavigationListener(new NavigationListener()
		{
			public void navigated(NavigationEvent e)
			{
				glDetail_navigated(e);
			}
		});
		glDetail.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void changed(DataSet dataSet, Column column, Variant variant)
			{
				GLData_changed();
			}
		});
		glDetail.addEditListener(new EditAdapter()
		{
			public void deleting(DataSet dataSet) throws Exception
			{
				glDetail_deleting(dataSet);
			}
		});

// Menu Bar
		jMenuBar.jFile_Save.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jFile_Save_actionPerformed(e);
			}
		});

		jMenuBar.jFile_Print.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jFile_Print_actionPerformed(e);
			}
		});

		jMenuBar.jFile_Close.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jFile_Close_actionPerformed(e);
			}
		});

		jMenuBar.jEdit_Reset.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_Reset_actionPerformed(e);
			}
		});

		jMenuBar.jEdit_Add.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_Add_actionPerformed(e);
			}
		});

		jMenuBar.jEdit_Insert.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_Insert_actionPerformed(e);
			}
		});

		jMenuBar.jEdit_TabDelete.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_TabDelete_actionPerformed(e);
			}
		});

		jMenuBar.jEdit_Cancel.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_Cancel_actionPerformed(e);
			}
		});

//Tool Bar
		jToolBar.tbSave.setEnabled(false);
		jToolBar.setAction(jToolBar.tbClose,		jMenuBar.jFile_Close);
		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save);
		jToolBar.setAction(jToolBar.tbReset,		jMenuBar.jEdit_Reset);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete);
		jToolBar.setAction(jToolBar.tbCancel,		jMenuBar.jEdit_Cancel);

//Inquire Components
		Functions.setToolBar(getClass(), jInq_Tran, "Search GL Number", jmInq_Tran, "inquire.gif", true );
		jInq_Tran.addMouseListener(new IconBox());
		jInq_Tran.setPreferredSize(new Dimension(20, 20));
		jmInq_Tran.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Inq_Tran();
			}
		});

//Components
		jL_New.setIcon(new ImageIcon(getClass().getResource("/mics/resources/toolbars/new.gif")));
		jL_New.setVisible(false);

		jL_Status.setFont(Tahoma11);
		jL_Status.setForeground(Color.red);
		jL_Status.setVisible(false);

		jL_JCode.setFont(Tahoma11);
		jL_JCode.setText("Journal Code :");
		jdb_JCode.setFont(Tahoma11);
		jdb_JCode.setColumnName("GL_JDESC");
		jdb_JCode.setDataSet(glJCode);

		jL_Tran.setFont(Tahoma11);
		jL_Tran.setText("Transaction :");
		jTF_Tran.setFont(new Font("Tahoma", Font.BOLD, 11));
		jTF_Tran.setHorizontalAlignment(SwingConstants.RIGHT);
		jTF_Tran.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_Tran.setPreferredSize(new Dimension(64, 20));
		jTF_Tran.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jTF_Tran_actionPerformed(e);
			}
		});
		jTF_Tran.addKeyListener(new KeyAdapter()
		{
			public void keyPressed(KeyEvent e)
			{
				jTF_Tran_keyPressed(e);
			}
		});

		jL_Date.setFont(Tahoma11);
		jL_Date.setText("Date :");
		jdb_Date.setPreferredSize(new Dimension(64, 20));
		jdb_Date.setFont(Tahoma11);
		jdb_Date.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_Date.setColumnName("GL_DATE");
		jdb_Date.setDataSet(glHeader);
		jdb_Date.setEnabled(false);

		jL_Ref.setFont(Tahoma11);
		jL_Ref.setText("Reference :");
		jdb_Ref.setFont(Tahoma11);
		jdb_Ref.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_Ref.setColumnName("GL_REF");
		jdb_Ref.setDataSet(glHeader);
		jdb_Ref.setEnabled(false);

		jL_Part.setFont(Tahoma11);
		jL_Part.setText("Particulars :");
		jdb_Part.setBorder(null);
		jdb_Part.setFont(Tahoma11);
		jdb_Part.setColumnName("GL_PART");
		jdb_Part.setDataSet(glHeader);
		jdb_Part.setEnabled(false);
		jsp_Part.setBorder(BorderFactory.createLoweredBevelBorder());
		jsp_Part.getViewport().add(jdb_Part);

		jPanel_Head.setPreferredSize(new Dimension(575, 138));
		jPanel_Head.setLayout(xYL_Head);
		jPanel_Head.setBorder(BorderFactory.createEtchedBorder());
		jPanel_Head.setMinimumSize(new Dimension(78, 21));

		jdb_glDetail.setFont(Tahoma11);
		jdb_glDetail.setDataSet(glDetail);
		jdb_glDetail.addFocusListener(new FocusAdapter()
		{
			public void focusLost(FocusEvent e)
			{
				jdb_glDetail_focusLost(e);
			}

			public void focusGained(FocusEvent e)
			{
				jdb_glDetail_focusGained(e);
			}
		});
		jdb_glDetail.addKeyListener(new KeyAdapter()
		{
			public void keyPressed(KeyEvent e)
			{
				jdb_glDetail_keyPressed(e);
			}
		});

		tSP_glDetail.getViewport().add(jdb_glDetail);
		tSP_glDetail.setBorder(null);

		jPanel_Detail.setBorder(BorderFactory.createEtchedBorder());
		jPanel_Detail.setLayout(bdrL_Detail);
		jPanel_Detail.add(tSP_glDetail, BorderLayout.CENTER);
		jPanel_Head.add(jL_JCode,	new XYConstraints(5, 3, 70, -1));
		jPanel_Head.add(jL_Ref,		new XYConstraints(18, 47, -1, -1));
		jPanel_Head.add(jL_Part,	new XYConstraints(18, 68, -1, -1));
		jPanel_Head.add(jL_New,		new XYConstraints(173, 25, -1, -1));
		jPanel_Head.add(jL_Status,  new XYConstraints(305, 1, -1, -1));

		jL_Total.setFont(Tahoma11);
		jL_Total.setText("Total :");

		jTF_DR.setFont(Tahoma11);
		jTF_DR.setBackground(Color.white);
		jTF_DR.setHorizontalAlignment(SwingConstants.RIGHT);
		jTF_DR.setEditable(false);

		jTF_CR.setFont(Tahoma11);
		jTF_CR.setBackground(Color.white);
		jTF_CR.setHorizontalAlignment(SwingConstants.RIGHT);
		jTF_CR.setEditable(false);

		jPanel_Foot.setBackground(Color.white);
		jPanel_Foot.setBorder(BorderFactory.createEtchedBorder());
		jPanel_Foot.setLayout(xYL_Foot);
		jPanel_Foot.add(jL_Total,	new XYConstraints(297, 3, -1, -1));
		jPanel_Foot.add(jTF_DR,		new XYConstraints(329, 0, 90, -1));
		jPanel_Foot.add(jTF_CR,		new XYConstraints(419, 0, 93, -1));

		jPanel_Body.setLayout(bdrL_Body);
		jPanel_Body.add(jPanel_Head, BorderLayout.NORTH);
		jPanel_Body.add(jPanel_Detail, BorderLayout.CENTER);
		jPanel_Body.add(jPanel_Foot, BorderLayout.SOUTH);

		getContentPane().add(jToolBar, BorderLayout.NORTH);
		getContentPane().add(jPanel_Body, BorderLayout.CENTER);
		jPanel_Head.add(jdb_Ref, new XYConstraints(77, 46, 395, -1));
		jPanel_Head.add(jsp_Part, new XYConstraints(77, 67, 395, 66));
		jPanel_Head.add(jTF_Tran, new XYConstraints(77, 23, 71, -1));
		jPanel_Head.add(jL_Tran, new XYConstraints(12, 26, -1, -1));
		jPanel_Head.add(jInq_Tran, new XYConstraints(149, 23, -1, -1));
		jPanel_Head.add(jL_Date, new XYConstraints(208, 26, -1, -1));
		jPanel_Head.add(jdb_Date, new XYConstraints(239, 23, 73, -1));
		jPanel_Head.add(jdb_JCode, new XYConstraints(77, 1, 235, 19));
	}

	private void jTF_Tran_actionPerformed(ActionEvent e)
	{
		newRecord = false;

		if (glHeader.isOpen() || glDetail.isOpen())
		{
			glHeader.cancel();
			glDetail.cancel();
		}

		if (jTF_Tran.getText().trim().length() == 0)
			newRecord = true;

		if (newRecord)
		{
			if (!CheckGLNumber())
				return;

			jTF_Tran.setDisabledTextColor(Color.green);
		}

		glHeader.close();
		glHeader_Provider = new ClientProvider
		(
			"select GL_JCODE, GL_TRNO, GL_DATE, GL_REF, GL_PART, GL_POST, GL_CANCEL from glHeader"
			+ " where GL_JCODE = '" + glJCode.getString("GL_JCODE").trim() + "'"
			+ " and GL_TRNO = " + (newRecord ? "0" : jTF_Tran.getText()), null
		);
		glHeader_Resolver = new ClientResolver(glHeader_Provider.getSQLQuery(), null, new String[] {"GL_JCODE", "GL_TRNO"});
		glHeader.setProvider(glHeader_Provider);
		glHeader.setResolver(glHeader_Resolver);
		glHeader.open();

		glDetail.close();
		glDetail_Provider = new ClientProvider
		(
			"select GL_JCODE, GL_TRNO, GL_SEQ, GL_ACCT, GL_DR, GL_CR, GL_POST from glDetail"
			+ " where GL_JCODE = '" + glJCode.getString("GL_JCODE").trim() + "'"
			+ " and GL_TRNO = " + (newRecord ? "0" : jTF_Tran.getText())
			+ " order by GL_SEQ", null
		);
		glDetail_Resolver = new ClientResolver(glDetail_Provider.getSQLQuery(), null, new String[] {"GL_JCODE", "GL_TRNO", "GL_SEQ"});
		glDetail.setProvider(glDetail_Provider);
		glDetail.setResolver(glDetail_Resolver);
		glDetail.open();

		if (!glHeader.inBounds())
		{
			jL_New.setVisible(true);

			glHeader.insertRow(false);
			glDetail.insertRow(false);

			jdb_JCode.setEnabled(false);
			jTF_Tran.setEnabled(false);
			jTF_Tran.setDisabledTextColor(Color.green);
			jInq_Tran.setEnabled(false);
		}
		if (glHeader.getByte("GL_CANCEL") == 0 && glHeader.getByte("GL_POST") == 0)
		{
			jMenuBar.jEdit_Cancel.setEnabled(true);
			jToolBar.tbCancel.setEnabled(true);
		}
		else
		{
			if (glHeader.getByte("GL_CANCEL") == 1)
				jL_Status.setText("Cancelled");
			else if (glHeader.getByte("GL_POST") == 1)
				jL_Status.setText("Posted");

			jL_Status.setVisible(true);
		}

		if (!jL_Status.isVisible())
		{
			jdb_Date.setEnabled(true);
			jdb_Ref.setEnabled(true);
			jdb_Part.setEnabled(true);

			jdb_Date.requestFocus();
		}
		tDR = tCR = 0;
		if (!newRecord)
		{
			glDetail.first();
			while (glDetail.inBounds())
			{
				tDR += glDetail.getFloat("GL_DR");
				tCR += glDetail.getFloat("GL_CR");
				glDetail.next();
			}
			glDetail.first();
		}
		showTotals();

		jMenuBar.jEdit_Reset.setEnabled(true);
		jToolBar.tbReset.setEnabled(true);
	}

	private boolean CheckGLNumber()
	{

		jTF_Tran.setText(new BigDecimal((glJCode.getInt("GL_RECS") + 1)).toString());

		QglHeader.close();
		QglHeader.setProvider(null);
		QglHeader_Provider = new ClientProvider
		(
			"select GL_JCODE, GL_TRNO from glHeader"
			+ " where GL_JCODE = '" + glJCode.getString("GL_JCODE").trim() + "'"
			+ " and GL_TRNO = " + jTF_Tran.getText(), null
		);
		QglHeader.setProvider(QglHeader_Provider);
		QglHeader.open();
		if (QglHeader.inBounds())
		{
			Functions.LastNoErrMessage("Last " + glJCode.getString("GL_JDESC").trim() + " Number already in file!!!");
			return false;
		}
		return true;
	}

	private void Inq_Tran()
	{
		QueryDialog QFrame = new QueryDialog();
		QFrame.setCaption("Search GL " + glJCode.getString("GL_JDESC").trim());
		QFrame.setQueryFile("GeneralLedger");
		QFrame.setReturnField("GL_TRNO");
		if (QFrame.ExecuteQuery())
		{
			QFrame.show();
			if(QFrame.modalResult)
			{
				jTF_Tran.requestFocus();
				jTF_Tran.setText(QFrame.getReturnValue());
			}
		}
		QFrame.dispose();
	}

	private void Inq_Acct()
	{
		QueryDialog QFrame = new QueryDialog();
		QFrame.setCaption("Search Account Chart");
		QFrame.setQueryFile("AccountChart");
		QFrame.setReturnField("AC_CODE");
		if (QFrame.ExecuteQuery())
		{
			QFrame.show();
			if(QFrame.modalResult)
			{
				jdb_glDetail.requestFocus();
				glDetail.setString("GL_ACCT", QFrame.getReturnValue());
			}
		}
		QFrame.dispose();
	}

	private boolean GLedger_Save()
	{
		try
		{
			if (tDR != tCR)
				throw new Exception("Transaction is not Balanced!");

			jTF_Tran.grabFocus();
			glHeader.validate();
			if (newRecord)
			{
				if (CheckGLNumber())
				{
					glJCode.setInt("GL_RECS", new Integer(jTF_Tran.getText()).intValue());
					glJCode.post();
					glJCode.saveChanges();

					glHeader.setString("GL_JCODE", glJCode.getString("GL_JCODE"));
					glHeader.setBigDecimal("GL_TRNO", new BigDecimal(glJCode.getInt("GL_RECS")));
					glHeader.post();
				}
			}
			glHeader.saveChanges();

			glDetail.first();
			int recCnt = 0;
			while (glDetail.inBounds())
			{
				glDetail.setString("GL_JCODE", glJCode.getString("GL_JCODE"));
				glDetail.setBigDecimal("GL_TRNO", glHeader.getBigDecimal("GL_TRNO"));
				glDetail.setInt("GL_SEQ", ++recCnt);
				glDetail.post();
				glDetail.next();
			}
			glDetail.saveChanges();

			jMenuBar.jFile_Save.setEnabled(false);
			jToolBar.tbSave.setEnabled(false);

			return true;
		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
		return false;
	}

	private void jTF_Tran_keyPressed(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_F2)
			Inq_Tran();
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		if (GLedger_Save())
			jEdit_Reset_actionPerformed(e);
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repGLEntry");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		doDefaultCloseAction();
	}

	private void jEdit_Reset_actionPerformed(ActionEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			if (Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
				GLedger_Save();
		}

		glJCode.refresh();

		glHeader.cancel();
		glHeader.close();
		glHeader.empty();

		glDetail.cancel();
		glDetail.close();
		glDetail.empty();

		glJCode.refresh();

		jdb_JCode.setEnabled(true);
		jTF_Tran.setEnabled(true);
		jTF_Tran.setDisabledTextColor(Color.gray);
		jInq_Tran.setEnabled(true);

		jL_Status.setVisible(false);
		jL_New.setVisible(false);

		jMenuBar.jEdit_Cancel.setEnabled(false);
		jToolBar.tbCancel.setEnabled(false);

		jMenuBar.jEdit_Reset.setEnabled(false);
		jToolBar.tbReset.setEnabled(false);

		tDR = tCR = 0;
		oDR = oCR = 0;
		newRecord = false;

		jTF_DR.setText(null);
		jTF_CR.setText(null);

		jTF_Tran.setText(null);
		jTF_Tran.requestFocus();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		glDetail.last();
		glDetail.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		glDetail.insertRow(true);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		glDetail.deleteRow();
	}

	private void jEdit_Cancel_actionPerformed(ActionEvent e)
	{
		if (Functions.ConfirmMessage(getTitle(), "Do you really want to cancel this Transaction?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
		{
			glHeader.setByte("GL_CANCEL", (byte) 1);
			glHeader.saveChanges();
			glDetail.saveChanges();
			jEdit_Reset_actionPerformed(e);
		}
	}

	private void this_internalFrameClosing(InternalFrameEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			if (Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
				GLedger_Save();
		}
		jMenuBar.jFile_Save.setEnabled(false);
	}

	private void jdb_glDetail_keyPressed(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_F2)
			Inq_Acct();
	}

	private void jdb_glDetail_focusLost(FocusEvent e)
	{
		setTB(false);
	}

	private void jdb_glDetail_focusGained(FocusEvent e)
	{
		setTB(true);
	}

	private void setTB(boolean sw)
	{
		jMenuBar.jEdit_Add.setEnabled(sw);
		jToolBar.tbAdd.setEnabled(sw);

		jMenuBar.jEdit_TabDelete.setEnabled(sw);
		jToolBar.tbDelete.setEnabled(sw);

		jMenuBar.jEdit_Insert.setEnabled(sw);
		jToolBar.tbInsert.setEnabled(sw);

		if (glHeader.isOpen())
		{
			if (!(glHeader.getByte("GL_CANCEL") == 0) || !(glHeader.getByte("GL_POST") == 0))
			{
				jMenuBar.jEdit_Cancel.setEnabled(sw);
				jToolBar.tbCancel.setEnabled(sw);
			}
		}
	}

	private void GLH_DATE_validate(DataSet dataSet, Column column, Variant variant) throws Exception, DataSetException
	{
		if (variant.isNull())
			throw new Exception("Must enter a Transaction Date!!!");

		BreakDate breakdate = new BreakDate(variant.getDate().toString());
		PeriodsTable.close();
		PeriodsTable.setProvider(null);
		PeriodsTable_Provider = new ClientProvider
		(
			"select OP_MON, OP_STA from PeriodsTable"
			+ " where year(OP_MON) = "  + breakdate.getStrYY()
			+ " and month(OP_MON) = " + breakdate.getStrMM(), null
		);
		PeriodsTable.setProvider(PeriodsTable_Provider);
		PeriodsTable.open();

		if (!PeriodsTable.inBounds())
			throw new Exception("Invalid Date!!! Not in Periods Table!");

		if (PeriodsTable.getString("OP_STA").equals("*"))
			throw new Exception("Date not open to entry!");

		if (PeriodsTable.getString("OP_STA").equals("C"))
			throw new Exception("Period already closed!");
	}

	private void showTotals()
	{
		if (tDR != tCR)
		{
			jTF_DR.setForeground(Color.red);
			jTF_CR.setForeground(Color.red);
		}
		else
		{
			jTF_DR.setForeground(Color.black);
			jTF_CR.setForeground(Color.black);
		}
		jTF_DR.setText(decFormatter.format(tDR));
		jTF_CR.setText(decFormatter.format(tCR));
	}

	private void GLData_changed()
	{
		jMenuBar.jFile_Save.setEnabled(true);
		jToolBar.tbSave.setEnabled(true);
	}

	private void glDetail_deleting(DataSet dataSet) throws Exception
	{
		tDR -= dataSet.getFloat("GL_DR");
		tCR -= dataSet.getFloat("GL_CR");
		showTotals();
		GLData_changed();
	}

	private void GL_DR_changed(DataSet dataSet, Column column, Variant variant)
	{
		tDR += variant.getFloat() - oDR;
		oDR = variant.getFloat();
		showTotals();
	}

	private void GL_CR_changed(DataSet dataSet, Column column, Variant variant)
	{
		tCR += variant.getFloat() - oCR;
		oCR = variant.getFloat();
		showTotals();
	}

	private void glDetail_navigated(NavigationEvent e)
	{
		oDR = glDetail.getFloat("GL_DR");
		oCR = glDetail.getFloat("GL_CR");
	}

	private void glDetail_calcFields(ReadRow readRow, DataRow dataRow, boolean boolean1)
	{
		ChartMaster.close();
		ChartMaster.setProvider(null);
		ChartMaster_Provider = new ClientProvider("select AC_NAME from AccountChartMaster where AC_CODE = " +  readRow.getString("GL_ACCT"), null);
		ChartMaster.setProvider(ChartMaster_Provider);
		ChartMaster.open();
		if (ChartMaster.inBounds())
			dataRow.setString("GL_DESC", ChartMaster.getString("AC_NAME"));
		else
			dataRow.setString("GL_DESC", "Invalid Account Code!!!");
	}
}
