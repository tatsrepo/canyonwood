package mics.Edit;

import java.awt.*;
import java.awt.event.*;
import java.math.*;

import javax.swing.*;
import javax.swing.event.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.dx.text.*;
import com.borland.jb.util.*;
import com.borland.jbcl.layout.*;
import datafiles.*;
import micsClient.*;
import tools.*;
import mics.*;

public class CustomerMaster_Panel_2 extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;
	DBDisposeMonitor		dBDisposeMonitor= new DBDisposeMonitor();

	static Font				Tahoma10		= new Font("Tahoma", Font.PLAIN, 10);
	static Font				Tahoma11		= new Font("Tahoma", Font.PLAIN, 11);
	static Font				Tahoma11Bold	= new Font("Tahoma", Font.BOLD, 11);

	private boolean			In_Get			= false;
	private boolean			In_Update		= false;

//Customer Reservation
	private ReserveFile		reserveFile		= new ReserveFile();
	private ClientProvider	reserveFile_Provider;
	private ClientResolver	reserveFile_Resolver;

//Customer DownPayment
	private DPFile			dpFile			= new DPFile();
	private ClientProvider	dpFile_Provider;
	private ClientResolver	dpFile_Resolver;

//Customer Discount
	private DiscFile		discFile		= new DiscFile();
	private ClientProvider	discFile_Provider;
	private ClientResolver	discFile_Resolver;

//Currency Code
	private CodeFile		Currency		= new CodeFile();
	private ClientProvider	Currency_Provider;

//Site Code
	private CodeFile		SiteCode		= new CodeFile();
	private ClientProvider	SiteCode_Provider;

//Phase Code
	private TableDataSet	PhaseCode		= new TableDataSet();
	private ClientProvider	PhaseCode_Provider;

//Block Code
	private TableDataSet	BlockCode		= new TableDataSet();
	private ClientProvider	BlockCode_Provider;

//Lot Code
	private TableDataSet	LotCode			= new TableDataSet();
	private ClientProvider	LotCode_Provider;

//Agent Master
	private AgentFile		agentFile		= new AgentFile();
	private ClientProvider	agentFile_Provider;

