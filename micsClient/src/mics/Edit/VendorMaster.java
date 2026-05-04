package mics.Edit;

import java.awt.*;
import javax.swing.*;

import com.borland.dbswing.*;
import com.borland.jbcl.layout.*;
import tools.*;
import mics.*;
import datafiles.*;

public class VendorMaster extends TaskInFrame
{
	private JLabel tbClose = new JLabel();
	private JToolBar jToolBar = new JToolBar();
	private JLabel tbAdd = new JLabel();
	private JLabel tbReset = new JLabel();
	private JLabel tbPrint = new JLabel();
	private JLabel tbDelete = new JLabel();
	private JLabel tbSave = new JLabel();
	private JLabel jInq_Code = new JLabel();
	private FlowLayout flowL_Header = new FlowLayout();
	private BorderLayout bdrL_Body = new BorderLayout();
	private JLabel jL_Name = new JLabel();
	private JTextField jTF_Code = new JTextField();
	private JPanel jPanel_Body = new JPanel();
	private JLabel jL_Code = new JLabel();
	private JPanel jPanel_Head = new JPanel();
	private JLabel jL_AccountName = new JLabel();
	private JTabbedPane jTabbedPane = new JTabbedPane();
	private XYLayout xYL_Information = new XYLayout();
	private JPanel jPanel_Information = new JPanel();
	private JLabel jL_Contact = new JLabel();
	private JLabel jLabel1 = new JLabel();
	private JLabel jLabel2 = new JLabel();
	private JLabel jLabel3 = new JLabel();
	private JLabel jLabel4 = new JLabel();
	private JLabel jLabel5 = new JLabel();
	private JLabel jLabel6 = new JLabel();
	private JLabel jLabel7 = new JLabel();
	private JLabel jLabel8 = new JLabel();
	private JdbTextField jdbTextField1 = new JdbTextField();
	private JdbTextField jdbTextField2 = new JdbTextField();
	private JScrollPane jSP_Comments = new JScrollPane();
	private JdbTextArea jdbTA_Comments = new JdbTextArea();
	private JdbTextField jdbTextField3 = new JdbTextField();
	private JdbComboBox jdbComboBox1 = new JdbComboBox();
	private JdbTextField jdbTextField4 = new JdbTextField();
	private JdbTextField jdbTextField5 = new JdbTextField();
	private JdbTextField jdbTextField6 = new JdbTextField();
	private JdbTextField jdbTextField7 = new JdbTextField();
	private JdbTextField jdbTextField8 = new JdbTextField();

	public VendorMaster()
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
		setTitle("Vendor Masterfile Maintenance");
		setBounds(0, 0, 400, 442);
		setClosable(true);
		setIconifiable(true);
		setMaximizable(true);
		setResizable(true);

		jToolBar.setFloatable(false);
		jToolBar.setBorder(null);
		flowL_Header.setAlignment(FlowLayout.LEFT);
		jTF_Code.setPreferredSize(new Dimension(100, 20));
		jTF_Code.setBorder(BorderFactory.createLoweredBevelBorder());
		jPanel_Body.setLayout(bdrL_Body);
		jL_Code.setFont(new java.awt.Font("Tahoma", 0, 11));
		jL_Code.setText("Vendor Code : ");
		jPanel_Head.setLayout(flowL_Header);
		jPanel_Head.setBorder(BorderFactory.createEtchedBorder());
		jL_AccountName.setFont(new java.awt.Font("Tahoma", 0, 11));
		jL_AccountName.setText("Name :");
		jTabbedPane.setFont(new java.awt.Font("Tahoma", 0, 11));
		jPanel_Information.setBorder(BorderFactory.createEtchedBorder());
		jPanel_Information.setLayout(xYL_Information);
		jL_Contact.setFont(new java.awt.Font("Tahoma", 0, 11));
		jL_Contact.setText("Contact Person :");
		jLabel1.setFont(new java.awt.Font("Tahoma", 0, 11));
		jLabel1.setText("Address :");
		jLabel2.setFont(new java.awt.Font("Tahoma", 0, 11));
		jLabel2.setText("City :");
		jLabel3.setFont(new java.awt.Font("Tahoma", 0, 11));
		jLabel3.setText("Country :");
		jLabel4.setFont(new java.awt.Font("Tahoma", 0, 11));
		jLabel4.setText("Zip Code :");

