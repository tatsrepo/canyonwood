package mics.AP;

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
import datafiles.*;
import micsClient.*;
import tools.*;
import mics.*;

public class APEntry extends TaskInFrame
{
	static Font				Tahoma11		= new Font("Tahoma", Font.PLAIN, 11);
	static Font				Tahoma11Bold	= new Font("Tahoma", Font.BOLD, 11);

	private boolean			newRecord		= false;
	private float			tAMT			= 0;
	private float			oAMT			= 0;
	DecimalFormat			decFormatter	= new DecimalFormat("###,###,###,###.00");

// Open Period Table
	private PeriodsFile		PeriodsTable	= new PeriodsFile();
	private ClientProvider	PeriodsTable_Provider;

//Last Numbers
	private LastNumbersFile	LastNumbers		= new LastNumbersFile();
	private ClientProvider	LastNumbers_Provider;
	private ClientResolver	LastNumbers_Resolver;

//Query OR Header
	private CRHeader		QCRHeader		= new CRHeader();
	private ClientProvider	QCRHeader_Provider;

//OR Header
	private CRHeader		crHeader		= new CRHeader();
	private ClientProvider	crHeader_Provider;
	private ClientResolver	crHeader_Resolver;

//OR Detail
	private CRDetail		crDetail		= new CRDetail();
	private ClientProvider	crDetail_Provider;
	private ClientResolver	crDetail_Resolver;

//Customer Master
	private CustomerFile	customerFile	= new CustomerFile();
	private ClientProvider	customerFile_Provider;

//Payment Types
	private CodeFile		PayForCode		= new CodeFile();
	private ClientProvider	PayForCode_Provider;

//Bank Code
	private CodeFile		BankCode		= new CodeFile();
	private ClientProvider	BankCode_Provider;

//Customer Reservation
	private ReserveFile		ReserveFile		= new ReserveFile();
	private ClientProvider	ReserveFile_Provider;

	private MicsMenuBar		jMenuBar = new MicsMenuBar(TBProp.tc_CLOSE | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_TABDELETE | TBProp.tc_CANCEL);
	private MicsToolBar		jToolBar = new MicsToolBar(TBProp.tc_CLOSE | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_TABDELETE | TBProp.tc_CANCEL);

//Inquire Items
	private JMenuItem		jmInq_Tran		= new JMenuItem();
	private JMenuItem		jmInq_Buyer		= new JMenuItem();

//Components
	private BorderLayout	bdrL_Body		= new BorderLayout();
	private XYLayout		xYL_Foot		= new XYLayout();
	private XYLayout		xYL_Head		= new XYLayout();

	private JPanel			jPanel_Body		= new JPanel();
	private JPanel			jPanel_Head		= new JPanel();
	private JPanel			jPanel_Detail	= new JPanel();
	private JPanel			jPanel_Foot		= new JPanel();

	private TableScrollPane tSP_crDetail	= new TableScrollPane();
	private BorderLayout	bdrL_Detail		= new BorderLayout();
	private JdbTable		jdb_crDetail	= new JdbTable();

	private JLabel			jL_Tran			= new JLabel();
	private NumberField		jTF_Tran		= new NumberField();
	private TBLabel			jInq_Tran		= new TBLabel();
	private TBLabel			jNewRecord		= new TBLabel();
	private JLabel			jL_Date			= new JLabel();
	private JdbTextField	jdb_Date		= new JdbTextField();
	private JLabel			jL_PayFor		= new JLabel();
	private JdbComboBox		jcb_PayFor		= new JdbComboBox();
	private JLabel			jL_Total		= new JLabel();
	private JTextField		jTF_Amount		= new JTextField();
	private JLabel			jL_Buyer		= new JLabel();
	private JdbTextField	jdb_Buyer		= new JdbTextField();
	private TBLabel			jInq_Buyer		= new TBLabel();
	private JLabel			jL_Name			= new JLabel();
	private JLabel			jL_Nametag		= new JLabel();
	private JLabel			jL_Property		= new JLabel();
	private JComboBox		jcb_Property	= new JComboBox();
	private JLabel			jL_PayType		= new JLabel();
	private ButtonGroup		bGrp_PayType	= new ButtonGroup();
	private JdbRadioButton	jrb_CA			= new JdbRadioButton();
	private JdbRadioButton	jrb_CK			= new JdbRadioButton();
	private JLabel			jL_Amount		= new JLabel();
	private JdbTextField	jdb_Amount		= new JdbTextField();

