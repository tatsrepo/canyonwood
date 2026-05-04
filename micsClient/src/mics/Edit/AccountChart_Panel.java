package mics.Edit;

import java.awt.*;
import java.awt.event.*;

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

public class AccountChart_Panel extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;

	static Font				Tahoma11				= new Font("Tahoma", 0, 11);
	DBDisposeMonitor		dBDisposeMonitor		= new DBDisposeMonitor();

//Account Chart Master
	private AccountMaster	ChartMaster				= new AccountMaster();
	private ClientProvider	ChartMaster_Provider;
	private ClientResolver	ChartMaster_Resolver;

//Account Chart Detail
	private AccountDetail	ChartDetail				= new AccountDetail();
	private ClientProvider	ChartDetail_Provider;

//Account Chart Master (Parent)
	private AccountMaster	ParentAcct				= new AccountMaster();
	private ClientProvider	ParentAcct_Provider;

//Account Chart Master (Merge)
	private AccountMaster	MergeAcct				= new AccountMaster();
	private ClientProvider	MergeAcct_Provider;

//Account Group
	private CodeFile		GroupCode				= new CodeFile();
	private ClientProvider	GroupCode_Provider;

//GL Interface
	private ParameterFile	GLICode					= new ParameterFile();
	private ClientProvider	GLICode_Provider;

//Menu/Tool Bar
	private MicsToolBar		jToolBar;

//Inquire Items
	private JMenuItem		jmInq_Code				= new JMenuItem();
	private JMenuItem		jmInq_Parent			= new JMenuItem();
	private JMenuItem		jmInq_Merge				= new JMenuItem();

//Components
	private BorderLayout	bdrL_Body				= new BorderLayout();
	private JPanel			jPanel_Body				= new JPanel();

	private FlowLayout		flowL_Header			= new FlowLayout();
	private JPanel			jPanel_Head				= new JPanel();

	private UCTextField		jTF_Code				= new UCTextField();
	private JLabel			jL_Code					= new JLabel();
	private TBLabel			jInq_Code				= new TBLabel();
	private JLabel			jL_AcctName				= new JLabel();

	private JTabbedPane		jTabbedPane				= new JTabbedPane();

	private JPanel			jPanel_Information		= new JPanel();
	private XYLayout		xYL_Information			= new XYLayout();

	private JLabel			jL_AccountName			= new JLabel();
	private JdbTextField	jTF_AccountName			= new JdbTextField();
	private JLabel			jL_Type					= new JLabel();
	private ButtonGroup		btnGroup_Type			= new ButtonGroup();
	private JdbRadioButton	jRB_Type_GEN			= new JdbRadioButton();
	private JdbRadioButton	jRB_Type_DET			= new JdbRadioButton();
	private JLabel			jL_Group				= new JLabel();
	private JdbComboBox		jCB_Group				= new JdbComboBox();
	private JLabel			jL_Level				= new JLabel();
	private JdbTextField	jTF_Level				= new JdbTextField();
	private JLabel			jL_Parent				= new JLabel();
	private JdbTextField	jTF_Parent				= new JdbTextField();
	private TBLabel			jInq_Parent				= new TBLabel();
	private JLabel			jL_txParent				= new JLabel();
	private JLabel			jL_GLI					= new JLabel();
	private JdbComboBox		jCB_GLI					= new JdbComboBox();
	private JLabel			jL_Merge				= new JLabel();
	private JdbTextField	jTF_Merge				= new JdbTextField();
	private TBLabel			jInq_Merge				= new TBLabel();
	private JLabel			jL_txMerge				= new JLabel();
	private JLabel			jL_Recon				= new JLabel();
	private ButtonGroup		btnGroup_Recon			= new ButtonGroup();
	private JdbRadioButton	jRB_Recon_Y				= new JdbRadioButton();
	private JdbRadioButton	jRB_Recon_N				= new JdbRadioButton();
	private ButtonGroup		btnGroup_Normal			= new ButtonGroup();
	private JdbRadioButton	jRB_Normal_DR			= new JdbRadioButton();
	private JdbRadioButton	jRB_Normal_CR			= new JdbRadioButton();

	private JLabel			jL_Normal				= new JLabel();

	private JPanel			jPanel_Detail			= new JPanel();
	private BorderLayout	bdrL_Detail				= new BorderLayout();
	private TableScrollPane tSP_Detail				= new TableScrollPane();
	private JdbTable		jdbDetail				= new JdbTable();

	private JPanel			jPanel_Balance			= new JPanel();
	private BorderLayout	bdrL_Balance			= new BorderLayout();
	private TableScrollPane	tSP_Balance				= new TableScrollPane();
	private JdbTable		jdbBalance				= new JdbTable();