//Reservations
	private BorderLayout	bdrL_Main		= new BorderLayout();
	private JPanel			jPanel_Reserve	= new JPanel();
	private XYLayout		xyL_Reserve		= new XYLayout();

	private TableScrollPane tSP_Reserve		= new TableScrollPane();
	private JdbTable		jdb_Reserve		= new JdbTable();

	private JLabel			jL_Site			= new JLabel();
	private JdbComboBox		jcb_Site		= new JdbComboBox();
	private JLabel			jL_Phase		= new JLabel();
	private JComboBox		jcb_Phase		= new JComboBox();
	private JLabel			jL_Block		= new JLabel();
	private JComboBox		jcb_Block		= new JComboBox();
	private JLabel			jL_Lot			= new JLabel();
	private JComboBox		jcb_Lot			= new JComboBox();
	private JLabel			jL_LotType		= new JLabel();
	private ButtonGroup		LotType_Group	= new ButtonGroup();
	private JdbRadioButton	jbtn_LotType1	= new JdbRadioButton();
	private JdbRadioButton	jbtn_LotType2	= new JdbRadioButton();
	private JLabel			jL_LotArea		= new JLabel();
	private JdbTextField	jdb_LotArea		= new JdbTextField();
	private JLabel			jL_ResFee		= new JLabel();
	private JdbTextField	jdb_ResFee		= new JdbTextField();
	private JLabel			jL_DP			= new JLabel();
	private JdbTextField	jdb_DP			= new JdbTextField();
	private TBLabel			jtb_DPAdd		= new TBLabel();
	private JMenuItem		jmn_DPAdd		= new JMenuItem();
	private TBLabel			jtb_DPIns		= new TBLabel();
	private JMenuItem		jmn_DPIns		= new JMenuItem();
	private TBLabel			jtb_DPDel		= new TBLabel();
	private JMenuItem		jmn_DPDel		= new JMenuItem();
	private JLabel			jL_Balance		= new JLabel();
	private JdbTextField	jdb_Balance		= new JdbTextField();
	private JLabel			jL_Agent		= new JLabel();
	private JdbComboBox		jcb_Agent		= new JdbComboBox();

	private JPanel			jSP_Reserve		= new JPanel();
	private JPanel			jPanel_ResDetail = new JPanel();
	private XYLayout		xyL_ResDetail	= new XYLayout();
	private JLabel			jL_Yrs2Pay		= new JLabel();
	private JdbTextField	jdb_Yrs2Pay		= new JdbTextField();
	private JLabel			jL_Interest		= new JLabel();
	private JdbTextField	jdb_Interest	= new JdbTextField();
	private JLabel			jL_Interest1	= new JLabel();
	private JLabel			jL_Amort		= new JLabel();
	private JdbTextField	jdb_Amort		= new JdbTextField();
	private JLabel			jL_SDate		= new JLabel();
	private JdbTextField	jdb_SDate		= new JdbTextField();
	private JLabel			jL_EDate		= new JLabel();
	private JdbTextField	jdb_EDate		= new JdbTextField();
	private JLabel			jl_DownPayment	= new JLabel();
	private TableScrollPane	tSPDownPayment	= new TableScrollPane();
	private JdbTable		jdbTableDP		= new JdbTable();
	private JLabel			jL_Currency		= new JLabel();
	private JdbComboBox		jdb_Currency	= new JdbComboBox();
	private JLabel			jL_Factor		= new JLabel();
	private JdbTextField	jcb_Factor		= new JdbTextField();
	private JSplitPane		jSplitP_Reserve = new JSplitPane();
	private BorderLayout	brdL_Reserve	= new BorderLayout();

	private JLabel			jL_Discount		= new JLabel();
	private TableScrollPane tSP_Discount	= new TableScrollPane();
	private JdbTable		jdbT_Discount	= new JdbTable();
	private TBLabel			jtb_DiscAdd		= new TBLabel();
	private JMenuItem		jmn_DiscAdd		= new JMenuItem();
	private TBLabel			jtb_DiscIns		= new TBLabel();
	private JMenuItem		jmn_DiscIns		= new JMenuItem();
	private TBLabel			jtb_DiscDel		= new TBLabel();
	private JMenuItem		jmn_DiscDel		= new JMenuItem();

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
		public void run()
		{
			Object[]	code;
			Object[]	menu;
			long		whenC = 0L;
			long		whenM = 0L;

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
			case TBProp.tc_ADD:
				jEdit_Add_actionPerformed((ActionEvent) menu[1]);
				break;
			case TBProp.tc_INSERT:
				jEdit_Insert_actionPerformed((ActionEvent) menu[1]);
				break;
			case TBProp.tc_TABDELETE:
				jEdit_TabDelete_actionPerformed((ActionEvent) menu[1]);
				break;
			case TBProp.tc_DELETE:
				jEdit_Delete_actionPerformed((ActionEvent) menu[1]);
				break;
		}
	}

	public CustomerMaster_Panel_2(Boolean istask, TaskInFrame frame)
	{
		setTitle("Buyer's Reservation");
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
//Customer Reservation
		reserveFile.CR_CODE.setVisible(TriStateProperty.FALSE);
		reserveFile.CR_SITE.setPickList(new PickListDescriptor(SiteCode, new String[] {"P_CODE2"}, new String[] {"P_DESC"}, new String[] {"CR_SITE"}, "P_DESC", true));
		reserveFile.CR_SITE.setWidth(20);
		reserveFile.CR_SITE.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void changed(DataSet dataSet, Column column, Variant variant)
			{
				CR_SITE_changed(dataSet, column, variant);
			}
		});
		reserveFile.CR_PHASE.setWidth(7);
		reserveFile.CR_PHASE.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void changed(DataSet dataSet, Column column, Variant variant)
			{
				CR_PHASE_changed(dataSet, column, variant);
			}
		});
		reserveFile.CR_BLOCK.setWidth(7);
		reserveFile.CR_BLOCK.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void changed(DataSet dataSet, Column column, Variant variant)
			{
				CR_BLOCK_changed(dataSet, column, variant);
			}
		});
		reserveFile.CR_LOT.setWidth(7);
		reserveFile.CR_LOT.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void changed(DataSet dataSet, Column column, Variant variant)
			{
				CR_LOT_changed(dataSet, column, variant);
			}
		});
		reserveFile.CR_TYPE.setVisible(TriStateProperty.FALSE);
		reserveFile.CR_YRS2PAY.setVisible(TriStateProperty.FALSE);
		reserveFile.CR_INT.setVisible(TriStateProperty.FALSE);
		reserveFile.CR_AMORT.setVisible(TriStateProperty.FALSE);
		reserveFile.CR_AGENT.setVisible(TriStateProperty.FALSE);
		reserveFile.CR_AGENT.setPickList(new PickListDescriptor(agentFile, new String[] {"AG_CODE"}, new String[] {"AG_NAME"}, new String[] {"CR_AGENT"}, "AG_NAME", false));
		reserveFile.CR_SDATE.setVisible(TriStateProperty.FALSE);
		reserveFile.CR_STAT.setVisible(TriStateProperty.FALSE);
		reserveFile.CR_CURRENCY.setVisible(TriStateProperty.FALSE);
		reserveFile.CR_CURRENCY.setPickList(new PickListDescriptor(Currency, new String[] {"P_CODE2"}, new String[] {"P_DESC"}, new String[] {"CR_CURRENCY"}, "P_DESC", false));
		reserveFile.CR_FACTOR.setVisible(TriStateProperty.FALSE);
		reserveFile.setSort(new SortDescriptor("", new String[] {"CR_SITE", "CR_PHASE", "CR_BLOCK", "CR_LOT"}, new boolean[] {false, false, false, }, null, 0));
		reserveFile.setColumns(new Column[]
		{
			reserveFile.CR_CODE,
			reserveFile.CR_SITE,
			reserveFile.CR_PHASE,
			reserveFile.CR_BLOCK,
			reserveFile.CR_LOT,
			reserveFile.CR_TYPE,
			reserveFile.CR_SIZE,
			reserveFile.CR_PRICE,
			reserveFile.CR_RESFEE,
			reserveFile.CR_DP,
			reserveFile.CR_BAL,
			reserveFile.CR_YRS2PAY,
			reserveFile.CR_INT,
			reserveFile.CR_AMORT,
			reserveFile.CR_AGENT,
			reserveFile.CR_SDATE,
			reserveFile.CR_STAT,
			reserveFile.CR_CURRENCY,
			reserveFile.CR_FACTOR
		});
		reserveFile.addNavigationListener(new com.borland.dx.dataset.NavigationListener()
		{
			public void navigated(NavigationEvent e)
			{
				reserveFile_navigated(e);
			}
		});
		reserveFile.addEditListener(new EditAdapter()
		{
			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
			{
				reserveFile_adding(dataSet, newRow);
			}
			public void updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
			{
				reserveFile_updating(dataSet, newRow, oldRow);
			}
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				reserveFile_updateError(dataSet, row, ex, response);
			}
		});
		reserveFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent de)
			{
				reserveFile_dataChanged(de);
			}
		});

