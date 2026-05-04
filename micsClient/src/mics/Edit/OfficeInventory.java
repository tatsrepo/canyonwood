package mics.Edit;

import java.awt.*;

import javax.swing.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jbcl.layout.*;
import datafiles.*;
import micsClient.*;
import tools.*;
import mics.*;

public class OfficeInventory extends TaskInFrame
{
//Office Inventory Master
	private OfcInvMaster	OfficeMaster	= new OfcInvMaster();
	private ClientProvider	OfficeMaster_Provider;
	private ClientResolver	OfficeMaster_Resolver;

//Components
	private JToolBar jToolBar = new JToolBar();
	private JPanel jPanel_Body = new JPanel();
	private JPanel jPanel_Head = new JPanel();
	private BorderLayout bdL_Body = new BorderLayout();
	private JTabbedPane jTabbedPane = new JTabbedPane();
	private JLabel jL_Item = new JLabel();
	private FlowLayout fL_Head = new FlowLayout();
	private UCTextField jTF_Item = new UCTextField();
	private TBLabel jInq_Item = new TBLabel();
	private JPanel jPanel_Item = new JPanel();
	private JPanel jPanel_Supplier = new JPanel();
	private JPanel jPanel_Issue = new JPanel();
	private JPanel jPanel_Image = new JPanel();
	private JLabel jL_Type = new JLabel();
	private XYLayout xYL_Item = new XYLayout();
	private JLabel jL_Acct = new JLabel();
	private JLabel jL_Class = new JLabel();
	private JLabel jL_Desc = new JLabel();
	private JLabel jL_Brand = new JLabel();
	private JLabel jL_Life = new JLabel();
	private JLabel jL_Min = new JLabel();
	private JLabel jL_Reord = new JLabel();
	private JLabel jL_Status = new JLabel();
	private JLabel jL_Mess = new JLabel();
	private JdbComboBox jdbSTK_TYPE = new JdbComboBox();
	private JdbComboBox jdbSTK_ASSET = new JdbComboBox();
	private JdbComboBox jdbSTK_CLASS = new JdbComboBox();
	private JdbTextField jdbSTK_DESC = new JdbTextField();
	private JdbTextField jdbSTK_BRAND = new JdbTextField();
	private JdbTextField jdbSTK_LIFE = new JdbTextField();
	private JdbComboBox jdbSTK_DMY = new JdbComboBox();
	private JdbTextField jdbSTK_ROLEV = new JdbTextField();
	private JdbTextField jdbSTK_REORD = new JdbTextField();
	private JdbTextField jdbSTK_MESS = new JdbTextField();
	private JdbComboBox jdbSTK_STATUS = new JdbComboBox();
	private JPanel jPanel1 = new JPanel();
	private BorderLayout bdrL_Supplier = new BorderLayout();
	private JLabel jL_Vend = new JLabel();
	private XYLayout xYLayout2 = new XYLayout();
	private JLabel jL_VItem = new JLabel();
	private JdbTextField jdbTextField7 = new JdbTextField();
	private JdbTextField jdbTextField8 = new JdbTextField();
	private TBLabel jInq_Vendor = new TBLabel();
	private JdbLabel jdbL_VendorName = new JdbLabel();
	private JPanel jPanel2 = new JPanel();
	private JLabel jLabel13 = new JLabel();
	private JdbTable jdbTable2 = new JdbTable();
	private JPanel jPanel_Supplier1 = new JPanel();
	private JLabel jLabel14 = new JLabel();
	private BorderLayout borderLayout3 = new BorderLayout();
	private JdbLabel jdbL_Vendor1 = new JdbLabel();
	private JdbTextField jdbTextField9 = new JdbTextField();
	private TBLabel jInq_Vendor1 = new TBLabel();
	private XYLayout xYLayout3 = new XYLayout();
	private JdbTextField jdbTextField10 = new JdbTextField();
	private TableScrollPane tableScrollPane2 = new TableScrollPane();
	private BorderLayout borderLayout4 = new BorderLayout();
	private JPanel jPanel3 = new JPanel();
	private JPanel jPanel4 = new JPanel();
	private JPanel jPanel5 = new JPanel();
	private BorderLayout borderLayout5 = new BorderLayout();
	private JLabel jLabel15 = new JLabel();
	private TableScrollPane tableScrollPane1 = new TableScrollPane();
	private JdbTable jdbTable1 = new JdbTable();
	private FlowLayout flowLayout2 = new FlowLayout();
	private JPanel jPanel6 = new JPanel();
	private BorderLayout borderLayout6 = new BorderLayout();
	private BorderLayout borderLayout7 = new BorderLayout();
	private JPanel jPanel7 = new JPanel();
	private JLabel jLabel16 = new JLabel();
	private FlowLayout flowLayout3 = new FlowLayout();
	private JPanel jPanel8 = new JPanel();
	private JLabel jL_UM = new JLabel();
	private TableScrollPane tableScrollPane3 = new TableScrollPane();
	private JdbTable jdbTable3 = new JdbTable();
	private JPanel jPanel9 = new JPanel();
	private FlowLayout flowLayout5 = new FlowLayout();
	private JLabel jLabel18 = new JLabel();
	private XYLayout xYLayout4 = new XYLayout();
	private JLabel jL_Price = new JLabel();
	private JLabel jL_Qty = new JLabel();
	private JLabel jL_Reserved = new JLabel();
	private JLabel jL_Available = new JLabel();
	private JdbTextField jdbTextField11 = new JdbTextField();
	private JdbTextField jdbTextField12 = new JdbTextField();
	private JdbTextField jdbTextField13 = new JdbTextField();
	private JdbTextField jdbTextField14 = new JdbTextField();
	private JdbTextField jdbTextField15 = new JdbTextField();
	private BorderLayout borderLayout8 = new BorderLayout();
	private JdbLabel jdbLabel1 = new JdbLabel();
	private JPanel jPanel10 = new JPanel();
	private JButton jBtn_Load = new JButton();
	private JButton jBtn_Clear = new JButton();
	private FlowLayout flowLayout4 = new FlowLayout();

