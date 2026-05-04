//-- Ok --//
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
import java.awt.Dimension;

public class PriceList extends TaskInFrame
{
	static Font				Tahoma11			= new Font("Tahoma", 0, 11);

//Site Code
	private CodeFile		SiteCode			= new CodeFile();
	private ClientProvider	SiteCode_Provider;

//Owner Code
	private CodeFile		OwnerCode			= new CodeFile();
	private ClientProvider	OwnerCode_Provider;

//Lot Type
	private SelectFile		LotType				= new SelectFile();
	private ClientProvider	LotType_Provider;

//Status Type
	private SelectFile		StatusCode			= new SelectFile();
	private ClientProvider	StatusCode_Provider;

//PriceList
	private PriceFile		priceFile			= new PriceFile();
	private ClientProvider	priceFile_Provider;
	private ClientResolver	priceFile_Resolver;

	private MicsMenuBar		jMenuBar = new MicsMenuBar(TBProp.tc_CLOSE | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE);
	private MicsToolBar		jToolBar = new MicsToolBar(TBProp.tc_CLOSE | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE);

// Components
	private JPanel			jPanel_Main			= new JPanel();
	private BorderLayout	bdrL_Main			= new BorderLayout();

	private JPanel			jPanel_Head			= new JPanel();
	private XYLayout		xYL_Head			= new XYLayout();
	private JLabel			jL_Site				= new JLabel();
	private JdbNavComboBox	jcb_Site			= new JdbNavComboBox();
	private JLabel			jL_Phase			= new JLabel();
	private UCTextField		jtf_Phase			= new UCTextField();
	private TableScrollPane	tableScrollPane		= new TableScrollPane();
	private JdbTable		dbTable				= new JdbTable();
	private JMenuItem		jmTab_Refresh		= new JMenuItem();
	private TBLabel			jTab_Refresh		= new TBLabel();

	public PriceList()
	{
		try
		{
			jbInit();
			Refresh_Tables();
		}
		catch(Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void Refresh_Tables()
	{
		SiteCode.close();
		SiteCode_Provider = new ClientProvider("select P_CODE2, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbSiteCode") + " order by P_CODE2", null);
		SiteCode.setProvider(SiteCode_Provider);
		SiteCode.open();

		OwnerCode.close();
		OwnerCode_Provider = new ClientProvider("select P_CODE2, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbOwnerCode") + " order by P_CODE2", null);
		OwnerCode.setProvider(OwnerCode_Provider);
		OwnerCode.open();

		StatusCode.close();
		StatusCode_Provider = new ClientProvider("select P_SELE, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbLotStatusCode") + " order by P_SELE", null);
		StatusCode.setProvider(StatusCode_Provider);
		StatusCode.open();