// Parameter Row
	private Column			param_AcctM				= new Column();
	private Column			param_AcctD				= new Column();
	private Column			param_Parent			= new Column();
	private Column			param_Merge				= new Column();

	public AccountChart_Panel(Boolean istask, TaskInFrame frame)
	{
		setTitle("Chart of Accounts");
		callerFrame	= frame;
		isTask		= istask.booleanValue();
		try
		{
			jbInit();
			callerFrame.setJMenuBar(jMenuBar);
			callerFrame.addInternalFrameListener(new InternalFrameAdapter()
			{
				public void internalFrameClosing(InternalFrameEvent e)
				{
					this_internalFrameClosing(e);
				}
			});
		}
		catch(Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void jbInit() throws Exception
	{
		jMenuBar = new MicsMenuBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_DELETE);
		jToolBar = new MicsToolBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_DELETE);

		setLayout(new BorderLayout());
		dBDisposeMonitor.setDataAwareComponentContainer(this);
// Parameter Row
		param_AcctM.setColumnName("pAC_CODE");
		param_AcctM.setDataType(Variant.STRING);

		param_AcctD.setColumnName("pAC_CODE");
		param_AcctD.setDataType(Variant.STRING);

		param_Parent.setColumnName("pAC_CODE");
		param_Parent.setDataType(Variant.STRING);

		param_Merge.setColumnName("pAC_CODE");
		param_Merge.setDataType(Variant.STRING);

//Chart of Acounts Master
		ChartMaster_Provider = new ClientProvider("select AC_CODE, AC_NAME, AC_LEVEL, AC_TYPE, AC_GROUP, AC_PARENT, AC_MERGE, AC_RECON, AC_GLI, AC_NORMAL, AC_BEGDR, AC_BEGCR, AC_LSTYR from AccountChartMaster where AC_CODE = :pAC_CODE", new Column[] {param_AcctM});
		ChartMaster.setProvider(ChartMaster_Provider);
		ChartMaster_Resolver = new ClientResolver(ChartMaster_Provider.getSQLQuery(), new Column[] {param_AcctM}, new String[] {"AC_CODE"});
		ChartMaster.setResolver(ChartMaster_Resolver);
		ChartMaster.AC_GROUP.setPickList(new PickListDescriptor(GroupCode, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"AC_GROUP"}, "P_DESC", false));
		ChartMaster.AC_PARENT.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void validate(DataSet dataSet, Column column, Variant variant) throws Exception, DataSetException, Exception, DataSetException
			{
				try
				{
					AC_PARENT_validate(dataSet, column, variant);
				}
				catch (Exception ex)
				{
					Functions.ErrorMessage(ex.getMessage());
					jTF_Parent.requestFocus();
				}
			}
		});
		ChartMaster.AC_MERGE.addColumnChangeListener(new com.borland.dx.dataset.ColumnChangeAdapter()
		{
			public void validate(DataSet dataSet, Column column, Variant variant) throws Exception, DataSetException
			{
				try
				{
					AC_MERGE_validate(dataSet, column, variant);
				}
				catch (Exception ex)
				{
					Functions.ErrorMessage(ex.getMessage());
					jTF_Merge.requestFocus();
				}
			}
		});
		ChartMaster.AC_GLI.setPickList(new PickListDescriptor(GLICode, new String[] {"SET_NAME"}, new String[] {"SET_DESC"}, new String[] {"AC_GLI"}, "SET_DESC", false));
		ChartMaster.setColumns(new Column[]
		{
			ChartMaster.AC_CODE,
			ChartMaster.AC_NAME,
			ChartMaster.AC_LEVEL,
			ChartMaster.AC_TYPE,
			ChartMaster.AC_GROUP,
			ChartMaster.AC_PARENT,
			ChartMaster.AC_MERGE,
			ChartMaster.AC_RECON,
			ChartMaster.AC_GLI,
			ChartMaster.AC_NORMAL,
			ChartMaster.AC_BEGDR,
			ChartMaster.AC_BEGCR,
			ChartMaster.AC_LSTYR
		});
		ChartMaster.addEditListener(new EditAdapter()
		{
			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
			{
				ChartMaster_adding(dataSet, newRow);
			}
			public void updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
			{
				ChartMaster_updating(dataSet, newRow, oldRow);
			}
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				ChartMaster_updateError(dataSet, row, ex, response);
			}
		});
		ChartMaster.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent de)
			{
				ChartMaster_dataChanged(de);
			}
		});

