package mics.Edit;

import java.awt.*;
import java.awt.event.*;
import java.math.*;

import javax.swing.*;
import javax.swing.event.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jb.util.*;
import com.borland.jbcl.layout.*;
import datafiles.*;
import micsClient.*;
import tools.*;
import mics.*;

public class CustomerMaster_Panel_1 extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;

	DBDisposeMonitor		dBDisposeMonitor= new DBDisposeMonitor();
	static Font				Tahoma10		= new Font("Tahoma", Font.PLAIN, 10);
	static Font				Tahoma11		= new Font("Tahoma", Font.PLAIN, 11);
	static Font				Tahoma11Bold	= new Font("Tahoma", Font.BOLD, 11);

//Customer Master
	private CustomerFile	customerFile	= new CustomerFile();
	private ClientProvider	customerFile_Provider;
	private ClientResolver	customerFile_Resolver;

//Customer Dependents
	private DependentsFile	dependentsFile	= new DependentsFile();
	private ClientProvider	dependentsFile_Provider;
	private ClientResolver	dependentsFile_Resolver;

// Components
	private JPanel			j_CMPanel		= new JPanel();
	private BorderLayout	bdrL_Main		= new BorderLayout();
	private JLabel			jL_BTitle		= new JLabel();
	private JdbTextField	jdb_BTitle		= new JdbTextField();
	private JLabel			jL_BName		= new JLabel();
	private JLabel			jL_BLName		= new JLabel();
	private JdbTextField	jdb_BLName		= new JdbTextField();
	private JLabel			jL_BFName		= new JLabel();
	private JdbTextField	jdb_BFName		= new JdbTextField();
	private JLabel			jL_BMName		= new JLabel();
	private JdbTextField	jdb_BMName		= new JdbTextField();

	private JLabel			jL_BBirth		= new JLabel();
	private JdbTextField	jdb_BBirth		= new JdbTextField();

	private JLabel			jL_BAddr		= new JLabel();
	private JScrollPane		jsp_BAddr		= new JScrollPane();
	private JdbTextArea		jdb_BAddr		= new JdbTextArea();

	private ButtonGroup		mailGroup		= new ButtonGroup();

	private JLabel			jL_MailOpt		= new JLabel();
	private JdbRadioButton	jbtn_MailOpt1	= new JdbRadioButton();
	private JdbRadioButton	jbtn_MailOpt2	= new JdbRadioButton();
	private JdbRadioButton	jbtn_MailOpt3	= new JdbRadioButton();

	private JLabel			jL_BNation		= new JLabel();
	private JdbTextField	jdb_BNation		= new JdbTextField();

	private JLabel			jL_BTIN			= new JLabel();
	private JdbTextField	jdb_BTIN		= new JdbTextField();

	private JLabel			jL_BPassport	= new JLabel();
	private JdbTextField	jdb_BPassport	= new JdbTextField();

	private JLabel			jL_BTel			= new JLabel();
	private JdbTextField	jdb_BTel		= new JdbTextField();

	private JLabel			jL_BCell		= new JLabel();
	private JdbTextField	jdb_BCell		= new JdbTextField();

	private JLabel			jL_BFax			= new JLabel();
	private JdbTextField	jdb_BFax		= new JdbTextField();

	private JLabel			jL_BEMail		= new JLabel();
	private JdbTextField	jdb_BEMail		= new JdbTextField();

	private JLabel			jL_BPosition	= new JLabel();
	private JdbTextField	jdb_BPosition	= new JdbTextField();

	private JLabel			jL_BCompany		= new JLabel();
	private JdbTextField	jdb_BCompany	= new JdbTextField();

	private JLabel			jL_BOAddr		= new JLabel();
	private JScrollPane		jsp_BOAddr		= new JScrollPane();
	private JdbTextArea		jdb_BOAddr		= new JdbTextArea();

	private JLabel			jL_BOTel		= new JLabel();
	private JdbTextField	jdb_BOTel		= new JdbTextField();

	private JLabel			jL_BOCell		= new JLabel();
	private JdbTextField	jdb_BOCell		= new JdbTextField();

	private JLabel			jL_BOFax		= new JLabel();
	private JdbTextField	jdb_BOFax		= new JdbTextField();

	private JLabel			jL_BOEMail		= new JLabel();
	private JdbTextField	jdb_BOEMail		= new JdbTextField();

	private JLabel			jL_Banks		= new JLabel();
	private JScrollPane		jsp_Banks		= new JScrollPane();
	private JdbTextArea		jdb_Banks		= new JdbTextArea();

	private JLabel			jL_Cards		= new JLabel();
	private JScrollPane		jsp_Cards		= new JScrollPane();
	private JdbTextArea		jdb_Cards		= new JdbTextArea();

	private JLabel			jL_STitle		= new JLabel();
	private JdbTextField	jdb_STitle		= new JdbTextField();
	private JLabel			jL_SName		= new JLabel();
	private JLabel			jL_SLName		= new JLabel();
	private JdbTextField	jdb_SLName		= new JdbTextField();
	private JLabel			jL_SFName		= new JLabel();
	private JdbTextField	jdb_SFName		= new JdbTextField();
	private JLabel			jL_SMName		= new JLabel();
	private JdbTextField	jdb_SMName		= new JdbTextField();

	private JLabel			jL_SBirth		= new JLabel();
	private JdbTextField	jdb_SBirth		= new JdbTextField();

	private JLabel			jL_SNation		= new JLabel();
	private JdbTextField	jdb_SNation		= new JdbTextField();

	private JLabel			jL_SPosition	= new JLabel();
	private JdbTextField	jdb_SPosition	= new JdbTextField();

	private JLabel			jL_SCompany		= new JLabel();
	private JdbTextField	jdb_SCompany	= new JdbTextField();

	private JLabel			jL_SOAddr		= new JLabel();
	private JScrollPane		jsp_SOAddr		= new JScrollPane();
	private JdbTextArea		jdb_SOAddr		= new JdbTextArea();

	private JLabel			jL_SOTel		= new JLabel();
	private JdbTextField	jdb_SOTel		= new JdbTextField();

	private JLabel			jL_SOCell		= new JLabel();
	private JdbTextField	jdb_SOCell		= new JdbTextField();

	private JLabel			jL_SOFax		= new JLabel();
	private JdbTextField	jdb_SOFax		= new JdbTextField();

	private JLabel			jL_SOEMail		= new JLabel();
	private JdbTextField	jdb_SOEMail		= new JdbTextField();

	private JLabel			jL_Dependents	= new JLabel();
	private TableScrollPane tSP_Dependents	= new TableScrollPane();
	private JdbTable		jdbDependents	= new JdbTable();
	private TBLabel			jtb_DepAdd		= new TBLabel();
	private JMenuItem		jmn_DepAdd		= new JMenuItem();
	private TBLabel			jtb_DepIns		= new TBLabel();
	private JMenuItem		jmn_DepIns		= new JMenuItem();
	private TBLabel			jtb_DepDel		= new TBLabel();
	private JMenuItem		jmn_DepDel		= new JMenuItem();