		LotType.close();
		LotType_Provider = new ClientProvider("select P_SELE, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbLotTypeCode") + " order by P_SELE", null);
		LotType.setProvider(LotType_Provider);
		LotType.open();
	}

	private void jbInit() throws Exception
	{
		setTitle("Lots Inventory Master Maintenance");
		setBounds(0, 0, 595, 309);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
		setResizable(true);
		setJMenuBar(jMenuBar);
		addInternalFrameListener(new InternalFrameAdapter()
		{
			public void internalFrameClosing(InternalFrameEvent e)
			{
				this_internalFrameClosing(e);
			}
		});

// Site Code
		SiteCode.setColumns(new Column[] {SiteCode.P_CODE2, SiteCode.P_DESC});

// Owner Code
		OwnerCode.P_DESC.setWidth(10);
		OwnerCode.setColumns(new Column[] {OwnerCode.P_CODE2, OwnerCode.P_DESC});

// Lot Type
		LotType.P_DESC.setWidth(10);
		LotType.setColumns(new Column[] {LotType.P_SELE, LotType.P_DESC});

// Status Code
		StatusCode.P_DESC.setWidth(10);
		StatusCode.setColumns(new Column[] {StatusCode.P_SELE, StatusCode.P_DESC});

// PriceList
		priceFile.P_SITE.setVisible(TriStateProperty.FALSE);
		priceFile.P_PHASE.setVisible(TriStateProperty.FALSE);
		priceFile.P_BLOCK.setWidth(5);
		priceFile.P_LOT.setWidth(5);
		priceFile.P_SIZE.setWidth(12);
		priceFile.P_PRICE.setWidth(12);
		priceFile.P_DISC.setWidth(7);
		priceFile.P_OWNER.setPickList(new PickListDescriptor(OwnerCode, new String[] {"P_CODE2"}, new String[] {"P_DESC"}, new String[] {"P_OWNER"}, "P_DESC", false));
		priceFile.P_OWNER.setWidth(10);
		priceFile.P_TYPE.setPickList(new PickListDescriptor(LotType, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"P_TYPE"}, "P_DESC", false));
		priceFile.P_TYPE.setWidth(10);
		priceFile.P_STATUS.setPickList(new PickListDescriptor(StatusCode, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"P_STATUS"}, "P_DESC", false));
		priceFile.P_STATUS.setWidth(10);

		priceFile.setColumns(new Column[] {priceFile.P_SITE, priceFile.P_PHASE, priceFile.P_BLOCK, priceFile.P_LOT, priceFile.P_SIZE, priceFile.P_PRICE, priceFile.P_DISC, priceFile.P_OWNER, priceFile.P_TYPE, priceFile.P_STATUS});
		priceFile.setSort(new SortDescriptor("", new String[] {"P_BLOCK", "P_LOT"}, new boolean[] {false, false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED));
		priceFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				priceFile_dataChanged(e);
			}
		});
		priceFile.addEditListener(new EditAdapter()
		{
			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
			{
				priceFile_adding(dataSet, newRow);
			}

			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				priceFile_updateError(dataSet, row, ex, response);
			}
		});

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

// ToolBar
		jToolBar.tbSave.setEnabled(false);
		jToolBar.setAction(jToolBar.tbClose,		jMenuBar.jFile_Close);
		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save);
		jToolBar.setAction(jToolBar.tbReset,		jMenuBar.jEdit_Reset);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete);

//Refresh Component
		Functions.setToolBar(getClass(), jTab_Refresh, "Refresh Tables", jmTab_Refresh, "refresh.gif", true);
		jTab_Refresh.addMouseListener(new IconBox());
		jTab_Refresh.setPreferredSize(new Dimension(20, 20));
		jmTab_Refresh.setEnabled(true);
		jmTab_Refresh.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Refresh_Tables();
			}
		});