//Chart of Acounts Detail
		ChartDetail_Provider = new ClientProvider("select AC_CODE, AC_CYCLE, AC_PDR, AC_PCR, AC_BUD from AccountChartDetail where AC_CODE = :pAC_CODE",  new Column[] {param_AcctD});
		ChartDetail.setProvider(ChartDetail_Provider);
		ChartDetail.AC_CODE.setEditable(false);
		ChartDetail.AC_CODE.setVisible(TriStateProperty.FALSE);
		ChartDetail.AC_CYCLE.setEditable(false);
		ChartDetail.AC_PDR.setEditable(false);
		ChartDetail.AC_PCR.setEditable(false);
		ChartDetail.AC_BALANCE.setEditable(false);
		ChartDetail.AC_BUDGET.setEditable(false);
		ChartDetail.AC_VARIANCE.setEditable(false);
		ChartDetail.setColumns(new Column[]
		{
			ChartDetail.AC_CODE,
			ChartDetail.AC_CYCLE,
			ChartDetail.AC_PDR,
			ChartDetail.AC_PCR,
			ChartDetail.AC_BALANCE,
			ChartDetail.AC_BUDGET,
			ChartDetail.AC_VARIANCE
		});
		ChartDetail.addCalcFieldsListener(new CalcFieldsListener()
		{
			public void calcFields(ReadRow readRow, DataRow dataRow, boolean boolean1)
			{
				ChartDetail_calcFields(readRow, dataRow, boolean1);
			}
		});

// Parent Account
		ParentAcct_Provider = new ClientProvider("select AC_NAME from AccountChartMaster where AC_CODE = :pAC_CODE",  new Column[] {param_Parent});
		ParentAcct.setProvider(ParentAcct_Provider);

// Merge Account
		MergeAcct_Provider = new ClientProvider("select AC_NAME from AccountChartMaster where AC_CODE = :pAC_CODE",  new Column[] {param_Merge});
		MergeAcct.setProvider(MergeAcct_Provider);

// Group Code (CodeFile)
		GroupCode_Provider = new ClientProvider("select P_SELE, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbGroup"));
		GroupCode.setProvider(GroupCode_Provider);
		GroupCode.setColumns(new Column[] {GroupCode.P_SELE, GroupCode.P_DESC});
		GroupCode.open();

// GLInterface Code (ParameterFile)
		GLICode_Provider = new ClientProvider("select SET_NAME, SET_DESC, SET_VALUE from ParameterFile where SET_NAME like 'gli_%'");
		GLICode.setProvider(GLICode_Provider);
		GLICode.setColumns(new Column[] {GLICode.SET_NAME, GLICode.SET_DESC, GLICode.SET_VALUE});
		GLICode.open();

// Menu
		jMenuBar.jFile_Save.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				jFile_Save_actionPerformed(ae);
			}
		});
		jMenuBar.jFile_Print.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				jFile_Print_actionPerformed(ae);
			}
		});
		if (!isTask)
		{
			jMenuBar.jFile_Close.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent ae)
				{
					jFile_Close_actionPerformed(ae);
				}
			});
		}
		jMenuBar.jEdit_Reset.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				jEdit_Reset_actionPerformed(ae);
			}
		});
		jMenuBar.jEdit_Add.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				jEdit_Add_actionPerformed(ae);
			}
		});
		jMenuBar.jEdit_Delete.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				jEdit_Delete_actionPerformed(ae);
			}
		});

		jPanel_Balance.setLayout(bdrL_Balance);

