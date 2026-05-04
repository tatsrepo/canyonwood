//-- Ok --//
package mics.Tables;

import java.awt.*;
import java.awt.event.*;
import java.math.*;

import javax.swing.*;
import javax.swing.event.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jb.util.*;
import datafiles.*;
import micsClient.*;
import tools.*;

public class TableCodes_Panel extends ConsolidatedPanel
{
	private final String	title				= "Table Code Maintenance";
	private JInternalFrame	callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main			= new BorderLayout();

	static Font				Tahoma11			= new Font("Tahoma", 0, 11);
	DBDisposeMonitor		dBDisposeMonitor	= new DBDisposeMonitor();

//Table Codes (Query)
	private CodeFile		QcodeFile			= new CodeFile();
	private ClientProvider	QcodeFile_Provider;

//Table Codes
	private CodeFile		codeFile			= new CodeFile();
	private ClientProvider	codeFile_Provider;
	private ClientResolver	codeFile_Resolver;

	private MicsToolBar		jToolBar;

// Components
	private JPanel			jPanel_Main			= new JPanel();
	private BorderLayout	bdrL_MainPanel			= new BorderLayout();

	private JPanel			jPanel_Head			= new JPanel();
	private FlowLayout		flowL_Head			= new FlowLayout();

	private JLabel			jL_P_CODE			= new JLabel();
	private JdbNavComboBox	jdbcbP_CODE			= new JdbNavComboBox();

	private TableScrollPane	tableScrollPane		= new TableScrollPane();
	private JdbTable		dbTable				= new JdbTable();

	private Column			param_Code			= new Column();

	public String getTitle()
	{
		return title;
	}

	public TableCodes_Panel(Boolean istask, JInternalFrame frame)
	{
		callerFrame = frame;
		isTask		= istask.booleanValue();
		try
		{
			jbInit();
		}
		catch(Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void jbInit() throws Exception
	{
		jMenuBar = new MicsMenuBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE);
		jToolBar = new MicsToolBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE);

		setLayout(bdrL_Main);
		dBDisposeMonitor.setDataAwareComponentContainer(this);
		callerFrame.setJMenuBar(jMenuBar);
		callerFrame.addInternalFrameListener(new InternalFrameAdapter()
		{
			public void internalFrameClosing(InternalFrameEvent e)
			{
				this_internalFrameClosing(e);
			}
			public void internalFrameActivated(InternalFrameEvent e)
			{
				this_internalFrameActivated(e);
			}
		});
// Parameter Row
		param_Code.setColumnName("code");
		param_Code.setDataType(Variant.BIGDECIMAL);

// Primary Code (codeFile)
		QcodeFile.setColumns(new Column[] {QcodeFile.P_CODE2, QcodeFile.P_DESC});
		QcodeFile_Provider = new ClientProvider("select P_CODE2, P_DESC from codeFile where P_CODE1 = 0 order by P_DESC");
		QcodeFile.setProvider(QcodeFile_Provider);
		QcodeFile.open();

// Secondary Code (codeFile)
		codeFile.P_CODE1.setVisible(TriStateProperty.FALSE);
		codeFile.P_CODE2.setWidth(12);
		codeFile.P_DESC.setWidth(30);
		codeFile.P_DATA.setWidth(5);
		codeFile.P_SELE.setWidth(5);
		codeFile.P_ACCT.setWidth(12);
		codeFile.setColumns(new Column[]
		{
			codeFile.P_CODE1,
			codeFile.P_CODE2,
			codeFile.P_DESC,
			codeFile.P_DATA,
			codeFile.P_SELE,
			codeFile.P_ACCT
		});
		codeFile.setSort(new SortDescriptor("", new String[] {"P_CODE2"}, new boolean[] {false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED));
		codeFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				codeFile_dataChanged(e);
			}
		});
		codeFile.addEditListener(new EditAdapter()
		{
			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
			{
				codeFile_adding(dataSet, newRow);
			}
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				codeFile_updateError(dataSet, row, ex, response);
			}
		});
		codeFile_Provider = new ClientProvider("select P_CODE1, P_CODE2, P_DESC, P_DATA, P_SELE, P_ACCT from codeFile where P_CODE1 = :code", new Column[] {param_Code});
		codeFile.setProvider(codeFile_Provider);
		codeFile_Resolver = new ClientResolver(codeFile_Provider.getSQLQuery(), new Column[] {param_Code}, new String[] {"P_CODE1", "P_CODE2"});
		codeFile.setResolver(codeFile_Resolver);

// Menu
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
		if (!isTask)
		{
			jMenuBar.jFile_Close.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{
					jFile_Close_actionPerformed(e);
				}
			});
		}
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
		jMenuBar.jEditMenu.setEnabled(false);