	private JLabel			jL_Status		= new JLabel();
	private JLabel			jL_AmtDue		= new JLabel();
	private JLabel			jtf_AmtDue		= new JLabel();

	private boolean			In_Remove		= false;

	public APEntry()
	{
		try
		{
			jbInit();
			PayForCode_Provider = new ClientProvider("select P_SELE, rTrim(P_DESC) as P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbPayFor"), null);
			PayForCode.setProvider(PayForCode_Provider);
			PayForCode.open();

			BankCode_Provider = new ClientProvider("select P_CODE2, rTrim(P_DESC) as P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbBank"), null);
			BankCode.setProvider(BankCode_Provider);
			BankCode.open();

		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void jbInit() throws Exception
	{
		setTitle("Cash Receipts Entry");
		setBounds(0, 0, 567, 350);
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
			}
		});

// Customer Master (CustomerMaster)
		customerFile.setColumns(new Column[] {customerFile.CS_CODE, customerFile.CS_NAME});

// Payment Type Codes(CodeFile)
		PayForCode.P_DESC.setWidth(12);
		PayForCode.setColumns(new Column[] {PayForCode.P_SELE, PayForCode.P_DESC});

// Bank Code(CodeFile)
		BankCode.P_DESC.setWidth(35);
		BankCode.setColumns(new Column[] {BankCode.P_CODE2, BankCode.P_DESC});

// OR Header
		crHeader.CR_PAYFOR.setPickList(new com.borland.dx.dataset.PickListDescriptor(PayForCode, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"CR_PAYFOR"}, "P_DESC", false));
		crHeader.setColumns(new Column[]
		{
			crHeader.CR_TRNO,
			crHeader.CR_DATE,
			crHeader.CR_PAYFOR,
			crHeader.CR_BUYER,
			crHeader.CR_SITE,
			crHeader.CR_PHASE,
			crHeader.CR_BLOCK,
			crHeader.CR_LOT,
			crHeader.CR_DUE,
			crHeader.CR_PAYTYPE,
			crHeader.CR_AMT,
			crHeader.CR_POST,
			crHeader.CR_CANCEL,
			crHeader.CR_REMARKS
		});
		crHeader.CR_DATE.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void validate(DataSet dataSet, Column column, Variant variant) throws Exception, DataSetException
			{
				CR_DATE_validate(dataSet, column, variant);
			}
		});

		crHeader.CR_BUYER.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void changed(DataSet dataSet, Column column, Variant variant)
			{
				CR_BUYER_changed(dataSet, column, variant);
			}
		});
		crHeader.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent de)
			{
				CRHeader_dataChanged(de);
			}
		});

// OR Detail
		crDetail.CR_TRNO.setVisible(TriStateProperty.FALSE);
		crDetail.CR_SEQ.setVisible(TriStateProperty.FALSE);
		crDetail.CR_BANK.setPickList(new PickListDescriptor(BankCode, new String[] {"P_CODE2"}, new String[] {"P_DESC"}, new String[] {"CR_BANK"}, "P_DESC", false));
		crDetail.CR_BANK.setWidth(35);
		crDetail.CR_CKNO.setWidth(10);
		crDetail.CR_CKAMT.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void changed(DataSet dataSet, Column column, Variant variant)
			{
				CR_CKAMT_changed(dataSet, column, variant);
			}
		});
		crDetail.CR_POST.setVisible(TriStateProperty.FALSE);
		crDetail.setColumns(new Column[]
		{
			crDetail.CR_TRNO,
			crDetail.CR_SEQ,
			crDetail.CR_BANK,
			crDetail.CR_CKNO,
			crDetail.CR_CKDATE,
			crDetail.CR_CKAMT,
			crDetail.CR_POST
		});
		crDetail.addNavigationListener(new NavigationListener()
		{
			public void navigated(NavigationEvent e)
			{
				crDetail_navigated(e);
			}
		});
		crDetail.addEditListener(new EditAdapter()
		{
			public void deleting(DataSet dataSet) throws Exception
			{
				CRDetail_deleting(dataSet);
			}
		});
		crDetail.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent de)
			{
				CRDetail_dataChanged(de);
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

//======ToolBar Components
		jToolBar.setAction(jToolBar.tbClose,		jMenuBar.jFile_Close,		true);
		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print,		true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save,		false);
		jToolBar.setAction(jToolBar.tbReset,		jMenuBar.jEdit_Reset,		false);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete,	false);
		jToolBar.setAction(jToolBar.tbCancel,		jMenuBar.jEdit_Cancel,		false);