//======ToolBar Components
		if (!isTask)
		   jToolBar.setAction(jToolBar.tbClose,	jMenuBar.jFile_Close,	true);

		jToolBar.setAction(jToolBar.tbPrint,	jMenuBar.jFile_Print,	true);
		jToolBar.setAction(jToolBar.tbSave,		jMenuBar.jFile_Save,	false);
		jToolBar.setAction(jToolBar.tbReset,	jMenuBar.jEdit_Reset,	false);
		jToolBar.setAction(jToolBar.tbDelete,	jMenuBar.jEdit_Delete,	false);

//Inquire Components
		Functions.setToolBar(getClass(), jInq_Code, "Search Account Code", jmInq_Code, "inquire.gif", true);
		jInq_Code.addMouseListener(new IconBox());
		jInq_Code.setPreferredSize(new Dimension(20, 20));
		jmInq_Code.setEnabled(true);
		jmInq_Code.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Inq_AcctCode();
			}
		});

		Functions.setToolBar(getClass(), jInq_Parent, "Search Parent Code", jmInq_Parent, "inquire.gif", false);
		jInq_Parent.addMouseListener(new IconBox());
		jInq_Parent.setPreferredSize(new Dimension(20, 20));
		jmInq_Parent.setEnabled(true);
		jmInq_Parent.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Inq_ParentCode();
			}
		});

		Functions.setToolBar(getClass(), jInq_Merge, "Search Merge Account", jmInq_Merge, "inquire.gif", false);
		jInq_Merge.addMouseListener(new IconBox());
		jInq_Merge.setPreferredSize(new Dimension(20, 20));
		jmInq_Merge.setEnabled(true);
		jmInq_Merge.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Inq_MergeCode();
			}
		});