//Customer DownPayment
		dpFile.CP_CODE.setVisible(TriStateProperty.FALSE);
		dpFile.CP_SITE.setVisible(TriStateProperty.FALSE);
		dpFile.CP_PHASE.setVisible(TriStateProperty.FALSE);
		dpFile.CP_BLOCK.setVisible(TriStateProperty.FALSE);
		dpFile.CP_LOT.setVisible(TriStateProperty.FALSE);
		dpFile.CP_DATE.setAlignment(Alignment.CENTER | Alignment.MIDDLE);
		dpFile.setColumns(new Column[]
		{
			dpFile.CP_CODE,
			dpFile.CP_SITE,
			dpFile.CP_PHASE,
			dpFile.CP_BLOCK,
			dpFile.CP_LOT,
			dpFile.CP_DATE,
			dpFile.CP_AMT
		});
		dpFile.addEditListener(new EditAdapter()
		{
			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
			{
				dpFile_adding(dataSet, newRow);
			}
			public void updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
			{
				dpFile_updating(dataSet, newRow, oldRow);
			}
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				dpFile_updateError(dataSet, row, ex, response);
			}
		});
		dpFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent de)
			{
				dpFile_dataChanged(de);
			}
		});

//Customer Discount
		discFile.CT_CODE.setVisible(TriStateProperty.FALSE);
		discFile.CT_SITE.setVisible(TriStateProperty.FALSE);
		discFile.CT_PHASE.setVisible(TriStateProperty.FALSE);
		discFile.CT_BLOCK.setVisible(TriStateProperty.FALSE);
		discFile.CT_LOT.setVisible(TriStateProperty.FALSE);
		discFile.CT_SEQ.setVisible(TriStateProperty.FALSE);
		discFile.CT_DISC.setWidth(7);
		discFile.setColumns(new Column[]
		{
			discFile.CT_CODE,
			discFile.CT_SITE,
			discFile.CT_PHASE,
			discFile.CT_BLOCK,
			discFile.CT_LOT,
			discFile.CT_SEQ,
			discFile.CT_DISC
		});
		discFile.addEditListener(new EditAdapter()
		{
			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
			{
				discFile_adding(dataSet, newRow);
			}
			public void updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
			{
				discFile_updating(dataSet, newRow, oldRow);
			}
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				discFile_updateError(dataSet, row, ex, response);
			}
		});
		discFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent de)
			{
				discFile_dataChanged(de);
			}
		});

// Currency Code
		Currency.setColumns(new Column[]
		{
			Currency.P_CODE2,
			Currency.P_DESC
		});
		Currency_Provider = new ClientProvider("select P_CODE2, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbCurrency"));
		Currency.setProvider(Currency_Provider);
		Currency.open();

// Site Code
		SiteCode.P_DESC.setWidth(20);
		SiteCode.setColumns(new Column[]
		{
			SiteCode.P_CODE2,
			SiteCode.P_DESC
		});
		SiteCode_Provider = new ClientProvider("select P_CODE2, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbSiteCode"));
		SiteCode.setProvider(SiteCode_Provider);
		SiteCode.open();

