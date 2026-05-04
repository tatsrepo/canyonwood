//-- Ok --//
package mics.Options;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.event.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jb.util.*;
import datafiles.*;
import micsClient.*;
import tools.*;
import mics.*;

public class CompanyProfile extends TaskInFrame
{
	static Font				Tahoma11			= new Font("Tahoma", 0, 11);
	DBDisposeMonitor		dBDisposeMonitor	= new DBDisposeMonitor();

	private CompanyFile		companyProfile		= new CompanyFile();
	private ClientProvider	companyProfile_Provider;
	private ClientResolver	companyProfile_Resolver;

	private MicsMenuBar		jMenuBar = new MicsMenuBar(TBProp.tc_CLOSE | TBProp.tc_PRINT | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_TABDELETE);
	private MicsToolBar		jToolBar = new MicsToolBar(TBProp.tc_CLOSE | TBProp.tc_PRINT | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_TABDELETE);

//Components
	private JSplitPane		jSplitPane			= new JSplitPane();
	private JdbTable		jdbTable			= new JdbTable();
	private TableScrollPane tableScrollPane		= new TableScrollPane();

	private JPanel			jPanel_Body			= new JPanel();
	private GridBagLayout	gBagLayout			= new GridBagLayout();

	private JLabel			jL_RegName			= new JLabel();
	private JdbTextField	jdb_RegName			= new JdbTextField();
	private JLabel			jL_BusAddr			= new JLabel();
	private JScrollPane		jsp_BusAddr			= new JScrollPane();
	private JdbTextArea		jdb_BusAddr			= new JdbTextArea();
	private JLabel			jL_TIN				= new JLabel();
	private JdbTextField	jdb_TIN				= new JdbTextField();
	private JLabel			jL_VAT				= new JLabel();
	private JdbTextField	jdb_VAT				= new JdbTextField();
	private JLabel			jL_TelNo			= new JLabel();
	private JdbTextField	jdb_TelNo			= new JdbTextField();
	private JLabel			jL_FaxNo			= new JLabel();
	private JdbTextField	jdb_FaxNo			= new JdbTextField();
	private JLabel			jL_EMail			= new JLabel();
	private JdbTextField	jdb_EMail			= new JdbTextField();

	public CompanyProfile()
	{
		try
		{
			jbInit();
		}
		catch(Exception e)
		{
			Functions.ErrorMessage(e.getMessage());
		}
	}

	private void jbInit() throws Exception
	{
		dBDisposeMonitor.setDataAwareComponentContainer(this);
		setTitle("Company Profile");
		setBounds(0, 0, 450, 400);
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

//Company Code
		companyProfile.COMP_NAME.setWidth(39);
		companyProfile.COMP_ADDR.setVisible(TriStateProperty.FALSE);
		companyProfile.COMP_TIN.setVisible(TriStateProperty.FALSE);
		companyProfile.COMP_TEL.setVisible(TriStateProperty.FALSE);
		companyProfile.COMP_FAX.setVisible(TriStateProperty.FALSE);
		companyProfile.COMP_EMAIL.setVisible(TriStateProperty.FALSE);
		companyProfile.COMP_VAT.setVisible(TriStateProperty.FALSE);

		companyProfile.setColumns(new Column[]
		{
			companyProfile.COMP_CODE,
			companyProfile.COMP_NAME,
			companyProfile.COMP_ADDR,
			companyProfile.COMP_TIN,
			companyProfile.COMP_TEL,
			companyProfile.COMP_FAX,
			companyProfile.COMP_EMAIL,
			companyProfile.COMP_VAT
		});
		companyProfile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				CompanyProfile_dataChanged(e);
			}
		});
		companyProfile.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				CompanyProfile_updateError(dataSet, row, ex, response);
			}
		});
		companyProfile_Provider = new ClientProvider("select COMP_CODE, COMP_NAME, COMP_ADDR, COMP_TIN, COMP_TEL, COMP_FAX, COMP_EMAIL, COMP_VAT from CompanyProfile");
		companyProfile_Resolver = new ClientResolver(companyProfile_Provider.getSQLQuery(), new String[] {"COMP_CODE"});
		companyProfile.setProvider(companyProfile_Provider);
		companyProfile.setResolver(companyProfile_Resolver);
		companyProfile.open();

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
		jMenuBar.jEdit_Add.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_Add_actionPerformed(e);
			}
		});
		jMenuBar.jEdit_TabDelete.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_TabDelete_actionPerformed(e);
			}
		});

// Tool Bar
		jToolBar.setAction(jToolBar.tbClose,	jMenuBar.jFile_Close,		true);
		jToolBar.setAction(jToolBar.tbPrint,	jMenuBar.jFile_Print,		true);
		jToolBar.setAction(jToolBar.tbSave,		jMenuBar.jFile_Save,		false);
		jToolBar.setAction(jToolBar.tbAdd,		jMenuBar.jEdit_Add,			true);
		jToolBar.setAction(jToolBar.tbDelete,	jMenuBar.jEdit_TabDelete,	true);