//Menu/Tool Bar
	private MicsMenuBar		jMenuBar;
	private MicsToolBar		jToolBar;

	private CodeMonitor		codeMonitor;
	private JTextField		jTF_Code		= new JTextField();

	public String getTitle()
	{
		return title;
	}

	public class Consumer extends Thread
	{
		Object[]	code;
		Object[]	menu;
		long		whenC = 0L;
		long		whenM = 0L;

		public void run()
		{
			while (!codeMonitor.getStop())
			{
				code = codeMonitor.getCode();
				if (whenC != ((Long) code[1]).longValue())
				{
					jTF_Code.setText((String) code[0]);
					jTF_Code.postActionEvent();
					whenC = ((Long) code[1]).longValue();
				}

				menu = codeMonitor.getMenu();
				 if (((Integer) menu[0]).intValue() != 0)
				{
					if (whenM != ((ActionEvent) menu[1]).getWhen())
						ConsumeMenu(menu);

					whenM = ((ActionEvent) menu[1]).getWhen();
				}
				try
				{
					sleep(500);
				}
				catch (Exception e)
				{}
				yield();
			}
			codeMonitor.callerDec();
		}
	}

	private void ConsumeMenu(Object[] menu)
	{
		switch (((Integer) menu[0]).intValue())
		{
			case TBProp.tc_PRINT:
				jFile_Print_actionPerformed((ActionEvent) menu[1]);
				break;
			case TBProp.tc_RESET:
				jEdit_Reset_actionPerformed((ActionEvent) menu[1]);
				break;
			case TBProp.tc_SAVE:
				jFile_Save_actionPerformed((ActionEvent) menu[1]);
				break;
			case TBProp.tc_DELETE:
				jEdit_Delete_actionPerformed((ActionEvent) menu[1]);
				break;
		}
	}

	public CustomerMaster_Panel_1(Boolean istask, TaskInFrame frame)
	{
		setTitle("Buyer's Information");
		callerFrame	= frame;
		isTask		= istask.booleanValue();
		codeMonitor = callerFrame.getCodeMonitor();
		codeMonitor.callerInc();
		try
		{
			jbInit();
			new Consumer().start();
		}
		catch(Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void jbInit() throws Exception
	{
		if (isTask)
		{
			jMenuBar = new MicsMenuBar(TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE | TBProp.tc_DELETE);
			jToolBar = new MicsToolBar(TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE | TBProp.tc_DELETE);
			callerFrame.setJMenuBar(jMenuBar);
		}
		else
		{
			jMenuBar = callerFrame.getCMenuBar();
			jToolBar = callerFrame.getCToolBar();
		}

		setLayout(bdrL_Main);
		dBDisposeMonitor.setDataAwareComponentContainer(this);
		callerFrame.addInternalFrameListener(new InternalFrameAdapter()
		{
			public void internalFrameClosing(InternalFrameEvent e)
			{
				this_internalFrameClosing(e);
			}
		});

		jTF_Code.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jTF_Code_actionPerformed(e);
			}
		});

//Customer Master
		customerFile.setColumns(new Column[]
		{
			customerFile.CS_CODE,
			customerFile.CS_BTITLE,
			customerFile.CS_BFNAME,
			customerFile.CS_BLNAME,
			customerFile.CS_BMNAME,
			customerFile.CS_BBIRTH,
			customerFile.CS_BADDR,
			customerFile.CS_MAILOPT,
			customerFile.CS_BNATION,
			customerFile.CS_BTIN,
			customerFile.CS_BPASSPORT,
			customerFile.CS_BTEL,
			customerFile.CS_BCELL,
			customerFile.CS_BFAX,
			customerFile.CS_BEMAIL,
			customerFile.CS_BCOMPANY,
			customerFile.CS_BPOSITION,
			customerFile.CS_BOADDR,
			customerFile.CS_BOTEL,
			customerFile.CS_BOCELL,
			customerFile.CS_BOFAX,
			customerFile.CS_BOEMAIL,
			customerFile.CS_BBANKS,
			customerFile.CS_BCARDS,
			customerFile.CS_STITLE,
			customerFile.CS_SLNAME,
			customerFile.CS_SFNAME,
			customerFile.CS_SMNAME,
			customerFile.CS_SBIRTH,
			customerFile.CS_SNATION,
			customerFile.CS_SCOMPANY,
			customerFile.CS_SPOSITION,
			customerFile.CS_SOADDR,
			customerFile.CS_SOTEL,
			customerFile.CS_SOCELL,
			customerFile.CS_SOFAX,
			customerFile.CS_SOEMAIL,
			customerFile.CS_BSIG,
			customerFile.CS_BPHOTO,
			customerFile.CS_BSIGNED,
			customerFile.CS_SSIG,
			customerFile.CS_SPHOTO,
			customerFile.CS_SSIGNED,
			customerFile.CS_COMMENT
		});
		customerFile.addEditListener(new EditAdapter()
		{
			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
			{
				customerFile_adding(dataSet, newRow);
			}
			public void updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
			{
				customerFile_updating(dataSet, newRow, oldRow);
			}
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				customerFile_updateError(dataSet, row, ex, response);
			}
		});
		customerFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent de)
			{
				customerFile_dataChanged(de);
			}
		});