//Agent Master (AgentMaster)
		agentFile.setColumns(new Column[]
		{
			agentFile.AG_CODE,
			agentFile.AG_NAME
		});
		agentFile_Provider = new ClientProvider("select AG_CODE, AG_GROUP, AG_NAME from AgentMaster");
		agentFile.setProvider(agentFile_Provider);
		agentFile.open();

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
		jbtn_LotType2.setBorder(null);
		jbtn_LotType1.setBorder(null);

		jL_Discount.setFont(Tahoma11);
		jL_Discount.setText("Discounts :");
		jdbT_Discount.setFont(Tahoma11);
		jdbT_Discount.setColumnHeaderVisible(false);
		jdbT_Discount.setDataSet(discFile);

		jdb_Reserve.setDataSet(reserveFile);
		jdb_Reserve.setEditable(false);


		jPanel_Reserve.setLayout(xyL_Reserve);

		jL_Site.setFont(Tahoma11);
		jL_Site.setText("Site :");
		jcb_Site.setFont(Tahoma11);
		jcb_Site.setColumnName("CR_SITE");
		jcb_Site.setDataSet(reserveFile);

		jL_Phase.setFont(Tahoma11);
		jL_Phase.setText("Phase :");
		jcb_Phase.setFont(Tahoma11);
		jcb_Phase.addItemListener(new ItemListener()
		{
			public void itemStateChanged(ItemEvent e)
			{
				jcb_Phase_itemStateChanged(e);
			}
		});

		jL_LotType.setFont(Tahoma11);
		jL_LotType.setText("Lot Type :");
		jbtn_LotType1.setFont(Tahoma11);
		jbtn_LotType1.setText("Open Lot");
		jbtn_LotType1.setButtonGroup(LotType_Group);
		jbtn_LotType1.setSelectedDataValue("0");
		jbtn_LotType1.setColumnName("CR_TYPE");
		jbtn_LotType1.setDataSet(reserveFile);
		jbtn_LotType2.setFont(Tahoma11);
		jbtn_LotType2.setText("House & Lot");
		jbtn_LotType2.setButtonGroup(LotType_Group);
		LotType_Group.add(jbtn_LotType1);
		LotType_Group.add(jbtn_LotType2);
		jbtn_LotType2.setSelectedDataValue("1");
		jbtn_LotType2.setColumnName("CR_TYPE");
		jbtn_LotType2.setDataSet(reserveFile);

		jL_Block.setFont(Tahoma11);
		jL_Block.setText("Block No. :");
		jcb_Block.setFont(Tahoma11);
		jcb_Block.addItemListener(new ItemListener()
		{
			public void itemStateChanged(ItemEvent e)
			{
				jcb_Block_itemStateChanged(e);
			}
		});

		jL_Lot.setFont(Tahoma11);
		jL_Lot.setText("Lot No. :");
		jcb_Lot.setFont(Tahoma11);
		jcb_Lot.addItemListener(new ItemListener()
		{
			public void itemStateChanged(ItemEvent e)
			{
				jcb_Lot_itemStateChanged(e);
			}
		});

		jL_LotArea.setFont(Tahoma11);
		jL_LotArea.setText("Lot Area :");
		jdb_LotArea.setFont(Tahoma11);
		jdb_LotArea.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_LotArea.setColumnName("CR_SIZE");
		jdb_LotArea.setDataSet(reserveFile);

		jL_ResFee.setFont(Tahoma11);
		jL_ResFee.setText("Reservation Fee :");
		jdb_ResFee.setFont(Tahoma11);
		jdb_ResFee.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_ResFee.setColumnName("CR_RESFEE");
		jdb_ResFee.setDataSet(reserveFile);

		jL_DP.setFont(Tahoma11);
		jL_DP.setText("Downpayment :");
		jdb_DP.setFont(Tahoma11);
		jdb_DP.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_DP.setColumnName("CR_DP");
		jdb_DP.setDataSet(reserveFile);

		jL_Balance.setFont(Tahoma11);
		jL_Balance.setText("Balance :");
		jdb_Balance.setFont(Tahoma11);
		jdb_Balance.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_Balance.setColumnName("CR_BAL");
		jdb_Balance.setDataSet(reserveFile);

		jL_Agent.setFont(Tahoma11);
		jL_Agent.setText("Agent/Broker :");
		jcb_Agent.setFont(Tahoma11);
		jcb_Agent.setColumnName("CR_AGENT");
		jcb_Agent.setDataSet(reserveFile);

		jL_Currency.setFont(Tahoma11);
		jL_Currency.setText("Currency :");
		jdb_Currency.setFont(Tahoma11);
		jdb_Currency.setColumnName("CR_CURRENCY");
		jdb_Currency.setDataSet(reserveFile);

		jL_Factor.setFont(Tahoma11);
		jL_Factor.setText("Conversion Factor :");
		jcb_Factor.setBorder(BorderFactory.createLoweredBevelBorder());
		jcb_Factor.setFont(Tahoma11);
		jcb_Factor.setColumnName("CR_FACTOR");
		jcb_Factor.setDataSet(reserveFile);

		jPanel_ResDetail.setLayout(xyL_ResDetail);
		jL_Yrs2Pay.setFont(Tahoma11);
		jL_Yrs2Pay.setText("No. of years to pay :");
		jdb_Yrs2Pay.setFont(Tahoma11);
		jdb_Yrs2Pay.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_Yrs2Pay.setColumnName("CR_YRS2PAY");
		jdb_Yrs2Pay.setDataSet(reserveFile);

		jL_Interest.setFont(Tahoma11);
		jL_Interest.setText("Monthly Amortization with :");
		jdb_Interest.setFont(Tahoma11);
		jdb_Interest.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_Interest.setColumnName("CR_INT");
		jdb_Interest.setDataSet(reserveFile);

		jL_Interest1.setFont(Tahoma11);
		jL_Interest1.setText("% interest per annum");

		jL_Amort.setFont(Tahoma11);
		jL_Amort.setText("amounting to :");
		jdb_Amort.setFont(Tahoma11);
		jdb_Amort.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_Amort.setText("jdb_Amort");
		jdb_Amort.setColumnName("CR_AMORT");
		jdb_Amort.setDataSet(reserveFile);

		jL_SDate.setFont(Tahoma11);
		jL_SDate.setText("starting on :");
		jdb_SDate.setFont(Tahoma11);
		jdb_SDate.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_SDate.setColumnName("CR_SDATE");
		jdb_SDate.setDataSet(reserveFile);

		jL_EDate.setFont(Tahoma11);
		jL_EDate.setText("until :");
		jdb_EDate.setFont(Tahoma11);
		jdb_EDate.setBorder(BorderFactory.createLoweredBevelBorder());

		jl_DownPayment.setFont(Tahoma11);
		jl_DownPayment.setText("Downpayment Schedule :");
		jdbTableDP.setFont(Tahoma11);
		jdbTableDP.setDataSet(dpFile);

		jSP_Reserve.setLayout(brdL_Reserve);
		jSP_Reserve.addComponentListener(new ComponentAdapter()
		{
			public void componentShown(ComponentEvent e)
			{
				jSP_Reserve_componentShown(e);
			}
			public void componentHidden(ComponentEvent e)
			{
				jSP_Reserve_componentHidden(e);
			}
		});
		jPanel_Reserve.add(jdb_ResFee,		new XYConstraints(115, 62, 92, 20));
		jPanel_Reserve.add(jL_ResFee,		new XYConstraints(25, 63, -1, -1));
		jPanel_Reserve.add(jL_Agent,		new XYConstraints(40, 87, -1, -1));
		jPanel_Reserve.add(jL_Currency,		new XYConstraints(60, 114, -1, -1));
		jPanel_Reserve.add(jL_Phase,		new XYConstraints(75, 38, -1, -1));
		jPanel_Reserve.add(jL_Site,			new XYConstraints(86, 14, -1, -1));
		jPanel_Reserve.add(tSPDownPayment,	new XYConstraints(46, 163, 195, 106));
		jPanel_Reserve.add(jl_DownPayment, new XYConstraints(47, 147, -1, -1));
		jPanel_Reserve.add(jbtn_LotType2, new XYConstraints(545, 11, -1, 20));
		jPanel_Reserve.add(jL_LotType, new XYConstraints(413, 14, -1, -1));
		tSPDownPayment.setFont(Tahoma11);
		tSPDownPayment.getViewport().add(jdbTableDP);
		jPanel_Reserve.add(jcb_Agent, new XYConstraints(115, 88, 195, 20));
		jPanel_Reserve.add(jdb_Currency, new XYConstraints(115, 113, 195, 20));
		jPanel_Reserve.add(jcb_Phase, new XYConstraints(115, 35, 92, 20));
		jPanel_Reserve.add(jL_Block, new XYConstraints(251, 38, -1, -1));
		jPanel_Reserve.add(jcb_Block, new XYConstraints(308, 35, 92, 20));
		jPanel_Reserve.add(jL_Lot, new XYConstraints(420, 38, -1, -1));
		jPanel_Reserve.add(jcb_Lot, new XYConstraints(469, 35, 92, 20));
		jPanel_Reserve.add(jL_LotArea, new XYConstraints(587, 38, -1, -1));
		jPanel_Reserve.add(jdb_LotArea, new XYConstraints(642, 35, 92, 20));
		jSplitP_Reserve.setOrientation(JSplitPane.VERTICAL_SPLIT);
		jSplitP_Reserve.setBottomComponent(jPanel_Reserve);
		tSP_Reserve.setFont(Tahoma11);
		jSplitP_Reserve.setTopComponent(tSP_Reserve);
		jSplitP_Reserve.add(tSP_Reserve, JSplitPane.LEFT);
		jSplitP_Reserve.add(jPanel_Reserve, JSplitPane.RIGHT);
		jSplitP_Reserve.setDividerLocation(100);
		jSplitP_Reserve.setDividerSize(3);

		tSP_Reserve.getViewport().add(jdb_Reserve);

		jPanel_Reserve.add(jcb_Site, new XYConstraints(115, 11, 285, 20));
		jSP_Reserve.add(jSplitP_Reserve, BorderLayout.CENTER);
		jPanel_Reserve.add(jL_Factor, new XYConstraints(367, 116, -1, -1));
		jPanel_Reserve.add(jcb_Factor, new XYConstraints(469, 114, 71, -1));
		jPanel_Reserve.add(jbtn_LotType1, new XYConstraints(469, 11, -1, 20));


		jPanel_Reserve.add(jtb_DPAdd, new XYConstraints(176, 141, -1, -1));
		jPanel_Reserve.add(jtb_DPDel, new XYConstraints(221, 141, -1, -1));
		jPanel_Reserve.add(jtb_DPIns, new XYConstraints(199, 141, -1, -1));

		jPanel_ResDetail.add(jL_EDate, new XYConstraints(111, 103, -1, -1));
		jPanel_ResDetail.add(jL_SDate, new XYConstraints(79, 79, -1, -1));
		jPanel_ResDetail.add(jL_Amort, new XYConstraints(68, 55, -1, -1));
		jPanel_ResDetail.add(jL_Interest, new XYConstraints(7, 31, -1, -1));
		jPanel_ResDetail.add(jdb_Yrs2Pay, new XYConstraints(145, 5, 27, -1));
		jPanel_ResDetail.add(jL_Yrs2Pay, new XYConstraints(37, 7, -1, -1));
		jPanel_Reserve.add(jPanel_ResDetail, new XYConstraints(324, 150, 288, 124));
		jPanel_Reserve.add(jdb_Balance, new XYConstraints(642, 60, 92, 20));
		tSP_Discount.setFont(Tahoma11);
		tSP_Discount.getViewport().add(jdbT_Discount);
		jPanel_Reserve.add(jtb_DiscDel, new XYConstraints(562, 90, -1, -1));
		jPanel_Reserve.add(jtb_DiscAdd, new XYConstraints(562, 55, -1, -1));
		jPanel_Reserve.add(jtb_DiscIns, new XYConstraints(562, 72, -1, -1));
		jPanel_Reserve.add(jL_Discount, new XYConstraints(409, 63, -1, -1));
		jPanel_Reserve.add(jL_DP, new XYConstraints(227, 63, -1, -1));
		jPanel_Reserve.add(jL_Balance, new XYConstraints(598, 64, -1, 12));
		jPanel_Reserve.add(jdb_DP, new XYConstraints(308, 60, 92, 20));
		jPanel_Reserve.add(tSP_Discount, new XYConstraints(469, 60, 92, 45));
		jPanel_ResDetail.add(jdb_Amort, new XYConstraints(145, 53, 92, -1));
		jPanel_ResDetail.add(jdb_SDate, new XYConstraints(145, 76, 60, -1));
		jPanel_ResDetail.add(jdb_Interest, new XYConstraints(145, 29, 27, -1));
		jPanel_ResDetail.add(jdb_EDate, new XYConstraints(145, 100, 60, -1));
		jPanel_ResDetail.add(jL_Interest1, new XYConstraints(175, 31, -1, -1));