//Components
		tableScrollPane.setBorder(BorderFactory.createEtchedBorder());
		tableScrollPane.setPreferredSize(new Dimension(67, 100));

		jdbTable.setFont(Tahoma11);
		jdbTable.setDataSet(companyProfile);
		tableScrollPane.getViewport().add(jdbTable);

		jPanel_Body.setLayout(gBagLayout);

		jL_RegName.setFont(Tahoma11);
		jL_RegName.setText("Registered Name : ");
		jL_RegName.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_RegName.setHorizontalTextPosition(SwingConstants.TRAILING);
		jdb_RegName.setFont(Tahoma11);
		jdb_RegName.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_RegName.setColumnName("COMP_NAME");
		jdb_RegName.setDataSet(companyProfile);

		jL_BusAddr.setFont(Tahoma11);
		jL_BusAddr.setText("Business Address : ");
		jL_BusAddr.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_BusAddr.setHorizontalTextPosition(SwingConstants.TRAILING);
		jdb_BusAddr.setFont(Tahoma11);
		jdb_BusAddr.setBorder(null);
		jdb_BusAddr.setLineWrap(false);
		jdb_BusAddr.setTabSize(4);
		jdb_BusAddr.setColumnName("COMP_ADDR");
		jdb_BusAddr.setDataSet(companyProfile);
		jdb_BusAddr.setEnablePopupMenu(false);
		jdb_BusAddr.setEnableUndoRedo(false);
		jdb_BusAddr.setEnableFileLoading(false);
		jdb_BusAddr.setEnableFileSaving(false);
		jsp_BusAddr.setAutoscrolls(false);
		jsp_BusAddr.setBorder(BorderFactory.createLoweredBevelBorder());
		jsp_BusAddr.getViewport().add(jdb_BusAddr);

		jL_TIN.setText("T.I.N. : ");
		jL_TIN.setFont(Tahoma11);
		jL_TIN.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_TIN.setHorizontalTextPosition(SwingConstants.TRAILING);
		jdb_TIN.setFont(Tahoma11);
		jdb_TIN.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_TIN.setColumnName("COMP_TIN");
		jdb_TIN.setDataSet(companyProfile);

		jL_VAT.setFont(Tahoma11);
		jL_VAT.setText("VAT : ");
		jL_VAT.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_VAT.setHorizontalTextPosition(SwingConstants.TRAILING);
		jdb_VAT.setFont(Tahoma11);
		jdb_VAT.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_VAT.setColumnName("COMP_VAT");
		jdb_VAT.setDataSet(companyProfile);

		jL_TelNo.setFont(Tahoma11);
		jL_TelNo.setText("Telephone Numbers : ");
		jL_TelNo.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_TelNo.setHorizontalTextPosition(SwingConstants.TRAILING);
		jdb_TelNo.setFont(Tahoma11);
		jdb_TelNo.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_TelNo.setColumnName("COMP_TEL");
		jdb_TelNo.setDataSet(companyProfile);

		jL_FaxNo.setFont(Tahoma11);
		jL_FaxNo.setText("Fax Numbers : ");
		jL_FaxNo.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_FaxNo.setHorizontalTextPosition(SwingConstants.TRAILING);
		jdb_FaxNo.setFont(Tahoma11);
		jdb_FaxNo.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_FaxNo.setColumnName("COMP_FAX");
		jdb_FaxNo.setDataSet(companyProfile);

		jL_EMail.setFont(Tahoma11);
		jL_EMail.setText("E-Mail Address : ");
		jL_EMail.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_EMail.setHorizontalTextPosition(SwingConstants.TRAILING);
		jdb_EMail.setFont(Tahoma11);
		jdb_EMail.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_EMail.setColumnName("COMP_EMAIL");
		jdb_EMail.setDataSet(companyProfile);

		jPanel_Body.add(jL_RegName,		new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
		jPanel_Body.add(jL_BusAddr,		new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
		jPanel_Body.add(jL_TIN,			new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
		jPanel_Body.add(jL_VAT,			new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
		jPanel_Body.add(jL_TelNo,		new GridBagConstraints(0, 4, 1, 1, 0.0, 0.0, GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
		jPanel_Body.add(jL_FaxNo,		new GridBagConstraints(0, 5, 1, 1, 0.0, 0.0, GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
		jPanel_Body.add(jL_EMail,		new GridBagConstraints(0, 6, 1, 1, 0.0, 0.0, GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));

		jPanel_Body.add(jdb_RegName,	new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 288, 0));
		jPanel_Body.add(jsp_BusAddr,	new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 265, 47));
		jPanel_Body.add(jdb_TIN,		new GridBagConstraints(1, 2, 2, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 288, 0));
		jPanel_Body.add(jdb_VAT,		new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 288, 0));
		jPanel_Body.add(jdb_TelNo,		new GridBagConstraints(1, 4, 3, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 288, 0));
		jPanel_Body.add(jdb_FaxNo,		new GridBagConstraints(1, 5, 4, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 288, 0));
		jPanel_Body.add(jdb_EMail,		new GridBagConstraints(1, 6, 5, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 288, 0));

		jSplitPane.setOrientation(JSplitPane.VERTICAL_SPLIT);
		jSplitPane.setDividerLocation(100);
		jSplitPane.setDividerSize(3);
		jSplitPane.add(tableScrollPane, JSplitPane.TOP);
		jSplitPane.add(jPanel_Body, JSplitPane.BOTTOM);

		getContentPane().add(jToolBar, BorderLayout.NORTH);
		getContentPane().add(jSplitPane, BorderLayout.CENTER);
	}

	private void CompanyProfile_updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		saveFile();
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repCompanyProfile");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		companyProfile.last();
		companyProfile.insertRow(false);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		companyProfile.deleteRow();
	}

	private void CompanyProfile_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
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

	private void saveFile()
	{
		companyProfile.post();
		companyProfile.saveChanges();
		companyProfile.resetPendingStatus(true);
		setSave(false);
	}

	private void setSave(boolean sw)
	{
		jMenuBar.jFile_Save.setEnabled(sw);
		jToolBar.tbSave.setEnabled(sw);
	}
}