//Customer Dependents
		dependentsFile.CD_CODE.setVisible(TriStateProperty.FALSE);
		dependentsFile.CD_NAME.setWidth(22);
		dependentsFile.setColumns(new Column[]
		{
			dependentsFile.CD_CODE,
			dependentsFile.CD_NAME,
			dependentsFile.CD_BIRTH
		});
		dependentsFile.addEditListener(new EditAdapter()
		{
			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
			{
				dependentsFile_adding(dataSet, newRow);
			}
			public void updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
			{
				dependentsFile_updating(dataSet, newRow, oldRow);
			}
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				dependentsFile_updateError(dataSet, row, ex, response);
			}
		});
		dependentsFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent de)
			{
				dependentsFile_dataChanged(de);
			}
		});

//Floating ToolBar Components (Dependents)
		Functions.setToolBar(getClass(), jtb_DepAdd, "Add new Dependent", jmn_DepAdd, "add.gif", false);
		jtb_DepAdd.addMouseListener(new IconBox());
		jtb_DepAdd.setPreferredSize(new Dimension(20, 20));

		jmn_DepAdd.setEnabled(true);
		jmn_DepAdd.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Dependent_Tools(1);
			}
		});

		Functions.setToolBar(getClass(), jtb_DepIns, "Insert new Dependent", jmn_DepIns, "insert.gif", false);
		jtb_DepIns.addMouseListener(new IconBox());
		jtb_DepIns.setPreferredSize(new Dimension(20, 20));

		jmn_DepIns.setEnabled(true);
		jmn_DepIns.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Dependent_Tools(2);
			}
		});

		Functions.setToolBar(getClass(), jtb_DepDel, "Delete Dependent", jmn_DepDel, "tabdelete.gif", false);
		jtb_DepDel.addMouseListener(new IconBox());
		jtb_DepDel.setPreferredSize(new Dimension(20, 20));

		jmn_DepDel.setEnabled(true);
		jmn_DepDel.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Dependent_Tools(3);
			}
		});

//Menu Bar
		if (isTask)
		{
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
			jMenuBar.jEdit_Reset.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{
					jEdit_Reset_actionPerformed(e);
				}
			});
			jMenuBar.jEdit_Delete.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{
					jEdit_Delete_actionPerformed(e);
				}
			});
			//======ToolBar Components
			jToolBar.tbSave.setEnabled(false);
			jToolBar.setAction(jToolBar.tbClose, jMenuBar.jFile_Close, true);
			jToolBar.setAction(jToolBar.tbPrint, jMenuBar.jFile_Print, true);
			jToolBar.setAction(jToolBar.tbSave, jMenuBar.jFile_Save, false);
			jToolBar.setAction(jToolBar.tbReset, jMenuBar.jEdit_Reset, false);
			jToolBar.setAction(jToolBar.tbAdd, jMenuBar.jEdit_Add, false);
			jToolBar.setAction(jToolBar.tbInsert, jMenuBar.jEdit_Insert, false);
			jToolBar.setAction(jToolBar.tbTabDelete, jMenuBar.jEdit_TabDelete, false);
			jToolBar.setAction(jToolBar.tbDelete, jMenuBar.jEdit_Delete, false);
			add(jToolBar, BorderLayout.NORTH);
		}