//Floating ToolBar Components (DownPayment)
		Functions.setToolBar(getClass(), jtb_DPAdd, "Add new Downpayment", jmn_DPAdd, "add.gif", false);
		jtb_DPAdd.addMouseListener(new IconBox());
		jtb_DPAdd.setPreferredSize(new Dimension(20, 20));

		jmn_DPAdd.setEnabled(true);
		jmn_DPAdd.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Downpayment_Tools(1);
			}
		});

		Functions.setToolBar(getClass(), jtb_DPIns, "Insert new Downpayment", jmn_DPIns, "insert.gif", false);
		jtb_DPIns.addMouseListener(new IconBox());
		jtb_DPIns.setPreferredSize(new Dimension(20, 20));

		jmn_DPIns.setEnabled(true);
		jmn_DPIns.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Downpayment_Tools(2);
			}
		});

		Functions.setToolBar(getClass(), jtb_DPDel, "Delete Doanpayment", jmn_DPDel, "tabdelete.gif", false);
		jtb_DPDel.addMouseListener(new IconBox());
		jtb_DPDel.setPreferredSize(new Dimension(20, 20));

		jmn_DPDel.setEnabled(true);
		jmn_DPDel.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Downpayment_Tools(3);
			}
		});

//Floating ToolBar Components (Discount)
		Functions.setToolBar(getClass(), jtb_DiscAdd, "Add Row", jmn_DiscAdd, "add.gif", false);
		jtb_DiscAdd.addMouseListener(new IconBox());
		jtb_DiscAdd.setPreferredSize(new Dimension(20, 20));

		jmn_DiscAdd.setEnabled(true);
		jmn_DiscAdd.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Discount_Tools(1);
			}
		});

		Functions.setToolBar(getClass(), jtb_DiscIns, "Insert Row", jmn_DiscIns, "insert.gif", false);
		jtb_DiscIns.addMouseListener(new IconBox());
		jtb_DiscIns.setPreferredSize(new Dimension(20, 20));

		jmn_DiscIns.setEnabled(true);
		jmn_DiscIns.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Discount_Tools(2);
			}
		});

		Functions.setToolBar(getClass(), jtb_DiscDel, "Delete Row", jmn_DiscDel, "tabdelete.gif", false);
		jtb_DiscDel.addMouseListener(new IconBox());
		jtb_DiscDel.setPreferredSize(new Dimension(20, 20));

		jmn_DiscDel.setEnabled(true);
		jmn_DiscDel.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Discount_Tools(3);
			}
		});
		add(jSP_Reserve, BorderLayout.CENTER);
	}

	private void Downpayment_Tools(int sw)
	{
		switch (sw)
		{
			case 1:
				dpFile.last();
				dpFile.insertRow(false);
				break;
			case 2:
				dpFile.insertRow(false);
				break;
			case 3:
				dpFile.deleteRow();
				break;
		}
	}

	private void Discount_Tools(int sw)
	{
		switch (sw)
		{
			case 1:
				discFile.last();
				discFile.insertRow(false);
				break;
			case 2:
				discFile.insertRow(false);
				break;
			case 3:
				discFile.deleteRow();
				discFile.saveChanges();
				break;
		}
	}