	public OfficeInventory()
	{
		Functions.setCursorBusy();
		try
		{
			jbInit();
		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
		Functions.setCursorNormal();
	}

	private void jbInit() throws Exception
	{
		setTitle("Office Inventory Master");
		setBounds(0, 0, 347, 400);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
		setResizable(true);

//Office Inventory Master
		OfficeMaster.setColumns(new Column[]
		{
			OfficeMaster.STK_CODE,
			OfficeMaster.STK_TYPE,
			OfficeMaster.STK_ACCT,
			OfficeMaster.STK_CLASS,
			OfficeMaster.STK_DESC,
			OfficeMaster.STK_BRAND,
			OfficeMaster.STL_ROLEV,
			OfficeMaster.STK_REORD,
			OfficeMaster.STK_MESS,
			OfficeMaster.STK_UM,
			OfficeMaster.STK_PRICE,
			OfficeMaster.STK_VEND,
			OfficeMaster.STK_VITEM,
			OfficeMaster.STK_LIFE,
			OfficeMaster.STK_QTY,
			OfficeMaster.STK_RESERVE,
			OfficeMaster.STK_EDIT,
			OfficeMaster.STK_USER,
			OfficeMaster.STK_IMAGE,
			OfficeMaster.STK_STATUS,
			OfficeMaster.STK_DMY
		});

		jPanel_Body.setLayout(bdL_Body);
		jL_Item.setText("Item Code : ");
		jPanel_Head.setLayout(fL_Head);
		fL_Head.setAlignment(FlowLayout.LEFT);
		jTF_Item.setPreferredSize(new Dimension(100, 20));
		jTF_Item.setFont(new Font("Tahoma", 1, 11));
		jTF_Item.setBorder(BorderFactory.createLoweredBevelBorder());
		jInq_Item.setPreferredSize(new Dimension(20, 20));
		jL_Type.setText("Inventory Type :");
		jPanel_Item.setLayout(xYL_Item);
		jL_Acct.setText("Asset Type :");
		jL_Class.setText("Classification :");
		jL_Desc.setText("Description :");
		jL_Brand.setText("Brand :");
		jL_Life.setText("Consumption Period :");
		jL_Min.setText("Mininum Level :");
		jL_Reord.setText("Reorder Quantity :");
		jL_Status.setText("Status :");
		jL_Mess.setText("Message :");
		jdbSTK_TYPE.setColumnName("STK_TYPE");
		jdbSTK_TYPE.setDataSet(OfficeMaster);
		jdbSTK_ASSET.setColumnName("STK_ACCT");
		jdbSTK_ASSET.setDataSet(OfficeMaster);
		jdbSTK_CLASS.setColumnName("STK_CLASS");
		jdbSTK_CLASS.setDataSet(OfficeMaster);
		jdbSTK_DESC.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbSTK_DESC.setText("jdbTextField1");
		jdbSTK_DESC.setColumnName("STK_DESC");
		jdbSTK_DESC.setDataSet(OfficeMaster);
		jdbSTK_BRAND.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbSTK_BRAND.setText("jdbTextField2");
		jdbSTK_BRAND.setColumnName("STK_BRAND");
		jdbSTK_BRAND.setDataSet(OfficeMaster);
		jdbSTK_LIFE.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbSTK_LIFE.setText("jdbTextField3");
		jdbSTK_LIFE.setColumnName("STK_LIFE");
		jdbSTK_LIFE.setDataSet(OfficeMaster);
		jdbSTK_DMY.setColumnName("STK_DMY");
		jdbSTK_DMY.setDataSet(OfficeMaster);
		jdbSTK_DMY.setItems(null);
		jdbSTK_ROLEV.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbSTK_ROLEV.setText("jdbTextField4");
		jdbSTK_ROLEV.setColumnName("STK_ROLEV");
		jdbSTK_ROLEV.setDataSet(OfficeMaster);
		jdbSTK_REORD.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbSTK_REORD.setText("jdbTextField5");
		jdbSTK_REORD.setColumnName("STK_REORD");
		jdbSTK_REORD.setDataSet(OfficeMaster);
		jdbSTK_MESS.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbSTK_MESS.setText("jdbTextField6");
		jdbSTK_MESS.setColumnName("STK_MESS");
		jdbSTK_MESS.setDataSet(OfficeMaster);
		jdbSTK_STATUS.setColumnName("STK_STATUS");
		jdbSTK_STATUS.setDataSet(OfficeMaster);
		jPanel_Supplier.setLayout(bdrL_Supplier);
		jL_Vend.setText("Supplier Code :");
		jPanel1.setLayout(xYLayout2);
		jL_VItem.setText("Item Code :");
		jdbTextField7.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField7.setText("jdbTextField7");
		jdbTextField7.setColumnName("STK_VEND");
		jdbTextField7.setDataSet(OfficeMaster);
		jdbTextField8.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField8.setText("jdbTextField8");
		jdbTextField8.setColumnName("STK_VITEM");
		jdbTextField8.setDataSet(OfficeMaster);
		jInq_Vendor.setPreferredSize(new Dimension(20, 20));
		jdbL_VendorName.setText("jdbLabel1");
		xYLayout2.setHeight(0);
		bdrL_Supplier.setHgap(0);
		bdrL_Supplier.setVgap(5);
		jPanel2.setLayout(xYLayout3);
		jLabel13.setText("Item Code :");
		jPanel_Supplier1.setLayout(borderLayout3);
		jLabel14.setText("Supplier Code :");
		borderLayout3.setHgap(0);
		borderLayout3.setVgap(5);
		jdbL_Vendor1.setText("jdbLabel1");
		jdbTextField9.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField9.setText("jdbTextField7");
		jInq_Vendor1.setPreferredSize(new Dimension(20, 20));
		xYLayout3.setHeight(0);
		jdbTextField10.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField10.setText("jdbTextField8");
		jPanel_Issue.setLayout(borderLayout4);
		jPanel3.setLayout(borderLayout6);
		jPanel4.setLayout(borderLayout5);
		jLabel15.setBorder(null);
		jLabel15.setText("Alternate Vendor");
		tableScrollPane1.setBorder(null);
		jPanel5.setLayout(flowLayout2);
		flowLayout2.setAlignment(FlowLayout.LEFT);
		flowLayout2.setHgap(2);
		flowLayout2.setVgap(2);
		jPanel6.setLayout(borderLayout7);
		borderLayout4.setVgap(0);
		jLabel16.setText("Issuance Information");
		jPanel7.setLayout(flowLayout3);
		flowLayout3.setAlignment(FlowLayout.LEFT);
		flowLayout3.setHgap(0);
		flowLayout3.setVgap(2);
		jL_UM.setBorder(null);
		jL_UM.setText("Unit of Measure :");
		jPanel8.setLayout(xYLayout4);
		jPanel5.setBorder(BorderFactory.createEtchedBorder());
		jPanel4.setBorder(null);
		jPanel9.setBorder(BorderFactory.createEtchedBorder());
		jPanel9.setLayout(flowLayout5);
		flowLayout5.setAlignment(FlowLayout.LEFT);
		flowLayout5.setHgap(0);
		flowLayout5.setVgap(2);
		jLabel18.setBorder(null);
		jLabel18.setText("Purchase Information");
		jL_Price.setText("Unit Price :");
		jPanel7.setBorder(BorderFactory.createEtchedBorder());
		jL_Qty.setText("On Hand :");
		jL_Reserved.setText("Reserved :");
		jL_Available.setText("Stock Available :");
		xYLayout4.setHeight(0);
		jdbTextField11.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField11.setText("jdbTextField11");
		jdbTextField11.setColumnName("STK_UM");
		jdbTextField11.setDataSet(OfficeMaster);
		jdbTextField12.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField12.setText("jdbTextField12");
		jdbTextField12.setColumnName("STK_PRICE");
		jdbTextField12.setDataSet(OfficeMaster);
		jdbTextField13.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField13.setText("jdbTextField13");
		jdbTextField13.setColumnName("STK_QTY");
		jdbTextField13.setDataSet(OfficeMaster);
		jdbTextField14.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField14.setText("jdbTextField14");
		jdbTextField14.setColumnName("STK_RESERVE");
		jdbTextField14.setDataSet(OfficeMaster);
		jdbTextField15.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField15.setText("jdbTextField15");
		jPanel8.setBorder(null);
		jPanel_Image.setLayout(borderLayout8);
		jdbLabel1.setBorder(BorderFactory.createEtchedBorder());
		jdbLabel1.setHorizontalAlignment(SwingConstants.CENTER);
		jdbLabel1.setHorizontalTextPosition(SwingConstants.TRAILING);
		jdbLabel1.setText("jdbLabel1");
		jdbLabel1.setColumnName("STK_IMAGE");
		jdbLabel1.setDataSet(OfficeMaster);
		jBtn_Load.setPreferredSize(new Dimension(80, 24));
		jBtn_Load.setText("Load");
		jBtn_Clear.setPreferredSize(new Dimension(80, 24));
		jBtn_Clear.setText("Clear");
		jPanel10.setLayout(flowLayout4);
		flowLayout4.setHgap(20);
		jTabbedPane.setBorder(BorderFactory.createEtchedBorder());

		jPanel_Body.add(jPanel_Head, BorderLayout.NORTH);
		jPanel_Head.add(jL_Item, null);
		jPanel_Body.add(jTabbedPane, BorderLayout.CENTER);
		jPanel_Head.add(jTF_Item, null);
		jPanel_Head.add(jInq_Item, null);
		jTabbedPane.add(jPanel_Item, "Item");
		jPanel_Item.add(jdbSTK_TYPE, new XYConstraints(116, 17, 204, -1));
		jPanel_Item.add(jdbSTK_ASSET, new XYConstraints(116, 39, 204, -1));
		jPanel_Item.add(jdbSTK_CLASS, new XYConstraints(116, 64, 204, -1));
		jPanel_Item.add(jL_Type, new XYConstraints(27, 16, -1, -1));
		jPanel_Item.add(jL_Acct, new XYConstraints(48, 43, -1, -1));
		jPanel_Item.add(jL_Class, new XYConstraints(40, 70, -1, -1));
		jPanel_Item.add(jL_Desc, new XYConstraints(49, 96, -1, -1));
		jPanel_Item.add(jL_Brand, new XYConstraints(74, 123, -1, -1));
		jPanel_Item.add(jL_Life, new XYConstraints(7, 150, -1, -1));
		jPanel_Item.add(jL_Min, new XYConstraints(36, 177, -1, -1));
		jPanel_Item.add(jL_Reord, new XYConstraints(18, 203, -1, -1));
		jPanel_Item.add(jL_Mess, new XYConstraints(60, 230, -1, -1));
		jPanel_Item.add(jL_Status, new XYConstraints(71, 257, -1, -1));
		jPanel_Item.add(jdbSTK_DESC, new XYConstraints(116, 92, 204, -1));
		jPanel_Item.add(jdbSTK_BRAND, new XYConstraints(116, 121, 204, -1));
		jPanel_Item.add(jdbSTK_LIFE, new XYConstraints(116, 146, 46, -1));
		jPanel_Item.add(jdbSTK_DMY, new XYConstraints(163, 148, 49, -1));
		jPanel_Item.add(jdbSTK_ROLEV, new XYConstraints(116, 174, 46, -1));
		jPanel_Item.add(jdbSTK_REORD, new XYConstraints(116, 199, 47, -1));
		jPanel_Item.add(jdbSTK_MESS, new XYConstraints(116, 228, 47, -1));
		jPanel_Item.add(jdbSTK_STATUS, new XYConstraints(116, 257, 204, -1));
		jTabbedPane.add(jPanel_Supplier, "Supplier");
		jPanel_Supplier.add(jPanel1, BorderLayout.NORTH);
		jPanel1.add(jL_Vend, new XYConstraints(9, 7, -1, 13));
		jPanel1.add(jL_VItem, new XYConstraints(25, 31, -1, -1));
		jPanel1.add(jdbTextField7, new XYConstraints(89, 5, 77, -1));
		jPanel1.add(jdbTextField8, new XYConstraints(89, 29, 79, -1));
		jPanel1.add(jInq_Vendor, new XYConstraints(169, 5, -1, -1));
		jTabbedPane.add(jPanel_Issue, "Issuance");
		jPanel_Issue.add(jPanel3, BorderLayout.NORTH);
		jPanel8.add(jL_Available, new XYConstraints(231, 52, -1, -1));
		jPanel8.add(jL_Qty, new XYConstraints(261, 4, -1, -1));
		jPanel8.add(jL_Reserved, new XYConstraints(257, 28, -1, -1));
		jPanel8.add(jL_Price, new XYConstraints(41, 39, -1, -1));
		jPanel8.add(jL_UM, new XYConstraints(10, 13, -1, -1));
		jPanel8.add(jdbTextField11, new XYConstraints(95, 8, 86, -1));
		jPanel8.add(jdbTextField12, new XYConstraints(95, 35, 86, -1));
		jPanel8.add(jdbTextField13, new XYConstraints(313, 1, 84, -1));
		jPanel8.add(jdbTextField14, new XYConstraints(313, 25, 85, -1));
		jPanel8.add(jdbTextField15, new XYConstraints(313, 48, -1, -1));
		jPanel3.add(jPanel9, BorderLayout.NORTH);
		jPanel9.add(jLabel18, null);
		jPanel3.add(jPanel8, BorderLayout.CENTER);
		jPanel_Issue.add(jPanel6, BorderLayout.CENTER);
		jPanel6.add(jPanel7, BorderLayout.NORTH);
		jPanel7.add(jLabel16, null);
		jPanel6.add(tableScrollPane3, BorderLayout.CENTER);
		tableScrollPane3.getViewport().add(jdbTable3, null);
		jTabbedPane.add(jPanel_Image, "Image");
		jPanel_Image.add(jdbLabel1, BorderLayout.CENTER);
		jPanel_Image.add(jPanel10, BorderLayout.SOUTH);
		jPanel10.add(jBtn_Load, null);
		jPanel10.add(jBtn_Clear, null);
		jPanel1.add(jdbL_VendorName, new XYConstraints(198, 8, -1, -1));
		jPanel_Supplier.add(jPanel4, BorderLayout.CENTER);
		jPanel4.add(jPanel5, BorderLayout.NORTH);
		jPanel5.add(jLabel15, null);
		jPanel4.add(tableScrollPane1, BorderLayout.CENTER);
		tableScrollPane1.getViewport().add(jdbTable1, null);
		jPanel2.add(jLabel14, new XYConstraints(9, 7, -1, 13));
		jPanel2.add(jLabel13, new XYConstraints(25, 31, -1, -1));
		jPanel2.add(jdbTextField9, new XYConstraints(89, 5, -1, -1));
		jPanel2.add(jdbTextField10, new XYConstraints(89, 29, -1, -1));
		jPanel2.add(jInq_Vendor1, new XYConstraints(169, 5, -1, -1));
		jPanel2.add(jdbL_Vendor1, new XYConstraints(198, 8, -1, -1));
		jPanel_Supplier1.add(jPanel2, BorderLayout.NORTH);
		jPanel_Supplier1.add(tableScrollPane2, BorderLayout.CENTER);
		tableScrollPane2.add(jdbTable2, null);

		getContentPane().add(jToolBar, BorderLayout.NORTH);
		getContentPane().add(jPanel_Body, BorderLayout.CENTER);
	}
}