//Components
		flowL_Header.setAlignment(FlowLayout.LEFT);
		jPanel_Head.setLayout(flowL_Header);
		jPanel_Head.setBorder(BorderFactory.createEtchedBorder());
		jL_Code.setFont(Tahoma11);
		jL_Code.setText("Account Code : ");
		jTF_Code.setPreferredSize(new Dimension(100, 20));
		jTF_Code.setFont(Tahoma11);
		jTF_Code.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_Code.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jTF_Code_actionPerformed(e);
			}
		});
		jTF_Code.addKeyListener(new KeyAdapter()
		{
			public void keyPressed(KeyEvent e)
			{
				jTF_Code_keyPressed(e);
			}
		});

		jPanel_Head.add(jL_Code);
		jPanel_Head.add(jTF_Code);
		jPanel_Head.add(jInq_Code);
		jPanel_Head.add(jL_AcctName);

		jPanel_Body.setLayout(bdrL_Body);

		jTabbedPane.setFont(Tahoma11);
		jTabbedPane.setEnabled(false);

		jPanel_Information.setBorder(BorderFactory.createEtchedBorder());
		jPanel_Information.setLayout(xYL_Information);

		jL_AccountName.setFont(Tahoma11);
		jL_AccountName.setText("Account Name :");

		jTF_AccountName.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_AccountName.setColumnName("AC_NAME");
		jTF_AccountName.setDataSet(ChartMaster);

		jL_Type.setFont(Tahoma11);
		jL_Type.setText("Type :");

		jRB_Type_GEN.setFont(Tahoma11);
		jRB_Type_GEN.setBorder(null);
		jRB_Type_GEN.setText("General");
		jRB_Type_GEN.setButtonGroup(btnGroup_Type);
		jRB_Type_GEN.setColumnName("AC_TYPE");
		jRB_Type_GEN.setDataSet(ChartMaster);
		jRB_Type_GEN.setSelectedDataValue("1");

		jRB_Type_DET.setFont(Tahoma11);
		jRB_Type_DET.setBorder(null);
		jRB_Type_DET.setText("Detail");
		jRB_Type_DET.setButtonGroup(btnGroup_Type);
		jRB_Type_DET.setColumnName("AC_TYPE");
		jRB_Type_DET.setDataSet(ChartMaster);
		jRB_Type_DET.setSelectedDataValue("2");

		jL_Group.setFont(Tahoma11);
		jL_Group.setText("Group :");
		jCB_Group.setFont(Tahoma11);
		jCB_Group.setPreferredSize(new Dimension(31, 20));
		jCB_Group.setColumnName("AC_GROUP");
		jCB_Group.setDataSet(ChartMaster);
		jCB_Group.setBorder(null);

		jL_Level.setFont(Tahoma11);
		jL_Level.setText("Level :");
		jTF_Level.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_Level.setColumnName("AC_LEVEL");
		jTF_Level.setDataSet(ChartMaster);

		jL_Parent.setFont(Tahoma11);
		jL_Parent.setText("Parent Code :");
		jTF_Parent.setColumnName("AC_PARENT");
		jTF_Parent.setDataSet(ChartMaster);
		jTF_Parent.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_Parent.addKeyListener(new KeyAdapter()
		{
			public void keyPressed(KeyEvent e)
			{
				jTF_Parent_keyPressed(e);
			}
		});

		jL_GLI.setFont(new Font("Tahoma", 0, 10));
		jL_GLI.setText("GL Interface :");
		jCB_GLI.setFont(new Font("Tahoma", 0, 10));
		jCB_GLI.setPreferredSize(new Dimension(31, 22));
		jCB_GLI.setColumnName("AC_GLI");
		jCB_GLI.setDataSet(ChartMaster);
		jCB_GLI.addKeyListener(new java.awt.event.KeyAdapter()
		{
			public void keyPressed(KeyEvent e)
			{
				jCB_GLI_keyPressed(e);
			}
		});

		jL_Merge.setFont(Tahoma11);
		jL_Merge.setText("Consolidation :");
		jTF_Merge.setColumnName("AC_MERGE");
		jTF_Merge.setDataSet(ChartMaster);
		jTF_Merge.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_Merge.addKeyListener(new KeyAdapter()
		{
			public void keyPressed(KeyEvent ke)
			{
				jTF_Merge_keyPressed(ke);
			}
		});

		jL_Recon.setFont(Tahoma11);
		jL_Recon.setText("Reconcile :");
		jRB_Recon_Y.setFont(Tahoma11);
		jRB_Recon_Y.setBorder(null);
		jRB_Recon_Y.setText("Yes");
		jRB_Recon_Y.setButtonGroup(btnGroup_Recon);
		jRB_Recon_Y.setColumnName("AC_RECON");
		jRB_Recon_Y.setDataSet(ChartMaster);
		jRB_Recon_Y.setSelectedDataValue("1");

		jRB_Recon_N.setFont(Tahoma11);
		jRB_Recon_N.setBorder(null);
		jRB_Recon_N.setText("No");
		jRB_Recon_N.setButtonGroup(btnGroup_Recon);
		jRB_Recon_N.setColumnName("AC_RECON");
		jRB_Recon_N.setDataSet(ChartMaster);
		jRB_Recon_N.setSelectedDataValue("0");

		jL_Normal.setFont(Tahoma11);
		jL_Normal.setText("Normal Balance :");
		jRB_Normal_DR.setFont(Tahoma11);
		jRB_Normal_DR.setBorder(null);
		jRB_Normal_DR.setText("Debit");
		jRB_Normal_DR.setButtonGroup(btnGroup_Normal);
		jRB_Normal_DR.setColumnName("AC_NORMAL");
		jRB_Normal_DR.setDataSet(ChartMaster);
		jRB_Normal_DR.setSelectedDataValue("1");

		jRB_Normal_CR.setFont(Tahoma11);
		jRB_Normal_CR.setBorder(null);
		jRB_Normal_CR.setText("Credit");
		jRB_Normal_CR.setButtonGroup(btnGroup_Normal);
		jRB_Normal_CR.setColumnName("AC_NORMAL");
		jRB_Normal_CR.setDataSet(ChartMaster);
		jRB_Normal_CR.setSelectedDataValue("2");

		jPanel_Information.add(jL_AccountName,	new XYConstraints(12, 9, -1, -1));
		jPanel_Information.add(jL_txParent,		new XYConstraints(234, 111, 223, -1));
		jPanel_Information.add(jL_txMerge,		new XYConstraints(234, 161, 223, -1));
		jdbDetail.setDataSet(ChartDetail);
		tSP_Detail.getViewport().add(jdbDetail);
		jPanel_Detail.setBorder(BorderFactory.createEtchedBorder());
		jPanel_Detail.setLayout(bdrL_Detail);
		jPanel_Detail.add(tSP_Detail,  BorderLayout.CENTER);

		tSP_Balance.getViewport().add(jdbBalance);
		jPanel_Balance.setBorder(BorderFactory.createEtchedBorder());
		jPanel_Balance.add(tSP_Balance, BorderLayout.CENTER);

		jTabbedPane.add(jPanel_Information, "Information");
		jTabbedPane.add(jPanel_Detail, "Detail");
		jTabbedPane.add(jPanel_Balance, "Balance");

		jPanel_Body.add(jPanel_Head, BorderLayout.NORTH);
		jPanel_Body.add(jTabbedPane, BorderLayout.CENTER);

		jPanel_Information.add(jL_Normal, new XYConstraints(8, 212, -1, -1));
		jPanel_Information.add(jL_Type, new XYConstraints(57, 35, -1, -1));
		jPanel_Information.add(jL_Group, new XYConstraints(52, 60, -1, -1));
		jPanel_Information.add(jL_Level, new XYConstraints(56, 86, -1, -1));
		jPanel_Information.add(jL_Parent, new XYConstraints(21, 111, -1, -1));
		jPanel_Information.add(jL_GLI, new XYConstraints(26, 137, -1, -1));
		jPanel_Information.add(jL_Merge, new XYConstraints(17, 161, -1, -1));
		jPanel_Information.add(jL_Recon, new XYConstraints(36, 187, -1, -1));
		jPanel_Information.add(jTF_AccountName, new XYConstraints(101, 7, 252, -1));
		jPanel_Information.add(jRB_Type_DET, new XYConstraints(177, 35, -1, -1));
		jPanel_Information.add(jInq_Parent, new XYConstraints(207, 108, -1, -1));
		jPanel_Information.add(jInq_Merge, new XYConstraints(207, 158, -1, -1));
		jPanel_Information.add(jRB_Type_GEN, new XYConstraints(101, 35, 70, -1));
		jPanel_Information.add(jCB_Group, new XYConstraints(101, 57, 252, 20));
		jPanel_Information.add(jTF_Level, new XYConstraints(101, 84, 20, -1));
		jPanel_Information.add(jTF_Parent, new XYConstraints(101, 109, 104, -1));
		jPanel_Information.add(jCB_GLI, new XYConstraints(101, 133, 252, 20));
		jPanel_Information.add(jTF_Merge, new XYConstraints(101, 159, 104, -1));
		jPanel_Information.add(jRB_Recon_Y, new XYConstraints(101, 187, 48, -1));
		jPanel_Information.add(jRB_Normal_DR, new XYConstraints(101, 212, 59, -1));
		jPanel_Information.add(jRB_Recon_N, new XYConstraints(177, 187, -1, -1));
		jPanel_Information.add(jRB_Normal_CR, new XYConstraints(177, 212, -1, -1));

		add(jToolBar, BorderLayout.NORTH);
		add(jPanel_Body, BorderLayout.CENTER);
	}

	private boolean ChartMaster_Save()
	{
		try
		{
			ChartMaster.saveChanges();
			jMenuBar.jFile_Save.setEnabled(false);
			jToolBar.tbSave.setEnabled(false);
			return true;
		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
			return false;
		}
	}

	private void Inq_AcctCode()
	{
		QueryDialog QFrame = new QueryDialog();
		QFrame.setCaption("Search Account Code");
		QFrame.setQueryFile("AccountChart");
		QFrame.setReturnField("AC_CODE");
		if (QFrame.ExecuteQuery())
		{
			QFrame.show();
			if(QFrame.modalResult)
			{
				jTF_Code.requestFocus();
				jTF_Code.setText(QFrame.getReturnValue());
			}
		}
		QFrame.dispose();
	}

	private void jTF_Code_actionPerformed(ActionEvent e)
	{
		if (jTF_Code.getText().length() != 0)
		{
			ChartMaster_Provider.setProvideParams(0, jTF_Code.getText().trim());
			ChartMaster_Resolver.setResolveParams(0, jTF_Code.getText().trim());
			ChartMaster.refresh();
			if (!ChartMaster.inBounds())
				Functions.ErrorMessage("Account Code not in file!");
			else
			{
				try
				{
					ChartDetail_Provider.setProvideParams(0, jTF_Code.getText().trim());
					ChartDetail.refresh();
				}
				catch (Exception ex)
				{}

				jL_AcctName.setText(ChartMaster.getString("AC_NAME").trim());

				jMenuBar.jEdit_Reset.setEnabled(true);
				jMenuBar.jEdit_Add.setEnabled(true);
				jMenuBar.jEdit_Delete.setEnabled(true);

				jToolBar.tbReset.setEnabled(true);
				jToolBar.tbAdd.setEnabled(true);
				jToolBar.tbDelete.setEnabled(true);

				ChartMaster.validate();
				jTabbedPane.setEnabled(true);
				Functions.disablePanel(jPanel_Head);
				Functions.enablePanel(jPanel_Information);
				Functions.enablePanel(jPanel_Detail);
				Functions.enablePanel(jPanel_Balance);
			}
		}
	}

	private void jTF_Code_keyPressed(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_F2)
			Inq_AcctCode();
	}

	private void Inq_ParentCode()
	{
		QueryDialog QFrame = new QueryDialog();
		QFrame.setCaption("Search Parent Code");
		QFrame.setQueryFile("AccountChart");
		QFrame.setReturnField("AC_CODE");
		if (QFrame.ExecuteQuery())
		{
			QFrame.show();
			if(QFrame.modalResult)
			{
				jTF_Parent.requestFocus();
				jTF_Parent.setText(QFrame.getReturnValue());
			}
		}
		QFrame.dispose();
	}

	private void jTF_Parent_keyPressed(KeyEvent ke)
	{
		if (ke.getKeyCode() == KeyEvent.VK_F2)
			Inq_ParentCode();
	}

	private void Inq_MergeCode()
	{
		QueryDialog QFrame = new QueryDialog();
		QFrame.setCaption("Search Merge Account");
		QFrame.setQueryFile("AccountChart");
		QFrame.setReturnField("AC_CODE");
		if (QFrame.ExecuteQuery())
		{
			QFrame.show();
			if(QFrame.modalResult)
			{
				jTF_Merge.requestFocus();
				jTF_Merge.setText(QFrame.getReturnValue());
			}
		}
		QFrame.dispose();
	}

	private void jTF_Merge_keyPressed(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_F2)
			Inq_MergeCode();
	}

	void jCB_GLI_keyPressed(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_SPACE && e.isControlDown())
			ChartMaster.setString("AC_GLI", null);
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		if (ChartMaster_Save())
			jEdit_Reset_actionPerformed(e);
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repAccountChart");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		ChartMaster.last();
		ChartMaster.insertRow(false);
	}

	private void jEdit_Delete_actionPerformed(ActionEvent e)
	{
		if (ChartMaster.getBigDecimal("AC_BEGDR").intValue() + ChartMaster.getBigDecimal("AC_BEGCR").intValue() + ChartMaster.getBigDecimal("AC_LSTYR").intValue() != 0)
			Functions.ErrorMessage("Cannot delete an account that has existing balance.");
		else
		{
			if (Functions.ConfirmMessage(getTitle(), "Are you sure you want to delete this record?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
			{
				ChartMaster.deleteRow();
				jEdit_Reset_actionPerformed(e);
			}
		}
	}

	private void jEdit_Reset_actionPerformed(ActionEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			int ans = Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_CANCEL_OPTION);
			if (ans == JOptionPane.CANCEL_OPTION)
				return;
			else if (ans == JOptionPane.YES_OPTION)
				ChartMaster_Save();
		}

		GroupCode.refresh();
		GLICode.refresh();

		ChartDetail.empty();
		ChartMaster.empty();

		jToolBar.tbSave.setEnabled(false);
		jToolBar.tbAdd.setEnabled(false);
		jToolBar.tbDelete.setEnabled(false);
		jToolBar.tbReset.setEnabled(false);

		jMenuBar.jFile_Save.setEnabled(false);
		jMenuBar.jEdit_Add.setEnabled(false);
		jMenuBar.jEdit_Delete.setEnabled(false);
		jMenuBar.jEdit_Reset.setEnabled(false);

		jInq_Code.setEnabled(true);
		jTF_Code.setEnabled(true);

		jL_AcctName.setText(null);
		jTF_Code.setText(null);

		jTabbedPane.setEnabled(false);
		Functions.enablePanel(jPanel_Balance);
		Functions.enablePanel(jPanel_Head);
		Functions.disablePanel(jPanel_Detail);
		Functions.disablePanel(jPanel_Balance);
		Functions.disablePanel(jPanel_Information);

		jTF_Code.requestFocus();
	}

	private void ChartMaster_updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void ChartMaster_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
		{
			jMenuBar.jFile_Save.setEnabled(true);
			jToolBar.tbSave.setEnabled(true);
		}
	}

	private void ChartMaster_NewRecord(ReadWriteRow newRow)
	{
		newRow.setString("AC_CODE", jTF_Code.getText());
	}

	private void ChartMaster_adding(DataSet dataset, ReadWriteRow newRow) throws Exception
	{
		ChartMaster_NewRecord(newRow);
	}

	private void ChartMaster_updating(DataSet dataset, ReadWriteRow newRow, ReadRow oldRow) throws Exception
	{
		ChartMaster_NewRecord(newRow);
	}

	private void this_internalFrameClosing(InternalFrameEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			if (Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
				ChartMaster_Save();
		}
		jMenuBar.jFile_Save.setEnabled(false);
	}

	void ChartDetail_calcFields(ReadRow readRow, DataRow dataRow, boolean bool)
	{
		dataRow.setBigDecimal("AC_VARIANCE", readRow.getBigDecimal("AC_PCR").subtract(readRow.getBigDecimal("AC_PDR")));
		dataRow.setBigDecimal("AC_BALANCE", readRow.getBigDecimal("AC_BUD").subtract(dataRow.getBigDecimal("AC_VARIANCE")));
	}

	void AC_PARENT_validate(DataSet dataSet, Column column, Variant variant) throws Exception, DataSetException
	{
		if (jTF_Parent.getText().length() == 0 && ChartMaster.getShort("AC_LEVEL") > 1)
			throw new Exception("Must enter Parent Code!!!");

		if (jTF_Parent.getText().length() > 0 && ChartMaster.getShort("AC_LEVEL") == 1)
			throw new Exception("Account Level 1 cannot have a Parent Code!!!");

		if (jTF_Parent.getText().length() > 0)
		{
			ParentAcct_Provider.setProvideParams(0, jTF_Parent.getText().trim());
			ParentAcct.refresh();
			if (!ParentAcct.inBounds())
				throw new Exception("Parent Account not in file!");

			jL_txParent.setText(ParentAcct.getString("AC_NAME"));
			ParentAcct.close();
		}
		else
			jL_txParent.setText(null);
	}

	void AC_MERGE_validate(DataSet dataSet, Column column, Variant variant) throws Exception, DataSetException
	{
		if (jTF_Merge.getText().length() > 0)
		{
			MergeAcct_Provider.setProvideParams(0, jTF_Merge.getText().trim());
			MergeAcct.refresh();
			if (!MergeAcct.inBounds())
				throw new Exception("Consolidating Account not in file!");

			jL_txMerge.setText(MergeAcct.getString("AC_NAME"));
			MergeAcct.close();
		}
		else
			jL_txMerge.setText(null);
	}
}