// Lot Reservation File
	private void reserveFile_updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void reserveFile_dataChanged(DataChangeEvent e)
	{
		if (!callerFrame.getCMenuBar().jFile_Save.isEnabled())
			setSave(true);

		dpFile.first();
		if (dpFile.inBounds())
		{
			while (dpFile.inBounds())
			{
				dpFile.setString("CP_SITE", reserveFile.getString("CR_SITE"));
				dpFile.setString("CP_PHASE", reserveFile.getString("CR_PHASE"));
				dpFile.setString("CP_BLOCK", reserveFile.getString("CR_BLOCK"));
				dpFile.setString("CP_LOT", reserveFile.getString("CR_LOT"));
				dpFile.next();
			}
			dpFile.first();
		}
	}

	private void reserveFile_NewRecord(ReadWriteRow newRow)
	{
		newRow.setBigDecimal("CR_CODE", new BigDecimal(jTF_Code.getText().trim()));
	}

	private void reserveFile_adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
	{
		reserveFile_NewRecord(newRow);
	}

	private void reserveFile_updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
	{
		reserveFile_NewRecord(newRow);
	}

// Downpayment File
	private void dpFile_updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void dpFile_dataChanged(DataChangeEvent e)
	{
		if (!callerFrame.getCMenuBar().jFile_Save.isEnabled())
			setSave(true);
	}

	private void dpFile_NewRecord(ReadWriteRow newRow)
	{
		newRow.setBigDecimal("CP_CODE", new BigDecimal(jTF_Code.getText().trim()));
		newRow.setString("CP_SITE",		reserveFile.getString("CR_SITE"));
		newRow.setString("CP_PHASE",	reserveFile.getString("CR_PHASE"));
		newRow.setString("CP_BLOCK",	reserveFile.getString("CR_BLOCK"));
		newRow.setString("CP_LOT",		reserveFile.getString("CR_LOT"));
	}

	private void dpFile_adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
	{
		dpFile_NewRecord(newRow);
	}

	private void dpFile_updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
	{
		dpFile_NewRecord(newRow);
	}