// Components
		jL_BName.setFont(Tahoma11Bold);
		jL_BName.setText("Buyer :");

		jL_BTitle.setFont(Tahoma10);
		jL_BTitle.setText("(Title)");
		jdb_BTitle.setFont(Tahoma11);
		jdb_BTitle.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BTitle.setColumnName("CS_BTITLE");
		jdb_BTitle.setDataSet(customerFile);

		jL_BLName.setFont(Tahoma10);
		jL_BLName.setText("(Last)");
		jdb_BLName.setFont(Tahoma11);
		jdb_BLName.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BLName.setColumnName("CS_BLNAME");
		jdb_BLName.setDataSet(customerFile);

		jL_BFName.setFont(Tahoma10);
		jL_BFName.setText("(First)");
		jdb_BFName.setFont(Tahoma11);
		jdb_BFName.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BFName.setColumnName("CS_BFNAME");
		jdb_BFName.setDataSet(customerFile);

		jL_BMName.setFont(Tahoma10);
		jL_BMName.setText("(Middle)");
		jdb_BMName.setFont(Tahoma11);
		jdb_BMName.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BMName.setColumnName("CS_BMNAME");
		jdb_BMName.setDataSet(customerFile);

		jL_BBirth.setFont(Tahoma11);
		jL_BBirth.setText("Birth Date :");
		jdb_BBirth.setFont(Tahoma11);
		jdb_BBirth.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BBirth.setColumnName("CS_BBIRTH");
		jdb_BBirth.setDataSet(customerFile);

		jL_BAddr.setFont(Tahoma11);
		jL_BAddr.setText("Address :");
		jdb_BAddr.setFont(Tahoma11);
		jdb_BAddr.setEnableFileSaving(false);
		jdb_BAddr.setEnableFileLoading(false);
		jdb_BAddr.setEnableUndoRedo(false);
		jdb_BAddr.setEnablePopupMenu(false);
		jdb_BAddr.setTabSize(4);
		jdb_BAddr.setLineWrap(false);
		jdb_BAddr.setBorder(null);
		jdb_BAddr.setColumnName("CS_BADDR");
		jdb_BAddr.setDataSet(customerFile);
		jsp_BAddr.setBorder(BorderFactory.createLoweredBevelBorder());
		jsp_BAddr.setAutoscrolls(false);
		jL_MailOpt.setFont(Tahoma11);
		jL_MailOpt.setText("Preferred Mailing Address");
		jbtn_MailOpt1.setFont(Tahoma11);
		jbtn_MailOpt1.setText("Home");
		jbtn_MailOpt1.setColumnName("CS_MAILOPT");
		jbtn_MailOpt1.setDataSet(customerFile);
		jbtn_MailOpt1.setSelectedDataValue("1");

		jbtn_MailOpt2.setFont(Tahoma11);
		jbtn_MailOpt2.setText("Office");
		jbtn_MailOpt2.setColumnName("CS_MAILOPT");
		jbtn_MailOpt2.setDataSet(customerFile);
		jbtn_MailOpt2.setSelectedDataValue("2");

		jbtn_MailOpt3.setFont(Tahoma11);
		jbtn_MailOpt3.setText("E-Mail");
		jbtn_MailOpt3.setColumnName("CS_MAILOPT");
		jbtn_MailOpt3.setDataSet(customerFile);
		jbtn_MailOpt3.setSelectedDataValue("3");

		mailGroup.add(jbtn_MailOpt1);
		mailGroup.add(jbtn_MailOpt2);
		mailGroup.add(jbtn_MailOpt3);

		jL_BNation.setFont(Tahoma11);
		jL_BNation.setText("Nationality :");
		jdb_BNation.setFont(Tahoma11);
		jdb_BNation.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BNation.setColumnName("CS_BNATION");
		jdb_BNation.setDataSet(customerFile);

		jL_BTIN.setFont(Tahoma11);
		jL_BTIN.setText("TIN :");
		jdb_BTIN.setFont(Tahoma11);
		jdb_BTIN.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BTIN.setColumnName("CS_BTIN");
		jdb_BTIN.setDataSet(customerFile);

		jL_BPassport.setFont(Tahoma11);
		jL_BPassport.setText("Passport :");
		jdb_BPassport.setFont(Tahoma11);
		jdb_BPassport.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BPassport.setColumnName("CS_BPASSPORT");
		jdb_BPassport.setDataSet(customerFile);

		jL_BTel.setFont(Tahoma11);
		jL_BTel.setText("Telephone :");
		jdb_BTel.setFont(Tahoma11);
		jdb_BTel.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BTel.setColumnName("CS_BTEL");
		jdb_BTel.setDataSet(customerFile);

		jL_BCell.setFont(Tahoma11);
		jL_BCell.setText("Cell Phone :");
		jdb_BCell.setFont(Tahoma11);
		jdb_BCell.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BCell.setColumnName("CS_BCELL");
		jdb_BCell.setDataSet(customerFile);

		jL_BFax.setFont(Tahoma11);
		jL_BFax.setText("Fax :");
		jdb_BFax.setFont(Tahoma11);
		jdb_BFax.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BFax.setColumnName("CS_BFAX");
		jdb_BFax.setDataSet(customerFile);

		jL_BEMail.setFont(Tahoma11);
		jL_BEMail.setText("E-Mail :");
		jdb_BEMail.setFont(Tahoma11);
		jdb_BEMail.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BEMail.setColumnName("CS_BEMAIL");
		jdb_BEMail.setDataSet(customerFile);

		jL_BCompany.setFont(Tahoma11);
		jL_BCompany.setText("Company Name :");
		jdb_BCompany.setFont(Tahoma11);
		jdb_BCompany.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BCompany.setColumnName("CS_BCOMPANY");
		jdb_BCompany.setDataSet(customerFile);

		jL_BPosition.setFont(Tahoma11);
		jL_BPosition.setText("Position :");
		jdb_BPosition.setFont(Tahoma11);
		jdb_BPosition.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BPosition.setColumnName("CS_BPOSITION");
		jdb_BPosition.setDataSet(customerFile);

		jL_BOAddr.setFont(Tahoma11);
		jL_BOAddr.setText("Address :");
		jdb_BOAddr.setFont(Tahoma11);
		jdb_BOAddr.setBorder(null);
		jdb_BOAddr.setLineWrap(false);
		jdb_BOAddr.setTabSize(4);
		jdb_BOAddr.setEnablePopupMenu(false);
		jdb_BOAddr.setEnableUndoRedo(false);
		jdb_BOAddr.setEnableFileLoading(false);
		jdb_BOAddr.setEnableFileSaving(false);
		jdb_BOAddr.setColumnName("CS_BOADDR");
		jdb_BOAddr.setDataSet(customerFile);
		jsp_BOAddr.setBorder(BorderFactory.createLoweredBevelBorder());
		jsp_BOAddr.setAutoscrolls(false);
		jL_BOTel.setFont(Tahoma11);
		jL_BOTel.setText("Telephone :");
		jdb_BOTel.setFont(Tahoma11);
		jdb_BOTel.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BOTel.setColumnName("CS_BOTEL");
		jdb_BOTel.setDataSet(customerFile);

		jL_BOCell.setFont(Tahoma11);
		jL_BOCell.setText("Cell Phone :");
		jdb_BOCell.setFont(Tahoma11);
		jdb_BOCell.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BOCell.setColumnName("CS_BOCELL");
		jdb_BOCell.setDataSet(customerFile);

		jL_BOFax.setFont(Tahoma11);
		jL_BOFax.setText("Fax :");
		jdb_BOFax.setFont(Tahoma11);
		jdb_BOFax.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BOFax.setColumnName("CS_BOFAX");
		jdb_BOFax.setDataSet(customerFile);

		jL_BOEMail.setFont(Tahoma11);
		jL_BOEMail.setText("E-Mail :");
		jdb_BOEMail.setFont(Tahoma11);
		jdb_BOEMail.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_BOEMail.setColumnName("CS_BOEMAIL");
		jdb_BOEMail.setDataSet(customerFile);

		jL_Banks.setFont(Tahoma11);
		jL_Banks.setText("Bank/s :");
		jdb_Banks.setFont(Tahoma11);
		jdb_Banks.setBorder(null);
		jdb_Banks.setLineWrap(false);
		jdb_Banks.setTabSize(4);
		jdb_Banks.setEnablePopupMenu(false);
		jdb_Banks.setEnableUndoRedo(false);
		jdb_Banks.setEnableFileLoading(false);
		jdb_Banks.setEnableFileSaving(false);
		jsp_Banks.setAutoscrolls(false);
		jdb_Banks.setDataSet(customerFile);
		jdb_Banks.setColumnName("CS_BBANKS");
		jsp_Banks.setBorder(BorderFactory.createLoweredBevelBorder());
		jL_Cards.setFont(Tahoma11);
		jL_Cards.setText("Credit Card/s :");
		jdb_Cards.setFont(Tahoma11);
		jdb_Cards.setEnableFileSaving(false);
		jdb_Cards.setEnableFileLoading(false);
		jdb_Cards.setEnableUndoRedo(false);
		jdb_Cards.setEnablePopupMenu(false);
		jdb_Cards.setTabSize(4);
		jdb_Cards.setLineWrap(false);
		jdb_Cards.setBorder(null);
		jdb_Cards.setColumnName("CS_BCARDS");
		jdb_Cards.setDataSet(customerFile);
		jsp_Cards.setBorder(BorderFactory.createLoweredBevelBorder());
		jsp_Cards.setAutoscrolls(false);
		jL_SName.setFont(Tahoma11Bold);
		jL_SName.setText("Spouse Name :");

		jL_STitle.setFont(Tahoma10);
		jL_STitle.setText("(Title)");
		jdb_STitle.setFont(Tahoma11);
		jdb_STitle.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_STitle.setColumnName("CS_STITLE");
		jdb_STitle.setDataSet(customerFile);

		jL_SFName.setFont(Tahoma10);
		jL_SFName.setText("(First)");
		jdb_SFName.setFont(Tahoma11);
		jdb_SFName.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SFName.setColumnName("CS_SFNAME");
		jdb_SFName.setDataSet(customerFile);

		jL_SLName.setFont(Tahoma10);
		jL_SLName.setText("(Last)");
		jdb_SLName.setFont(Tahoma11);
		jdb_SLName.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SLName.setColumnName("CS_SLNAME");
		jdb_SLName.setDataSet(customerFile);

		jL_SMName.setFont(Tahoma10);
		jL_SMName.setText("(Middle)");
		jdb_SMName.setFont(Tahoma11);
		jdb_SMName.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SMName.setColumnName("CS_SMNAME");
		jdb_SMName.setDataSet(customerFile);

		jL_SBirth.setFont(Tahoma11);
		jL_SBirth.setText("Birth Date :");
		jdb_SBirth.setFont(Tahoma11);
		jdb_SBirth.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SBirth.setColumnName("CS_SBIRTH");
		jdb_SBirth.setDataSet(customerFile);

		jL_SNation.setFont(Tahoma11);
		jL_SNation.setText("Nationality :");
		jdb_SNation.setFont(Tahoma11);
		jdb_SNation.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SNation.setColumnName("CS_SNATION");
		jdb_SNation.setDataSet(customerFile);

		jL_SCompany.setFont(Tahoma11);
		jL_SCompany.setText("Company Name :");
		jdb_SCompany.setFont(Tahoma11);
		jdb_SCompany.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SCompany.setColumnName("CS_SCOMPANY");
		jdb_SCompany.setDataSet(customerFile);

		jL_SOAddr.setFont(Tahoma11);
		jL_SOAddr.setText("Address :");
		jsp_SOAddr.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SOAddr.setFont(Tahoma11);
		jdb_SOAddr.setBorder(null);
		jdb_SOAddr.setLineWrap(false);
		jdb_SOAddr.setTabSize(4);
		jdb_SOAddr.setEnablePopupMenu(false);
		jdb_SOAddr.setEnableUndoRedo(false);
		jdb_SOAddr.setEnableFileLoading(false);
		jdb_SOAddr.setEnableFileSaving(false);
		jsp_SOAddr.setAutoscrolls(false);
		jdb_SOAddr.setColumnName("CS_SOADDR");
		jdb_SOAddr.setDataSet(customerFile);
		jL_SPosition.setFont(Tahoma11);
		jL_SPosition.setText("Position :");
		jdb_SPosition.setFont(Tahoma11);
		jdb_SPosition.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SPosition.setColumnName("CS_SPOSITION");
		jdb_SPosition.setDataSet(customerFile);

		jL_SOTel.setFont(Tahoma11);
		jL_SOTel.setText("Telephone :");
		jdb_SOTel.setFont(Tahoma11);
		jdb_SOTel.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SOTel.setColumnName("CS_SOTEL");
		jdb_SOTel.setDataSet(customerFile);

		jL_SOCell.setFont(Tahoma11);
		jL_SOCell.setText("Cell Phone :");
		jdb_SOCell.setFont(Tahoma11);
		jdb_SOCell.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SOCell.setColumnName("CS_SOCELL");
		jdb_SOCell.setDataSet(customerFile);

		jL_SOFax.setFont(Tahoma11);
		jL_SOFax.setText("Fax :");
		jdb_SOFax.setFont(Tahoma11);
		jdb_SOFax.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SOFax.setColumnName("CS_SOFAX");
		jdb_SOFax.setDataSet(customerFile);

		jL_SOEMail.setFont(Tahoma11);
		jL_SOEMail.setText("E-Mail :");
		jdb_SOEMail.setFont(Tahoma11);
		jdb_SOEMail.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SOEMail.setText("jdb_SOEMail");
		jdb_SOEMail.setColumnName("CS_SOEMAIL");
		jdb_SOEMail.setDataSet(customerFile);

		jL_Dependents.setFont(Tahoma11);
		jL_Dependents.setText("Dependents :");
		jdbDependents.setFont(Tahoma11);
		jdbDependents.setDataSet(dependentsFile);

		tSP_Dependents.setFont(Tahoma11);
		tSP_Dependents.setBorder(BorderFactory.createLoweredBevelBorder());
		tSP_Dependents.addMouseListener(new MouseAdapter()
		{
			public void mouseClicked(MouseEvent e)
			{
				enable_Toolbar();
			}
		});
		jbtn_MailOpt1.setButtonGroup(mailGroup);
		jbtn_MailOpt2.setButtonGroup(mailGroup);
		jbtn_MailOpt3.setButtonGroup(mailGroup);

		j_CMPanel.setLayout(new XYLayout());
		j_CMPanel.add(jL_BTitle, new XYConstraints(131, 22, -1, -1));
		j_CMPanel.add(jL_BLName, new XYConstraints(230, 23, -1, 10));
		j_CMPanel.add(jL_BFName, new XYConstraints(368, 22, -1, -1));
		j_CMPanel.add(jL_BMName, new XYConstraints(502, 22, -1, -1));
		jsp_BOAddr.getViewport().add(jdb_BOAddr);
		j_CMPanel.add(jL_BAddr, new XYConstraints(67, 35, -1, -1));
		j_CMPanel.add(jL_BOAddr, new XYConstraints(67, 156, -1, -1));
		j_CMPanel.add(jdb_BTitle, new XYConstraints(118, 2, 53, 20));
		j_CMPanel.add(jdb_BLName, new XYConstraints(174, 2, 136, 20));
		j_CMPanel.add(jdb_BFName, new XYConstraints(313, 2, 136, 20));
		j_CMPanel.add(jdb_BMName, new XYConstraints(452, 2, 136, 20));
		j_CMPanel.add(jL_BBirth, new XYConstraints(615, 5, -1, -1));
		j_CMPanel.add(jL_BNation, new XYConstraints(612, 35, -1, -1));
		j_CMPanel.add(jL_BTIN, new XYConstraints(646, 57, -1, -1));
		j_CMPanel.add(jL_BPassport, new XYConstraints(621, 79, -1, -1));
		j_CMPanel.add(jL_BEMail, new XYConstraints(635, 101, -1, -1));
		j_CMPanel.add(jdb_BCell, new XYConstraints(312, 98, 98, 20));
		j_CMPanel.add(jL_BCell, new XYConstraints(252, 101, -1, -1));
		j_CMPanel.add(jdb_BTel, new XYConstraints(118, 98, 119, 20));
		j_CMPanel.add(jL_BTel, new XYConstraints(56, 101, -1, -1));
		j_CMPanel.add(jL_BPosition, new XYConstraints(626, 123, -1, -1));
		j_CMPanel.add(jdb_BCompany, new XYConstraints(117, 120, 292, 20));
		j_CMPanel.add(jL_BCompany, new XYConstraints(31, 123, -1, -1));
		jsp_BAddr.getViewport().add(jdb_BAddr);
		j_CMPanel.add(jsp_BAddr, new XYConstraints(118, 35, 292, 60));
		j_CMPanel.add(jsp_BOAddr, new XYConstraints(118, 143, 292, 60));
		j_CMPanel.add(jL_Dependents, new XYConstraints(48, 414, -1, -1));
		j_CMPanel.add(jdb_SOTel, new XYConstraints(118, 391, 119, 20));
		j_CMPanel.add(jL_SOTel, new XYConstraints(56, 394, -1, -1));
		j_CMPanel.add(jdb_SOFax, new XYConstraints(454, 391, 155, 20));
		j_CMPanel.add(jL_SOEMail, new XYConstraints(631, 394, -1, -1));
		jsp_SOAddr.getViewport().add(jdb_SOAddr);
		j_CMPanel.add(jsp_SOAddr, new XYConstraints(118, 338, 292, 51));
		j_CMPanel.add(jL_SOAddr, new XYConstraints(67, 338, -1, -1));
		j_CMPanel.add(jdb_SCompany, new XYConstraints(118, 315, 292, 20));
		j_CMPanel.add(jL_STitle, new XYConstraints(131, 295, -1, -1));
		j_CMPanel.add(jL_SLName, new XYConstraints(227, 295, -1, -1));
		j_CMPanel.add(jL_SFName, new XYConstraints(365, 295, -1, -1));
		j_CMPanel.add(jL_SMName, new XYConstraints(499, 295, -1, -1));
		j_CMPanel.add(jdb_BOTel, new XYConstraints(118, 205, 119, 20));
		j_CMPanel.add(jL_BOTel, new XYConstraints(56, 208, -1, -1));
		j_CMPanel.add(jL_BOEMail, new XYConstraints(631, 208, -1, -1));
		j_CMPanel.add(jdb_BOCell, new XYConstraints(312, 205, 98, 20));
		j_CMPanel.add(jdb_SOCell, new XYConstraints(312, 391, 98, 20));
		j_CMPanel.add(jL_BOCell, new XYConstraints(252, 208, -1, -1));
		j_CMPanel.add(jL_SOCell, new XYConstraints(252, 394, -1, -1));
		j_CMPanel.add(jL_SNation, new XYConstraints(608, 296, -1, -1));
		j_CMPanel.add(jdb_BNation, new XYConstraints(674, 32, 153, 20));
		j_CMPanel.add(jdb_BTIN, new XYConstraints(674, 54, 153, 20));
		j_CMPanel.add(jdb_BPassport, new XYConstraints(674, 76, 153, 20));
		j_CMPanel.add(jdb_BEMail, new XYConstraints(674, 98, 153, 20));
		j_CMPanel.add(jdb_BPosition, new XYConstraints(674, 120, 153, 20));
		j_CMPanel.add(jdb_BOEMail, new XYConstraints(674, 205, 153, 20));
		j_CMPanel.add(jdb_SOEMail, new XYConstraints(674, 391, 153, 20));
		j_CMPanel.add(jL_SCompany, new XYConstraints(31, 318, -1, -1));
		j_CMPanel.add(jL_SPosition, new XYConstraints(621, 318, -1, -1));
		j_CMPanel.add(jdb_SPosition, new XYConstraints(674, 315, 153, 20));
		j_CMPanel.add(jL_BFax, new XYConstraints(424, 101, -1, -1));
		j_CMPanel.add(jL_BOFax, new XYConstraints(424, 208, -1, -1));
		j_CMPanel.add(jL_SOFax, new XYConstraints(424, 394, -1, -1));
		j_CMPanel.add(jdb_BOFax, new XYConstraints(452, 205, 155, 20));
		j_CMPanel.add(jdb_BFax, new XYConstraints(452, 98, 155, 20));
		jsp_Banks.getViewport().add(jdb_Banks);
		j_CMPanel.add(jsp_Banks, new XYConstraints(118, 228, 196, 34));
		jsp_Cards.getViewport().add(jdb_Cards);
		j_CMPanel.add(jsp_Cards, new XYConstraints(452, 228, 196, 34));
		j_CMPanel.add(jL_Cards, new XYConstraints(378, 228, -1, -1));
		j_CMPanel.add(jL_Banks, new XYConstraints(74, 228, -1, -1));
		j_CMPanel.add(jdb_BBirth, new XYConstraints(674, 2, 60, 20));
		j_CMPanel.add(jdb_SNation, new XYConstraints(674, 293, 153, 20));
		j_CMPanel.add(jdb_SBirth, new XYConstraints(674, 271, 60, 20));
		j_CMPanel.add(jL_SBirth, new XYConstraints(612, 274, -1, -1));
		j_CMPanel.add(jdb_SMName, new XYConstraints(452, 271, 136, 20));
		j_CMPanel.add(jdb_SFName, new XYConstraints(313, 271, 136, 20));
		j_CMPanel.add(jdb_SLName, new XYConstraints(174, 271, 136, 20));
		j_CMPanel.add(jdb_STitle, new XYConstraints(118, 271, 53, 20));
		j_CMPanel.add(jL_SName, new XYConstraints(31, 274, -1, -1));
		j_CMPanel.add(jL_MailOpt, new XYConstraints(684, 428, -1, -1));
		j_CMPanel.add(jbtn_MailOpt1, new XYConstraints(654, 449, 55, -1));
		j_CMPanel.add(jbtn_MailOpt2, new XYConstraints(718, 449, -1, -1));
		j_CMPanel.add(jbtn_MailOpt3, new XYConstraints(782, 449, 55, -1));
		j_CMPanel.add(jtb_DepAdd, new XYConstraints(412, 414, -1, -1));
		j_CMPanel.add(jtb_DepDel, new XYConstraints(412, 452, -1, -1));
		j_CMPanel.add(jtb_DepIns, new XYConstraints(412, 433, -1, -1));
		tSP_Dependents.getViewport().add(jdbDependents);
		j_CMPanel.add(tSP_Dependents, new XYConstraints(118, 414, 292, 64));
		j_CMPanel.add(jL_BName, new XYConstraints(74, 5, -1, -1));
		add(j_CMPanel, BorderLayout.CENTER);
	}

	private void Dependent_Tools(int sw)
	{
		switch (sw)
		{
			case 1:
				dependentsFile.last();
				dependentsFile.insertRow(false);
				break;
			case 2:
				dependentsFile.insertRow(false);
				break;
			case 3:
				dependentsFile.deleteRow();
				break;
		}
	}