// Components
		xYL_Head.setHeight(55);
		jPanel_Head.setLayout(xYL_Head);
		jPanel_Head.setBorder(BorderFactory.createEtchedBorder());

		jL_Site.setText("Site :");
		jL_Site.setFont(Tahoma11);
		jcb_Site.setBackground(Color.white);
		jcb_Site.setBorder(null);
		jcb_Site.setMinimumSize(new Dimension(19, 25));
		jcb_Site.setAutoscrolls(true);
		jcb_Site.setColumnName("P_DESC");
		jcb_Site.setDataSet(SiteCode);
		jcb_Site.setFixedCellHeight(16);
		jcb_Site.setFont(Tahoma11);
		jcb_Site.setPreferredSize(new Dimension(350, 25));
		jcb_Site.addKeyListener(new KeyAdapter()
		{
			public void keyPressed(KeyEvent e)
			{
				jcb_Site_keyPressed(e);
			}
		});

		jL_Phase.setFont(Tahoma11);
		jL_Phase.setText("Phase :");
		jtf_Phase.setFont(Tahoma11);
		jtf_Phase.setBorder(BorderFactory.createLoweredBevelBorder());
		jtf_Phase.addActionListener(new java.awt.event.ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jtf_Phase_actionPerformed(e);
			}
		});
		jPanel_Main.setLayout(bdrL_Main);
		dbTable.setFont(Tahoma11);
		dbTable.setRowHeaderVisible(false);
		dbTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		dbTable.setDataSet(priceFile);
		dbTable.setEnabled(false);

		jPanel_Head.add(jL_Site,		new XYConstraints(21, 9, -1, -1));
		jPanel_Head.add(jcb_Site,		new XYConstraints(51, 5, 347, 20));
		jPanel_Head.add(jTab_Refresh,	new XYConstraints(402, 5, -1, -1));
		jPanel_Head.add(jL_Phase,		new XYConstraints(10, 31, -1, -1));

		tableScrollPane.setFont(Tahoma11);
		tableScrollPane.getViewport().add(dbTable);

		jPanel_Main.add(tableScrollPane, BorderLayout.CENTER);
		jPanel_Main.add(jPanel_Head, BorderLayout.NORTH);

		getContentPane().add(jToolBar,  BorderLayout.NORTH);
		getContentPane().add(jPanel_Main, BorderLayout.CENTER);
		jPanel_Head.add(jtf_Phase, new XYConstraints(51, 29, 77, -1));
	}

	void jtf_Phase_actionPerformed(ActionEvent e)
	{
		dbTable.setDataSet(null);
		priceFile.close();
		priceFile_Provider = new ClientProvider("select * from PriceList where P_SITE = '"
			+ SiteCode.getString("P_CODE2").trim()
			+ "' and P_PHASE = '" + jtf_Phase.getText().trim() + "'", null);
		priceFile.setProvider(priceFile_Provider);
		priceFile_Resolver = new ClientResolver(priceFile_Provider.getSQLQuery(), null, new String[] {"P_SITE", "P_PHASE", "P_BLOCK", "P_LOT"});
		priceFile.setResolver(priceFile_Resolver);
		priceFile.open();
		if (priceFile.getRowCount() == 0)
			priceFile.insertRow(false);

		dbTable.setDataSet(priceFile);
		jToolBar.tbReset.setEnabled(true);
		jToolBar.tbAdd.setEnabled(true);
		jToolBar.tbInsert.setEnabled(true);
		jToolBar.tbDelete.setEnabled(true);

		jMenuBar.jEditMenu.setEnabled(true);
		dbTable.setEnabled(true);
		jcb_Site.setEnabled(false);
		jtf_Phase.setEnabled(false);
		jmTab_Refresh.setEnabled(false);
		dbTable.requestFocus();
		setSave(false);
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		saveFile();
		jEdit_Reset_actionPerformed(e);
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repPriceList");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		doDefaultCloseAction();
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

		jToolBar.tbReset.setEnabled(false);
		jToolBar.tbAdd.setEnabled(false);
		jToolBar.tbInsert.setEnabled(false);
		jToolBar.tbDelete.setEnabled(false);

		jMenuBar.jEditMenu.setEnabled(false);
		dbTable.setEnabled(false);

		priceFile.resetPendingStatus(true);
		priceFile.empty();
		priceFile.close();
		setSave(false);

		jcb_Site.setEnabled(true);
		jtf_Phase.setEnabled(true);
		jmTab_Refresh.setEnabled(true);
		jcb_Site.requestFocus();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		priceFile.last();
		priceFile.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		priceFile.insertRow(false);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		priceFile.deleteRow();
	}

	private void priceFile_adding(DataSet dataset, ReadWriteRow newRow) throws Exception
	{
		newRow.setString("P_SITE", SiteCode.getString("P_CODE2").trim());
		newRow.setString("P_PHASE", jtf_Phase.getText().trim());
	}

	private void priceFile_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void priceFile_updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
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

	private void setSave(boolean sw)
	{
		jMenuBar.jFile_Save.setEnabled(sw);
		jToolBar.tbSave.setEnabled(sw);
	}

	private void saveFile()
	{
		if (priceFile.isOpen())
		{
			priceFile.post();
			priceFile.saveChanges();
			priceFile.resetPendingStatus(true);
		}
		setSave(false);
	}

	void jcb_Site_keyPressed(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_F5)
			Refresh_Tables();
	}
}