// ToolBar
		if (!isTask)
			jToolBar.setAction(jToolBar.tbClose,	jMenuBar.jFile_Close,		true);

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print,		true);
		jToolBar.setAction(jToolBar.tbReset,		jMenuBar.jEdit_Reset,		false);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save,		false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add,			false);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert,		false);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete,	false);

// Components
		flowL_Head.setAlignment(FlowLayout.LEFT);
		jPanel_Head.setLayout(flowL_Head);
		jPanel_Head.setBorder(BorderFactory.createEtchedBorder());

		jL_P_CODE.setFont(Tahoma11);
		jL_P_CODE.setText("Primary Code : ");
		jdbcbP_CODE.setMinimumSize(new Dimension(25, 20));

		jdbcbP_CODE.setFont(Tahoma11);
		jdbcbP_CODE.setColumnName("P_DESC");
		jdbcbP_CODE.setDataSet(QcodeFile);
		jdbcbP_CODE.setPreferredSize(new Dimension(300, 24));
		jdbcbP_CODE.addPopupMenuListener(new PopupMenuListener()
		{
			int vType;

			public void popupMenuWillBecomeVisible(PopupMenuEvent e)
			{
				vType = 1;
			}

			public void popupMenuWillBecomeInvisible(PopupMenuEvent e)
			{
				if (vType <= 1)
					jdbcb_ShowCodeFile(e);

				vType = 0;
			}

			public void popupMenuCanceled(PopupMenuEvent e)
			{
				vType = 2;
			}
		});

		jPanel_Head.add(jL_P_CODE);
		jPanel_Head.add(jdbcbP_CODE);

		dbTable.setDataSet(codeFile);
		dbTable.setRowHeaderVisible(false);
		dbTable.setEnabled(false);
		tableScrollPane.getViewport().add(dbTable);

		jPanel_Main.setLayout(bdrL_MainPanel);
		jPanel_Main.add(jPanel_Head, BorderLayout.NORTH);
		jPanel_Main.add(tableScrollPane, BorderLayout.CENTER);

		add(jToolBar, BorderLayout.NORTH);
		add(jPanel_Main, BorderLayout.CENTER);
	}

	public void jdbcb_ShowCodeFile(PopupMenuEvent e)
	{
		String code = QcodeFile.getString("P_CODE2").trim();
		try
		{
			codeFile_Provider.setProvideParams(0, code);
			codeFile_Resolver.setResolveParams(0, code);
			codeFile.refresh();
		}
		catch (DataSetException ex)
		{}

		if (!codeFile.inBounds())
		{
			codeFile.insertRow(false);
			setSave(false);
		}

		jToolBar.tbReset.setEnabled(true);
		jToolBar.tbAdd.setEnabled(true);
		jToolBar.tbInsert.setEnabled(true);
		jToolBar.tbTabDelete.setEnabled(true);

		jMenuBar.jEditMenu.setEnabled(true);
		dbTable.setEnabled(true);
		jdbcbP_CODE.setEnabled(false);
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		saveFile();
		jEdit_Reset_actionPerformed(e);
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repTableCodes");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Reset_actionPerformed(ActionEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			int ans = Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_CANCEL_OPTION);
			if (ans == JOptionPane.CANCEL_OPTION)
				return;
			else if (ans == JOptionPane.YES_OPTION)
				saveFile();
		}
		jToolBar.tbSave.setEnabled(false);
		jToolBar.tbReset.setEnabled(false);
		jToolBar.tbAdd.setEnabled(false);
		jToolBar.tbInsert.setEnabled(false);
		jToolBar.tbTabDelete.setEnabled(false);

		jMenuBar.jFile_Save.setEnabled(false);
		jMenuBar.jEditMenu.setEnabled(false);
		dbTable.setEnabled(false);
		QcodeFile.refresh();
		codeFile.empty();
		jdbcbP_CODE.setEnabled(true);
		jdbcbP_CODE.requestFocus();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		codeFile.last();
		codeFile.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		codeFile.insertRow(true);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		codeFile.deleteRow();
	}

	private void codeFile_adding(DataSet dataset, ReadWriteRow newRow) throws Exception
	{
		newRow.setBigDecimal("P_CODE1", new BigDecimal(QcodeFile.getString("P_CODE2").trim()));
	}

	private void codeFile_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void codeFile_updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void this_internalFrameClosing(InternalFrameEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			if (Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
				saveFile();
		}
		jMenuBar.jFile_Save.setEnabled(false);
	}

	public void this_internalFrameActivated(InternalFrameEvent e)
	{
		codeFile.empty();
	}

	private void saveFile()
	{
		if (codeFile.isOpen())
		{
			codeFile.post();
			codeFile.saveChanges();
			codeFile.resetPendingStatus(true);
			setSave(false);
		}
	}

	private void setSave(boolean sw)
	{
		jMenuBar.jFile_Save.setEnabled(sw);
		jToolBar.tbSave.setEnabled(sw);
	}
}