// Customer Master File
	private void customerFile_updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void customerFile_dataChanged(DataChangeEvent e)
	{
		if (!callerFrame.getCMenuBar().jFile_Save.isEnabled())
			setSave(true);
	}

	private void customerFile_NewRecord(ReadWriteRow newRow)
	{
		newRow.setBigDecimal("CS_CODE", new BigDecimal(jTF_Code.getText().trim()));
	}

	private void customerFile_adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
	{
		customerFile_NewRecord(newRow);
	}

	private void customerFile_updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
	{
		customerFile_NewRecord(newRow);
	}

// Dependents File
	private void dependentsFile_updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void dependentsFile_dataChanged(DataChangeEvent e)
	{
		if (!callerFrame.getCMenuBar().jFile_Save.isEnabled())
			setSave(true);
	}

	private void dependentsFile_NewRecord(ReadWriteRow newRow)
	{
		newRow.setBigDecimal("CD_CODE", new BigDecimal(jTF_Code.getText().trim()));
	}

	private void dependentsFile_adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
	{
		dependentsFile_NewRecord(newRow);
	}

	private void dependentsFile_updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
	{
		dependentsFile_NewRecord(newRow);
	}

//Common
	public void jTF_Code_actionPerformed(ActionEvent e)
	{
		if (jTF_Code.getText().length() != 0)
		{
			try
			{
				customerFile.close();
				customerFile_Provider = new ClientProvider("select * from CustomerMaster where CS_CODE = "+ jTF_Code.getText().trim(), null);
				customerFile.setProvider(customerFile_Provider);
				customerFile_Resolver = new ClientResolver(customerFile_Provider.getSQLQuery(), null, new String[] {"CS_CODE"});
				customerFile.setResolver(customerFile_Resolver);
				customerFile.open();
				if (!customerFile.inBounds())
				{
					callerFrame.getNewRecord().setVisible(true);
					customerFile.last();
					customerFile.insertRow(false);
				}

				jdbDependents.setDataSet(null);
				dependentsFile.close();
				dependentsFile_Provider = new ClientProvider("select CD_CODE, CD_NAME, CD_BIRTH from CustomerDependents where CD_CODE = " + jTF_Code.getText().trim(), null);
				dependentsFile.setProvider(dependentsFile_Provider);
				dependentsFile_Resolver = new ClientResolver(dependentsFile_Provider.getSQLQuery(), null, new String[] {"CD_CODE", "CD_NAME"});
				dependentsFile.setResolver(dependentsFile_Resolver);
				dependentsFile.open();
				if (dependentsFile.getRowCount() == 0)
					dependentsFile.insertRow(false);

				jdbDependents.setDataSet(dependentsFile);

				callerFrame.getCMenuBar().jEdit_Reset.setEnabled(true);
				callerFrame.getCMenuBar().jEdit_Delete.setEnabled(true);

				callerFrame.getCToolBar().tbReset.setEnabled(true);
				callerFrame.getCToolBar().tbDelete.setEnabled(true);

				callerFrame.getCMenuBar().jFile_Save.setEnabled(false);
				callerFrame.getCToolBar().tbSave.setEnabled(false);
				jdb_BTitle.requestFocus();
			}
			catch (DataSetException ex)
			{
				Functions.ErrorMessage(ex.getMessage());
			}
		}
	}

	private void enable_Toolbar()
	{
		callerFrame.getCToolBar().tbAdd.setEnabled(true);
		callerFrame.getCMenuBar().jEdit_Add.setEnabled(true);

		callerFrame.getCToolBar().tbInsert.setEnabled(true);
		callerFrame.getCMenuBar().jEdit_Insert.setEnabled(true);

		callerFrame.getCToolBar().tbTabDelete.setEnabled(true);
		callerFrame.getCMenuBar().jEdit_TabDelete.setEnabled(true);

		if (callerFrame.getNewRecord().isEnabled())
		{
			callerFrame.getCToolBar().tbDelete.setEnabled(true);
			callerFrame.getCMenuBar().jEdit_Delete.setEnabled(true);
		}
	}

	private void disable_Toolbar()
	{
		callerFrame.getCToolBar().tbAdd.setEnabled(false);
		callerFrame.getCMenuBar().jEdit_Add.setEnabled(false);

		callerFrame.getCToolBar().tbInsert.setEnabled(false);
		callerFrame.getCMenuBar().jEdit_Insert.setEnabled(false);

		callerFrame.getCToolBar().tbTabDelete.setEnabled(false);
		callerFrame.getCMenuBar().jEdit_TabDelete.setEnabled(false);

		if (callerFrame.getNewRecord().isEnabled())
		{
			callerFrame.getCToolBar().tbDelete.setEnabled(false);
			callerFrame.getCMenuBar().jEdit_Delete.setEnabled(false);
		}
	}

	private void setSave(boolean sw)
	{
		callerFrame.getCMenuBar().jFile_Save.setEnabled(sw);
		callerFrame.getCToolBar().tbSave.setEnabled(sw);
	}

	private void CheckandSave()
	{
		try
		{
			dependentsFile.post();
			dependentsFile.saveChanges();

			customerFile.post();
			customerFile.saveChanges();
		}
		catch (DataSetException ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		CheckandSave();
		setSave(false);
		jEdit_Reset_actionPerformed(e);
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repCustomerMaster");
	}

	private void jEdit_Delete_actionPerformed(ActionEvent e)
	{
		if (Functions.ConfirmMessage(getTitle(), "Delete this Record?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
		{
			customerFile.deleteRow();
			dependentsFile.deleteAllRows();
			CheckandSave();
		}
	}

	private void jEdit_Reset_actionPerformed(ActionEvent e)
	{
		callerFrame.getNewRecord().setVisible(false);

		customerFile.empty();
		customerFile.close();
		dependentsFile.close();

		callerFrame.getCToolBar().tbDelete.setEnabled(false);
		callerFrame.getCToolBar().tbReset.setEnabled(false);

		callerFrame.getCMenuBar().jEdit_Delete.setEnabled(false);
		callerFrame.getCMenuBar().jEdit_Reset.setEnabled(false);

		if (mailGroup.getSelection() != null)
			mailGroup.getSelection().setSelected(false);

		disable_Toolbar();
		setSave(false);
	}

	private void this_internalFrameClosing(InternalFrameEvent e)
	{
		if (callerFrame.getCMenuBar().jFile_Save.isEnabled())
		{
			if (Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
				CheckandSave();
		}
		callerFrame.getCMenuBar().jFile_Save.setEnabled(false);
	}
}