// Discount File
	private void discFile_updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void discFile_dataChanged(DataChangeEvent e)
	{
		if (!callerFrame.getCMenuBar().jFile_Save.isEnabled())
			setSave(true);
	}

	private void discFile_NewRecord(ReadWriteRow newRow)
	{
		newRow.setBigDecimal("CT_CODE", new BigDecimal(jTF_Code.getText().trim()));
		newRow.setString("CT_SITE",		reserveFile.getString("CR_SITE"));
		newRow.setString("CT_PHASE",	reserveFile.getString("CR_PHASE"));
		newRow.setString("CT_BLOCK",	reserveFile.getString("CR_BLOCK"));
		newRow.setString("CT_LOT",		reserveFile.getString("CR_LOT"));
	}

	private void discFile_adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
	{
		discFile_NewRecord(newRow);
	}

	private void discFile_updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
	{
		discFile_NewRecord(newRow);
		if (In_Update)
			return;

		discFile.post();
		discFile.saveChanges();
	}

	private void jSP_Reserve_componentShown(ComponentEvent e)
	{
		enable_Toolbar();
	}

	private void jSP_Reserve_componentHidden(ComponentEvent e)
	{
		disable_Toolbar();
	}

	private void reserveFile_navigated(NavigationEvent e)
	{
		get_dpFile();
		get_discFile();
		get_Phase();
		get_Block();
		get_Lot();
	}

	private void get_dpFile()
	{
		jdbTableDP.setDataSet(null);
		try
		{
			dpFile.close();
			dpFile_Provider = new ClientProvider
			(
				"select CP_CODE, CP_SITE, CP_PHASE, CP_BLOCK, CP_LOT, CP_DATE, CP_AMT from CustomerDownPay"
				+ " where CP_CODE = "	+ jTF_Code.getText().trim()
				+ " and CP_SITE = '"	+ reserveFile.getString("CR_SITE").trim() + "'"
				+ " and CP_PHASE = '"	+ reserveFile.getString("CR_PHASE").trim() + "'"
				+ " and CP_BLOCK = '"	+ reserveFile.getString("CR_BLOCK").trim() + "'"
				+ " and CP_LOT = '"		+ reserveFile.getString("CR_LOT").trim() + "'", null
			);
			dpFile.setProvider(dpFile_Provider);
			dpFile_Resolver = new ClientResolver(dpFile_Provider.getSQLQuery(), null, new String[] {"CP_CODE", "CP_SITE", "CP_PHASE", "CP_BLOCK", "CP_LOT", "CP_DATE"});
			dpFile.setResolver(dpFile_Resolver);
			dpFile.open();
			if (dpFile.getRowCount() == 0)
				dpFile.insertRow(false);
		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
		jdbTableDP.setDataSet(dpFile);
	}

	private void get_discFile()
	{
		jdbT_Discount.setDataSet(null);
		try
		{
			discFile.close();
			discFile_Provider = new ClientProvider
			(
				"select CT_CODE, CT_SITE, CT_PHASE, CT_BLOCK, CT_LOT, CT_SEQ, CT_DISC from CustomerDiscount"
				+ " where CT_CODE = "	+ jTF_Code.getText().trim()
				+ " and CT_SITE = '"	+ reserveFile.getString("CR_SITE").trim() + "'"
				+ " and CT_PHASE = '"	+ reserveFile.getString("CR_PHASE").trim() + "'"
				+ " and CT_BLOCK = '"	+ reserveFile.getString("CR_BLOCK").trim() + "'"
				+ " and CT_LOT = '"		+ reserveFile.getString("CR_LOT").trim() + "'", null
			);
			discFile.setProvider(discFile_Provider);
			discFile_Resolver = new ClientResolver(discFile_Provider.getSQLQuery(), null, new String[] {"CT_CODE", "CT_SITE", "CT_PHASE", "CT_BLOCK", "CT_LOT", "CT_SEQ", "CT_DISC"});
			discFile.setResolver(discFile_Resolver);
			discFile.open();
			if (discFile.getRowCount() == 0)
				discFile.insertRow(false);
		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
		jdbT_Discount.setDataSet(discFile);
	}

	private void get_Phase()
	{
		int icnt = 0;

		In_Get = true;
		PhaseCode.close();
		PhaseCode_Provider = new ClientProvider("select distinct P_SITE, P_PHASE from PriceList"
			+ "	where P_SITE = '" + reserveFile.getString("CR_SITE").trim() + "'", null);
		PhaseCode.setProvider(PhaseCode_Provider);
		PhaseCode.open();
		jcb_Phase.removeAllItems();
		while (PhaseCode.inBounds())
		{
			jcb_Phase.addItem((String) PhaseCode.getString("P_PHASE"));
			if (PhaseCode.getString("P_PHASE").trim().equals(reserveFile.getString("CR_PHASE").trim()))
				icnt = jcb_Phase.getItemCount();

			PhaseCode.next();
		}
		jcb_Phase.setSelectedIndex(icnt - 1);
		In_Get = false;
	}

	private void get_Block()
	{
		int icnt = 0;

		In_Get = true;
		BlockCode.close();
		BlockCode_Provider = new ClientProvider("select distinct P_SITE, P_PHASE, P_BLOCK from PriceList"
			+ " where P_SITE = '" + reserveFile.getString("CR_SITE").trim() + "'"
			+ " and P_PHASE = '" + reserveFile.getString("CR_PHASE").trim() + "'", null);
		BlockCode.setProvider(BlockCode_Provider);
		BlockCode.open();
		jcb_Block.removeAllItems();
		while (BlockCode.inBounds())
		{
			jcb_Block.addItem(BlockCode.getString("P_BLOCK"));
			if (BlockCode.getString("P_BLOCK").trim().equals(reserveFile.getString("CR_BLOCK").trim()))
				icnt = jcb_Block.getItemCount();

			BlockCode.next();
		}
		jcb_Block.setSelectedIndex(icnt - 1);
		In_Get = false;
	}

	private void get_Lot()
	{
		int icnt = 0;

		In_Get = true;
		LotCode.close();
		LotCode_Provider = new ClientProvider
		(
			"select distinct P_SITE, P_PHASE, P_BLOCK, P_LOT, P_SIZE, P_TYPE, P_PRICE, P_STATUS from PriceList"
			+ " where P_SITE = '" + reserveFile.getString("CR_SITE").trim() + "'"
			+ " and P_PHASE = '" + reserveFile.getString("CR_PHASE").trim() + "'"
			+ " and P_BLOCK = '" + reserveFile.getString("CR_BLOCK").trim() + "'", null
		);
		LotCode.setProvider(LotCode_Provider);
		LotCode.open();
		jcb_Lot.removeAllItems();
		while (LotCode.inBounds())
		{
			jcb_Lot.addItem(LotCode.getString("P_LOT"));
			if (LotCode.getString("P_LOT").trim().equals(reserveFile.getString("CR_LOT").trim()))
				icnt = jcb_Lot.getItemCount();

			LotCode.next();
		}
		jcb_Lot.setSelectedIndex(icnt - 1);
		In_Get = false;
	}

	private void CR_SITE_changed(DataSet dataSet, Column column, Variant variant)
	{
		get_Phase();

		In_Update = true;
		discFile.first();
		while (discFile.inBounds())
		{
			discFile.setString("CT_SITE", reserveFile.getString("CR_SITE"));
			discFile.next();
		}
		discFile.first();

		dpFile.first();
		while (dpFile.inBounds())
		{
			dpFile.setString("CP_SITE", reserveFile.getString("CR_SITE"));
			dpFile.next();
		}
		dpFile.first();
		In_Update = false;
	}

	private void CR_PHASE_changed(DataSet dataSet, Column column, Variant variant)
	{
		discFile.first();

		In_Update = true;
		while (discFile.inBounds())
		{
			discFile.setString("CT_PHASE", reserveFile.getString("CR_PHASE"));
			discFile.next();
		}
		discFile.first();

		dpFile.first();
		while (dpFile.inBounds())
		{
			dpFile.setString("CP_PHASE", reserveFile.getString("CR_PHASE"));
			dpFile.next();
		}
		dpFile.first();
		In_Update = false;
	}

	private void CR_BLOCK_changed(DataSet dataSet, Column column, Variant variant)
	{
		discFile.first();

		In_Update = true;
		while (dpFile.inBounds())
		{
			discFile.setString("CT_BLOCK", reserveFile.getString("CR_BLOCK"));
			discFile.next();
		}
		discFile.first();

		dpFile.first();
		while (dpFile.inBounds())
		{
			dpFile.setString("CP_BLOCK", reserveFile.getString("CR_BLOCK"));
			dpFile.next();
		}
		dpFile.first();
		In_Update = false;
	}

	private void CR_LOT_changed(DataSet dataSet, Column column, Variant variant)
	{
		discFile.first();

		In_Update = true;
		while (discFile.inBounds())
		{
			discFile.setString("CT_LOT", reserveFile.getString("CR_LOT"));
			discFile.next();
		}
		discFile.first();

		dpFile.first();
		while (dpFile.inBounds())
		{
			dpFile.setString("CP_LOT", reserveFile.getString("CR_LOT"));
			dpFile.next();
		}
		dpFile.first();
		In_Update = false;
	}

	private void jcb_Phase_itemStateChanged(ItemEvent e)
	{
		if (In_Get)
			return;

		if (e.getStateChange() == ItemEvent.SELECTED)
		{
			reserveFile.setString("CR_PHASE", (String) jcb_Phase.getSelectedItem());
			reserveFile.post();
			get_Block();
		}
	}

	private void jcb_Block_itemStateChanged(ItemEvent e)
	{
		if (In_Get)
			return;

		if (e.getStateChange() == ItemEvent.SELECTED)
		{
			reserveFile.setString("CR_BLOCK", (String) jcb_Block.getSelectedItem());
			reserveFile.post();
			get_Lot();
		}
	}

	private void jcb_Lot_itemStateChanged(ItemEvent e)
	{
		if (In_Get)
			return;

		if (e.getStateChange() == ItemEvent.SELECTED)
		{
			reserveFile.setBigDecimal("CR_SIZE", LotCode.getBigDecimal("P_SIZE"));
			reserveFile.setShort("CR_TYPE", LotCode.getShort("P_TYPE"));
			reserveFile.setBigDecimal("CR_PRICE", LotCode.getBigDecimal("P_PRICE"));
			reserveFile.setString("CR_LOT", (String) jcb_Lot.getSelectedItem());
			reserveFile.post();
		}
	}

//Common

	public void jTF_Code_actionPerformed(ActionEvent e)
	{
		if (jTF_Code.getText().length() != 0)
		{
			try
			{
				jdb_Reserve.setDataSet(null);
				reserveFile.close();
				reserveFile_Provider = new ClientProvider
				(
					"select CR_CODE, CR_SITE, CR_PHASE, CR_BLOCK, CR_LOT, CR_TYPE, CR_SIZE, CR_PRICE, CR_RESFEE, "
					+ "CR_DP, CR_BAL, CR_YRS2PAY, CR_INT, CR_AMORT, CR_AGENT, CR_SDATE, CR_STAT, CR_CURRENCY, CR_FACTOR "
					+ "from CustomerReservations where CR_CODE = " + jTF_Code.getText().trim(), null
				);
				reserveFile.setProvider(reserveFile_Provider);
				reserveFile_Resolver = new ClientResolver(reserveFile_Provider.getSQLQuery(), null, new String[] {"CR_CODE", "CR_SITE", "CR_PHASE", "CR_BLOCK", "CR_LOT"});
				reserveFile.setResolver(reserveFile_Resolver);
				reserveFile.open();
				if (reserveFile.getRowCount() == 0)
					reserveFile.insertRow(false);

				jdb_Reserve.setDataSet(reserveFile);

				get_discFile();
				get_dpFile();
				get_Phase();
				get_Block();
				get_Lot();

				callerFrame.getCMenuBar().jEdit_Reset.setEnabled(true);
				callerFrame.getCMenuBar().jEdit_Delete.setEnabled(true);

				callerFrame.getCToolBar().tbReset.setEnabled(true);
				callerFrame.getCToolBar().tbDelete.setEnabled(true);

				callerFrame.getCMenuBar().jFile_Save.setEnabled(false);
				callerFrame.getCToolBar().tbSave.setEnabled(false);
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
			In_Update = true;
			discFile.first();
			int rcnt = 0;
			while (discFile.inBounds())
			{
				discFile.setInt("CT_SEQ", ++rcnt);
				discFile.next();
			}
			discFile.saveChanges();
			In_Update = false;

			discFile.post();
			discFile.saveChanges();

			dpFile.post();
			dpFile.saveChanges();

			reserveFile.post();
			reserveFile.saveChanges();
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
			reserveFile.deleteAllRows();
			dpFile.deleteAllRows();
			discFile.deleteAllRows();
			CheckandSave();
		}
	}

	private void jEdit_Reset_actionPerformed(ActionEvent e)
	{
		callerFrame.getNewRecord().setVisible(false);

		Currency.refresh();
		SiteCode.refresh();
		agentFile.refresh();

		PhaseCode.close();
		BlockCode.close();
		LotCode.close();

		reserveFile.close();
		dpFile.close();
		discFile.close();

		callerFrame.getCToolBar().tbDelete.setEnabled(false);
		callerFrame.getCToolBar().tbReset.setEnabled(false);

		callerFrame.getCMenuBar().jEdit_Delete.setEnabled(false);
		callerFrame.getCMenuBar().jEdit_Reset.setEnabled(false);

		disable_Toolbar();
		setSave(false);
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		if (jSP_Reserve.isVisible())
		{
			reserveFile.last();
			reserveFile.insertRow(false);
		}
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		if (jSP_Reserve.isVisible())
			reserveFile.insertRow(false);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		if (jSP_Reserve.isVisible())
		{
			dpFile.deleteAllRows();
			discFile.deleteAllRows();
			discFile.saveChanges();
			reserveFile.deleteRow();
		}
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