//Inquire Components
		Functions.setToolBar(this.getClass(), jInq_Tran, "Search Cash Receipts", jmInq_Tran, "inquire.gif", true );
		jInq_Tran.addMouseListener(new IconBox());
		jInq_Tran.setPreferredSize(new Dimension(20, 20));

		jmInq_Tran.setEnabled(true);
		jmInq_Tran.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Inq_Tran();
			}
		});

		Functions.setToolBar(this.getClass(), jInq_Buyer, "Search Buyer Master", jmInq_Buyer, "inquire.gif", true );
		jInq_Buyer.setPreferredSize(new Dimension(20, 20));
		jInq_Buyer.addMouseListener(new IconBox());

		jmInq_Buyer.setEnabled(false);
		jmInq_Buyer.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Inq_Buyer();
			}
		});

		jNewRecord.setIcon(new ImageIcon(getClass().getResource("/mics/resources/toolbars/new.gif")));
		jNewRecord.setVisible(false);

//Components
		xYL_Head.setHeight(160);
		jPanel_Head.setLayout(xYL_Head);
		jPanel_Head.setBorder(BorderFactory.createEtchedBorder());

		jL_Tran.setFont(Tahoma11);
		jL_Tran.setText("OR Number :");
		jTF_Tran.setFont(Tahoma11Bold);
		jTF_Tran.setHorizontalAlignment(SwingConstants.RIGHT);
		jTF_Tran.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_Tran.setPreferredSize(new Dimension(64, 20));
		jTF_Tran.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				get_Tran();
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
		jdb_Date.setFont(Tahoma11);
		jdb_Date.setEnabled(false);
		jdb_Date.setPreferredSize(new Dimension(64, 20));
		jdb_Date.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_Date.setColumnName("CR_DATE");
		jdb_Date.setDataSet(crHeader);
		jdb_Date.setEnabled(false);

		jL_PayFor.setFont(Tahoma11);
		jL_PayFor.setText("Payment For :");
		jcb_PayFor.setFont(Tahoma11);
		jcb_PayFor.setColumnName("CR_PAYFOR");
		jcb_PayFor.setDataSet(crHeader);
		jcb_PayFor.setEnabled(false);

		jL_Buyer.setFont(Tahoma11);
		jL_Buyer.setText("Buyer Code :");
		jdb_Buyer.setFont(Tahoma11);
		jdb_Buyer.setEnabled(false);
		jdb_Buyer.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_Buyer.setColumnName("CR_BUYER");
		jdb_Buyer.setDataSet(crHeader);
		jdb_Buyer.setEnabled(false);
		jdb_Buyer.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				get_Buyer();
			}
		});
		jdb_Buyer.addKeyListener(new KeyAdapter()
		{
			public void keyPressed(KeyEvent e)
			{
				jdb_Buyer_keyPressed(e);
			}
		});

		jL_Name.setFont(Tahoma11);
		jL_Name.setText("N a m e :");
		jL_Nametag.setFont(Tahoma11);
		jL_Nametag.setBackground(Color.white);
		jL_Nametag.setBorder(BorderFactory.createLoweredBevelBorder());

		jL_Property.setFont(Tahoma11);
		jL_Property.setText("Property to Pay :");
		jcb_Property.setFont(Tahoma11);
		jcb_Property.setEnabled(false);
		jcb_Property.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jcb_Property_actionPerformed(e);
			}
		});

		jL_PayType.setFont(Tahoma11);
		jL_PayType.setText("Payment Type :");
		jrb_CA.setFont(Tahoma11);
		jrb_CA.setBorder(null);
		jrb_CA.setText("CA");
		jrb_CA.setColumnName("CR_PAYTYPE");
		jrb_CA.setDataSet(crHeader);
		jrb_CA.setSelectedDataValue("1");
		jrb_CK.setFont(Tahoma11);
		jrb_CK.setBorder(null);
		jrb_CK.setText("CK");
		jrb_CK.setColumnName("CR_PAYTYPE");
		jrb_CK.setDataSet(crHeader);
		jrb_CK.setSelectedDataValue("2");
		jdb_crDetail.addFocusListener(new FocusAdapter()
		{
			public void focusGained(FocusEvent focusEvent)
			{
				jdb_crDetail_focusGained(focusEvent);
			}
		});
		bGrp_PayType.add(jrb_CA);
		bGrp_PayType.add(jrb_CK);

		jL_Amount.setFont(Tahoma11);
		jL_Amount.setText("Amount Paid :");
		jdb_Amount.setFont(Tahoma11);
		jdb_Amount.setEnabled(false);
		jdb_Amount.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_Amount.setColumnName("CR_AMT");
		jdb_Amount.setDataSet(crHeader);

		jL_AmtDue.setFont(Tahoma11);
		jL_AmtDue.setText("Amount Due :");
		jtf_AmtDue.setFont(Tahoma11);
		jtf_AmtDue.setBorder(BorderFactory.createLoweredBevelBorder());
		jtf_AmtDue.setHorizontalAlignment(SwingConstants.RIGHT);

		jL_Status.setFont(new java.awt.Font("Tahoma", 1, 11));
		jL_Status.setForeground(Color.red);
		jL_Status.setHorizontalAlignment(SwingConstants.RIGHT);

		jdb_crDetail.setFont(Tahoma11);
		jdb_crDetail.setEnabled(false);
		jdb_crDetail.setDataSet(crDetail);
		tSP_crDetail.getViewport().add(jdb_crDetail);

		jL_Total.setFont(Tahoma11);
		jL_Total.setText("Total :");
		jTF_Amount.setFont(Tahoma11);
		jTF_Amount.setBackground(Color.white);
		jTF_Amount.setHorizontalAlignment(SwingConstants.RIGHT);
		jTF_Amount.setEditable(false);

		jPanel_Detail.setBorder(BorderFactory.createEtchedBorder());
		jPanel_Detail.setLayout(bdrL_Detail);
		jPanel_Detail.add(tSP_crDetail, BorderLayout.CENTER);

		jPanel_Head.add(jL_Tran,		new XYConstraints(21, 8, -1, -1));
		jPanel_Head.add(jTF_Tran,		new XYConstraints(87, 5, 73, 20));
		jPanel_Head.add(jInq_Tran,  	new XYConstraints(162, 5, -1, -1));
		jPanel_Head.add(jNewRecord,		new XYConstraints(187, 5, 34, -1));
		jPanel_Head.add(jL_Date,		new XYConstraints(240, 9, -1, -1));
		jPanel_Head.add(jdb_Date,		new XYConstraints(274, 6, 62, 20));
		jPanel_Head.add(jL_Status,		new XYConstraints(416, 6, 135, 20));
		jPanel_Head.add(jInq_Buyer,		new XYConstraints(162, 56, -1, -1));
		jPanel_Head.add(jL_Name,		new XYConstraints(227, 59, -1, -1));
		jPanel_Head.add(jL_Nametag,		new XYConstraints(274, 56, 227, 20));
		jPanel_Head.add(jL_PayFor,		new XYConstraints(15, 33, -1, -1));
		jPanel_Head.add(jcb_PayFor,		new XYConstraints(87, 30, 187, 20));
		jPanel_Head.add(jL_Buyer,		new XYConstraints(20, 57, -1, -1));
		jPanel_Head.add(jdb_Buyer,		new XYConstraints(87, 54, 73, 20));
		jPanel_Head.add(jL_Property,	new XYConstraints(0, 82, -1, -1));
		jPanel_Head.add(jcb_Property,	new XYConstraints(87, 79, 414, 20));
		jPanel_Head.add(jL_PayType,		new XYConstraints(7, 133, -1, -1));
		jPanel_Head.add(jrb_CK,			new XYConstraints(87, 130, -1, 20));
		jPanel_Head.add(jrb_CA,			new XYConstraints(128, 130, -1, 20));
		jPanel_Head.add(jL_Amount,		new XYConstraints(203, 133, -1, -1));
		jPanel_Head.add(jdb_Amount,		new XYConstraints(274, 130, 73, 20));
		jPanel_Head.add(jL_AmtDue,		new XYConstraints(17, 106, -1, -1));
		jPanel_Head.add(jtf_AmtDue,		new XYConstraints(87, 103, 73, 20));

		jPanel_Foot.setBackground(Color.white);
		jPanel_Foot.setBorder(BorderFactory.createEtchedBorder());
		jPanel_Foot.setLayout(xYL_Foot);
		jPanel_Foot.add(jL_Total,	new XYConstraints(415, 3, -1, -1));
		jPanel_Foot.add(jTF_Amount,	new XYConstraints(454, 0, 80, 20));

		jPanel_Body.setLayout(bdrL_Body);
		jPanel_Body.add(jPanel_Head, BorderLayout.NORTH);
		jPanel_Body.add(jPanel_Detail, BorderLayout.CENTER);
		jPanel_Body.add(jPanel_Foot, BorderLayout.SOUTH);

		getContentPane().add(jToolBar, BorderLayout.NORTH);
		getContentPane().add(jPanel_Body, BorderLayout.CENTER);
	}

	private void get_Tran()
	{
		newRecord = false;
		if (jTF_Tran.getText().trim().length() == 0)
		{
			if (!Check_LastNumber())
			{
				jTF_Tran.requestFocus();
				return;
			}
			newRecord = true;
			jNewRecord.setVisible(true);
		}

		if (crHeader.isOpen() || crDetail.isOpen())
		{
			crHeader.cancel();
			crDetail.cancel();
		}

		crHeader.close();
		crHeader_Provider = new ClientProvider
		(
			"select CR_TRNO, CR_DATE, CR_PAYFOR, CR_BUYER, CR_SITE, CR_PHASE, CR_BLOCK, CR_LOT, CR_PAYTYPE, CR_AMT, CR_POST, CR_CANCEL, CR_REMARKS from CRHeader"
			+ " where CR_TRNO = " + (newRecord ? "0" : jTF_Tran.getText()), null
		);
		crHeader.setProvider(crHeader_Provider);
		crHeader_Resolver = new ClientResolver(crHeader_Provider.getSQLQuery(), null, new String[] {"CR_TRNO"});
		crHeader.setResolver(crHeader_Resolver);
		crHeader.open();

		crDetail.close();
		crDetail_Provider = new ClientProvider
		(
			"select CR_TRNO, CR_SEQ, CR_BANK, CR_CKNO, CR_CKDATE, CR_CKAMT, CR_POST from CRDetail"
			+ " where CR_TRNO = " + (newRecord ? "0" : jTF_Tran.getText())
			+ " order by CR_SEQ", null
		);
		crDetail_Resolver = new ClientResolver(crDetail_Provider.getSQLQuery(), null, new String[] {"CR_TRNO", "CR_SEQ"});
		crDetail.setProvider(crDetail_Provider);
		crDetail.setResolver(crDetail_Resolver);
		crDetail.open();

		if (!crHeader.inBounds())
		{
			crHeader.insertRow(false);
			crHeader.setTimestamp("CR_DATE", System.currentTimeMillis());

			jTF_Tran.setEnabled(false);
			jTF_Tran.setDisabledTextColor(Color.green);
			jInq_Tran.setEnabled(false);
		}

		if (!crDetail.inBounds())
			crDetail.insertRow(false);

		if (crHeader.getShort("CR_CANCEL") == (short) 1)
			jL_Status.setText("Cancelled");
		else if (crHeader.getShort("CR_POST") == (short) 1)
			jL_Status.setText("Posted");
		else
		{
			jL_Status.setText(null);
			if (!newRecord)
			{
				jMenuBar.jEdit_Cancel.setEnabled(true);
				jToolBar.tbCancel.setEnabled(true);
			}
			setTB(true);
			jmInq_Buyer.setEnabled(true);
			jdb_Date.setEnabled(true);
			jcb_PayFor.setEnabled(true);
			jdb_Buyer.setEnabled(true);
			jcb_Property.setEnabled(true);
			jdb_Amount.setEnabled(true);
			jdb_crDetail.setEnabled(true);
			jdb_Date.requestFocus();
		}

		if (!newRecord)
		{
			get_Buyer();

			crDetail.first();
			while (crDetail.inBounds())
			{
				tAMT += crDetail.getBigDecimal("CR_CKAMT").floatValue();
				crDetail.next();
			}
			crDetail.first();
		}
		showTotals();
		setSave(false);

		jMenuBar.jEdit_Reset.setEnabled(true);
		jToolBar.tbReset.setEnabled(true);
	}

	private void get_Buyer()
	{
		customerFile.close();
		customerFile_Provider = new ClientProvider
		(
			"select	CS_CODE, CS_BLNAME + ',  ' + CS_BFNAME + '  ' + CS_BMNAME as CS_NAME from CustomerMaster where CS_CODE = "
			+ crHeader.getBigDecimal("CR_BUYER").toString(), null
		);
		customerFile.setProvider(customerFile_Provider);
		customerFile.open();
		jL_Nametag.setText(customerFile.getString("CS_NAME"));

		ReserveFile.close();
		ReserveFile_Provider = new ClientProvider("select * from CustomerReservations where CR_CODE = " + crHeader.getBigDecimal("CR_BUYER").toString(), null);
		ReserveFile.setProvider(ReserveFile_Provider);
		ReserveFile.open();

		jcb_Property.removeAllItems();
		if (ReserveFile.inBounds())
		{
			int selItem = 0;

			while (ReserveFile.inBounds())
			{
				String  item = "Site:"	+ ReserveFile.getString("CR_SITE").trim() +
							   "  Ph:"	+ ReserveFile.getString("CR_PHASE").trim() +
							   "  Blk:"	+ ReserveFile.getString("CR_BLOCK").trim() +
							   "  L:"	+ ReserveFile.getString("CR_LOT").trim() ;
				jcb_Property.addItem(item);

				if (crHeader.getString("CR_SITE").equals( ReserveFile.getString("CR_SITE"))
					&& crHeader.getString("CR_PHASE").equals(ReserveFile.getString("CR_PHASE"))
					&& crHeader.getString("CR_BLOCK") == ReserveFile.getString("CR_BLOCK")
					&& crHeader.getString("CR_LOT") == ReserveFile.getString("CR_LOT"))
				{
					selItem = ReserveFile.row();
					crHeader.setBigDecimal("CR_DUE", ReserveFile.getBigDecimal("CR_AMORT"));
					jtf_AmtDue.setText(decFormatter.format(ReserveFile.getBigDecimal("CR_AMORT").floatValue()));
				}

				ReserveFile.next();
			}
			if (jcb_Property.getItemCount() > 0 && selItem >= 0)
				jcb_Property.setSelectedIndex(selItem);
		}
	}

	private boolean Check_LastNumber()
	{
		boolean err = true;

		get_LastNumber();
		if (!LastNumbers.inBounds())
			err = Functions.LastNoErrMessage("LT_ORNUM data row not in file!!!");
		else if (LastNumbers.getBigDecimal("LT_LASTTO").intValue() != 0)
		{
			if (LastNumbers.getBigDecimal("LT_LASTNO").intValue() + 1 > LastNumbers.getBigDecimal("LT_LASTTO").intValue())
				err = Functions.LastNoErrMessage("Last Number has reached maximum alloted!!!");
		}
		else
		{
			jTF_Tran.setText(new Integer((LastNumbers.getBigDecimal("LT_LASTNO").intValue() + 1)).toString());
			err = Check_Dups();
		}

		return err;
	}

	private boolean Check_Dups()
	{
		boolean err = true;

		QCRHeader.close();
		QCRHeader.setProvider(null);
		QCRHeader_Provider = new ClientProvider("select CR_TRNO from CRHeader" + " where CR_TRNO = " + jTF_Tran.getText(), null);
		QCRHeader.setProvider(QCRHeader_Provider);
		QCRHeader.open();
		if (QCRHeader.inBounds())
			err = Functions.LastNoErrMessage("Last OR Number already in file!!!");

		QCRHeader.close();

		return err;
	}

	private void get_LastNumber()
	{
		LastNumbers.close();
		LastNumbers_Provider = new ClientProvider
		(
			"select LT_LOC, LT_CODE, LT_LASTNO, LT_LASTTO from LastNumbers" +
			" where LT_LOC = '" + Functions.getUSER_COMP() + "' and LT_CODE = 'LT_ORNUM'", null
		);
		LastNumbers.setProvider(LastNumbers_Provider);
		LastNumbers.open();
	}

	private boolean set_LastNumber()
	{
		boolean err = true;

		get_LastNumber();
		err = Check_Dups();
		if (err)
		{
			LastNumbers_Resolver = new ClientResolver(LastNumbers_Provider.getSQLQuery(), null, new String[] {"LT_LOC", "LT_CODE"});
			LastNumbers.setResolver(LastNumbers_Resolver);
			LastNumbers.setBigDecimal("LT_LASTNO", new BigDecimal(LastNumbers.getBigDecimal("LT_LASTNO").intValue() + 1));
			LastNumbers.post();
			LastNumbers.saveChanges();
			jTF_Tran.setText(LastNumbers.getBigDecimal("LT_LASTNO").toString());
		}
		return err;
	}

	private void Inq_Tran()
	{
		QueryDialog QFrame = new QueryDialog();
		QFrame.setCaption("Search Cash Receipts");
		QFrame.setQueryFile("CashReceipts");
		QFrame.setReturnField("CR_TRNO");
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

	private void Inq_Buyer()
	{
		QueryDialog QFrame = new QueryDialog();
		QFrame.setCaption("Search Buyer Master");
		QFrame.setQueryFile("CustomerMaster");
		QFrame.setReturnField("CS_CODE");
		if (QFrame.ExecuteQuery())
		{
			QFrame.show();
			if(QFrame.modalResult)
			{
				jdb_Buyer.requestFocus();
				jdb_Buyer.setText(QFrame.getReturnValue());
			}
		}
		QFrame.dispose();
	}

	private boolean CheckandSave()
	{
		if (newRecord)
		{
			if (!set_LastNumber())
				return false;
		}

		if (jcb_Property.getSelectedIndex() < 0)
		{
			Functions.ErrorMessage("Must select a Property to Pay");
			return false;
		}

		try
		{
			if (newRecord)
				crHeader.setBigDecimal("CR_TRNO", new BigDecimal(jTF_Tran.getText()));

			ReserveFile.goToRow(jcb_Property.getSelectedIndex());
			crHeader.setString("CR_SITE", ReserveFile.getString("CR_SITE"));
			crHeader.setString("CR_PHASE", ReserveFile.getString("CR_PHASE"));
			crHeader.setString("CR_BLOCK", ReserveFile.getString("CR_BLOCK"));
			crHeader.setString("CR_LOT", ReserveFile.getString("CR_LOT"));
			crHeader.setBigDecimal("CR_DUE", ReserveFile.getBigDecimal("CR_AMORT"));

			crHeader.post();
			crDetail.post();
			crHeader.validate();
			crHeader.saveChanges();

			crDetail.first();
			int recCnt = 0;
			while (crDetail.inBounds())
			{
				crDetail.setBigDecimal("CR_TRNO", crHeader.getBigDecimal("CR_TRNO"));
				crDetail.setInt("CR_SEQ", ++recCnt);
				crDetail.next();
			}
			crDetail.saveChanges();
			setSave(false);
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

	private void jdb_Buyer_keyPressed(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_F2)
			Inq_Buyer();
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		if (CheckandSave())
			jEdit_Reset_actionPerformed(e);
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repCashReceipts");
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
				CheckandSave();
		}

		PayForCode.refresh();
		BankCode.refresh();

		crHeader.empty();
		crHeader.close();

		crDetail.empty();
		crDetail.close();

		In_Remove = true;
		jcb_Property.removeAllItems();
		In_Remove = false;

		jTF_Tran.setEnabled(true);
		jTF_Tran.setDisabledTextColor(Color.gray);
		jInq_Tran.setEnabled(true);

		jMenuBar.jEdit_Cancel.setEnabled(false);
		jToolBar.tbCancel.setEnabled(false);

		jMenuBar.jEdit_Reset.setEnabled(false);
		jToolBar.tbReset.setEnabled(false);

		setTB(false);

		newRecord = false;
		jNewRecord.setVisible(false);
		jmInq_Buyer.setEnabled(false);
		jdb_Date.setEnabled(false);
		jcb_PayFor.setEnabled(false);
		jdb_Buyer.setEnabled(false);
		jcb_Property.setEnabled(false);
		jdb_Amount.setEnabled(false);
		jdb_crDetail.setEnabled(false);

		setSave(false);
		tAMT = 0;
		oAMT = 0;

		jL_Nametag.setText(null);
		jTF_Amount.setText(null);
		jL_Status.setText(null);
		jtf_AmtDue.setText(null);
		jTF_Tran.setText(null);
		jTF_Tran.requestFocus();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		crDetail.last();
		crDetail.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		crDetail.insertRow(false);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		crDetail.deleteRow();
	}

	private void jEdit_Cancel_actionPerformed(ActionEvent e)
	{
		if (Functions.ConfirmMessage(getTitle(), "Do you really want to cancel this Transaction?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
		{
			crHeader.setShort("CR_CANCEL", (short) 1);
			crHeader.saveChanges();
			jEdit_Reset_actionPerformed(e);
		}
	}

	private void this_internalFrameClosing(InternalFrameEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			if (Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
				CheckandSave();
		}
		jMenuBar.jFile_Save.setEnabled(false);
	}

	private void setTB(boolean sw)
	{
		jMenuBar.jEdit_Add.setEnabled(sw);
		jToolBar.tbAdd.setEnabled(sw);

		jMenuBar.jEdit_TabDelete.setEnabled(sw);
		jToolBar.tbDelete.setEnabled(sw);

		jMenuBar.jEdit_Insert.setEnabled(sw);
		jToolBar.tbInsert.setEnabled(sw);

		if (crHeader.isOpen())
		{
			if (!(crHeader.getShort("CR_CANCEL") == 0) || !(crHeader.getShort("CR_POST") == 0))
			{
				jMenuBar.jEdit_Cancel.setEnabled(sw);
				jToolBar.tbCancel.setEnabled(sw);
			}
		}
	}

	private void CR_DATE_validate(DataSet dataSet, Column column, Variant variant)
	{
		try
		{
			boolean err = false;

			if (variant.isNull())
				err = Functions.ErrorMessage("Must enter a Transaction Date!!!");
			else
			{
				BreakDate breakdate = new BreakDate(variant.getTimestamp().toString());
				PeriodsTable.close();
				PeriodsTable.setProvider(null);
				PeriodsTable_Provider = new ClientProvider
				(
					"select OP_MON, OP_STA from PeriodsTable"
					+ " where year(OP_MON) = " + breakdate.getStrYY()
					+ " and month(OP_MON) = " + breakdate.getStrMM(), null
					);
				PeriodsTable.setProvider(PeriodsTable_Provider);
				PeriodsTable.open();

				err = Functions.CheckPeriods(PeriodsTable);
			}
			if (err)
				jdb_Date.requestFocus();
		}
		catch (ValidationException  ex)
		{}
	}

	private void showTotals()
	{
		jTF_Amount.setText(decFormatter.format(tAMT));
	}

	private void CRHeader_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void CRDetail_deleting(DataSet dataSet) throws Exception
	{
		tAMT -= oAMT;
		showTotals();
		setSave(true);
	}

	private void CR_CKAMT_changed(DataSet dataSet, Column column, Variant variant)
	{
		showTotals();
	}

	private void CRDetail_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void crDetail_navigated(NavigationEvent e)
	{
		oAMT = crDetail.getBigDecimal("CR_CKAMT").floatValue();
	}

	private void setSave(boolean sw)
	{
		jMenuBar.jFile_Save.setEnabled(sw);
		jToolBar.tbSave.setEnabled(sw);
	}

	void CR_BUYER_changed(DataSet dataSet, Column column, Variant variant)
	{
		get_Buyer();
	}

	void jcb_Property_actionPerformed(ActionEvent e)
	{
		if (In_Remove)
		   return;

		ReserveFile.goToRow(jcb_Property.getSelectedIndex());
		crHeader.setBigDecimal("CR_DUE", ReserveFile.getBigDecimal("CR_AMORT"));
		jtf_AmtDue.setText(decFormatter.format(ReserveFile.getBigDecimal("CR_AMORT").floatValue()));
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	public void jdb_crDetail_focusGained(FocusEvent focusEvent)
	{
		jMenuBar.jEdit_TabDelete.setEnabled(true);
		jToolBar.tbTabDelete.setEnabled(true);
	}

	public void jdb_crDetail_focusLost(FocusEvent focusEvent)
	{
		jMenuBar.jEdit_TabDelete.setEnabled(false);
		jToolBar.tbTabDelete.setEnabled(false);
	}
}