		jLabel5.setFont(new java.awt.Font("Tahoma", 0, 11));
		jLabel5.setText("TIN :");
		jLabel6.setFont(new java.awt.Font("Tahoma", 0, 11));
		jLabel6.setText("Telephone :");
		jLabel7.setFont(new java.awt.Font("Tahoma", 0, 11));
		jLabel7.setText("Fax :");
		jLabel8.setFont(new java.awt.Font("Tahoma", 0, 11));
		jLabel8.setText("Billing Group :");
		jdbTextField1.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField1.setText("jdbTextField1");
		jdbTextField2.setText("jdbTextField1");
		jdbTextField2.setBorder(BorderFactory.createLoweredBevelBorder());
		jSP_Comments.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTA_Comments.setBorder(null);
		jdbTA_Comments.setColumnName("Particulars");
		jdbTextField3.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField3.setText("jdbTextField1");
		jdbComboBox1.setBorder(null);
		jdbComboBox1.setMinimumSize(new Dimension(31, 20));
		jdbComboBox1.setPreferredSize(new Dimension(31, 20));
		jdbComboBox1.setActionCommand("comboBoxChanged");
		jdbTextField4.setText("jdbTextField1");
		jdbTextField4.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField5.setText("jdbTextField1");
		jdbTextField5.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField6.setText("jdbTextField1");
		jdbTextField6.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField7.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField7.setText("jdbTextField1");
		jdbTextField8.setBorder(BorderFactory.createLoweredBevelBorder());
		jdbTextField8.setText("jdbTextField1");
		jToolBar.add(tbClose);
		jToolBar.add(tbPrint);
		jToolBar.add(tbReset);
		jToolBar.add(tbSave);
		jToolBar.add(tbAdd);
		jToolBar.add(tbDelete);
		jPanel_Body.add(jPanel_Head, BorderLayout.NORTH);
		jPanel_Head.add(jL_Code);
		jPanel_Head.add(jTF_Code);
		jPanel_Head.add(jInq_Code);
		jPanel_Head.add(jL_Name);
		jPanel_Body.add(jTabbedPane, BorderLayout.CENTER);
		jTabbedPane.add(jPanel_Information, "Vendor Data");
		jPanel_Information.add(jL_AccountName, new XYConstraints(54, 5, -1, -1));
		jPanel_Information.add(jL_Contact, new XYConstraints(3, 28, -1, -1));
		jPanel_Information.add(jLabel1, new XYConstraints(42, 50, -1, -1));
		jPanel_Information.add(jLabel2, new XYConstraints(68, 106, -1, -1));
		jPanel_Information.add(jLabel3, new XYConstraints(46, 130, -1, -1));
		jPanel_Information.add(jLabel4, new XYConstraints(38, 153, -1, -1));
		jPanel_Information.add(jLabel5, new XYConstraints(69, 177, -1, -1));
		jPanel_Information.add(jLabel6, new XYConstraints(29, 200, -1, -1));
		jPanel_Information.add(jLabel7, new XYConstraints(69, 224, -1, -1));
		jPanel_Information.add(jLabel8, new XYConstraints(17, 247, -1, -1));
		jPanel_Information.add(jdbTextField1, new XYConstraints(102, 3, 276, -1));
		jPanel_Information.add(jdbTextField2, new XYConstraints(102, 26, 276, -1));
		jPanel_Information.add(jSP_Comments, new XYConstraints(102, 50, 277, 51));
		jPanel_Information.add(jdbTextField3, new XYConstraints(102, 104, 144, -1));
		jPanel_Information.add(jdbComboBox1, new XYConstraints(102, 128, 162, -1));
		jPanel_Information.add(jdbTextField4, new XYConstraints(102, 151, 71, -1));
		jPanel_Information.add(jdbTextField5, new XYConstraints(102, 175, 144, -1));
		jPanel_Information.add(jdbTextField6, new XYConstraints(102, 198, 289, -1));
		jPanel_Information.add(jdbTextField7, new XYConstraints(102, 222, 289, -1));
		jPanel_Information.add(jdbTextField8, new XYConstraints(102, 245, 71, -1));
		jSP_Comments.add(jdbTA_Comments, null);

		getContentPane().add(jToolBar, BorderLayout.NORTH);
		getContentPane().add(jPanel_Body, BorderLayout.CENTER);
	}
}
