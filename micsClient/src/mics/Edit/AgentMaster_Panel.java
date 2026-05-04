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

public class AgentMaster_Panel extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main			= new BorderLayout();

	static Font				Tahoma11			= new Font("Tahoma", 0, 11);
	DBDisposeMonitor		dBDisposeMonitor	= new DBDisposeMonitor();

	private boolean			In_Inquire;

// Agent Master
	private AgentFile		agentFile			= new AgentFile();
	private ClientProvider	agentFile_Provider;
	private ClientResolver	agentFile_Resolver;

// Agent Master (Parent)
	private AgentFile		ParentFile			= new AgentFile();
	private ClientProvider	ParentFile_Provider;

// Table (Group Code)
	private CodeFile		GroupCode			= new CodeFile();
	private ClientProvider	GroupCode_Provider;

// Table (Level Code)
	private SelectFile		LevelCode			= new SelectFile();
	private ClientProvider	LevelCode_Provider;

// Table (Status Code)
	private SelectFile		StatusCode			= new SelectFile();
	private ClientProvider	StatusCode_Provider;

// Menu/Tool Bar
	private MicsToolBar		jToolBar;

// Inquire
	private JMenuItem		jmInq_Code		= new JMenuItem();
	private JMenuItem		jmInq_Parent	= new JMenuItem();

// Tool Bar
	private BorderLayout	bdrL_ToolPanel	= new BorderLayout();
	private JPanel			jPanel_Tool		= new JPanel();

	private JLabel			jNewRecord		= new JLabel();

// Body
	private JPanel			jPanel_Body		= new JPanel();
	private BorderLayout	bdrL_Body		= new BorderLayout();

	private JPanel			jPanel_Head		= new JPanel();
	private FlowLayout		fL_Head			= new FlowLayout();

	private JLabel			jL_Code			= new JLabel();
	private UCTextField		jTF_Code		= new UCTextField();
	private TBLabel			jInq_Code		= new TBLabel();

	private JPanel			jPanel_Detail	= new JPanel();
	private XYLayout		xYL_Detail		= new XYLayout();

	private JLabel			jL_Group		= new JLabel();
	private JdbComboBox		jcb_Group		= new JdbComboBox();

	private JLabel			jL_Name			= new JLabel();
	private JdbTextField	jdb_Name		= new JdbTextField();

	private JLabel			jL_Address		= new JLabel();
	private JScrollPane 	jsp_Address		= new JScrollPane();
	private JdbTextArea		jdb_Address		= new JdbTextArea();

	private JLabel			jL_TIN			= new JLabel();
	private JdbTextField	jdb_TIN			= new JdbTextField();

	private JLabel			jL_Level		= new JLabel();
	private JdbComboBox		jcb_Level		= new JdbComboBox();

	private JLabel			jL_Parent		= new JLabel();
	private JdbTextField	jdb_Parent		= new JdbTextField();
	private TBLabel			jInq_Parent = new TBLabel();
	private JdbLabel		jdbL_Parent = new JdbLabel();

	private JLabel			jL_Status		= new JLabel();
	private JdbComboBox		jcb_Status		= new JdbComboBox();

	private JLabel			jL_StatusDate	= new JLabel();
	private JdbTextField	jdb_StatusDate	= new JdbTextField();

// Parameter Row
	private Column			param_Agent		= new Column();
	private Column			param_Parent	= new Column();

	public AgentMaster_Panel(Boolean istask, TaskInFrame frame)
	{
		setTitle("Agent Master");
		callerFrame	= frame;
		isTask		= istask.booleanValue();
		try
		{
			jbInit();
			Functions.disablePanel(jPanel_Detail);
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

		setLayout(bdrL_Main);
		dBDisposeMonitor.setDataAwareComponentContainer(this);
		callerFrame.setJMenuBar(jMenuBar);
		callerFrame.addInternalFrameListener(new InternalFrameAdapter()
		{
			public void internalFrameClosing(InternalFrameEvent e)
			{
				this_internalFrameClosing(e);
			}
		});

// Parameter Row
		param_Agent.setColumnName("agent");
		param_Agent.setDataType(Variant.STRING);

		param_Parent.setColumnName("parent");
		param_Parent.setDataType(Variant.STRING);

//Agent Master (AgentMaster)
		agentFile.AG_GROUP.setPickList(new PickListDescriptor(GroupCode, new String[] {"P_CODE2"}, new String[] {"P_DESC"}, new String[] {"AG_GROUP"}, "P_DESC", false));
		agentFile.AG_LEVEL.setPickList(new PickListDescriptor(LevelCode, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"AG_LEVEL"}, "P_DESC", false));
		agentFile.AG_PARENT.addColumnChangeListener(new ColumnChangeAdapter()
		{
			public void changed(DataSet dataSet, Column column, Variant variant)
			{
				get_Parent();
			}
		});

		agentFile.AG_STATUS.setPickList(new PickListDescriptor(StatusCode, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"AG_STATUS"}, "P_DESC", false));
		agentFile.setColumns(new Column[]
		{
			agentFile.AG_CODE,
			agentFile.AG_GROUP,
			agentFile.AG_NAME,
			agentFile.AG_ADDR,
			agentFile.AG_TIN,
			agentFile.AG_LEVEL,
			agentFile.AG_PARENT,
			agentFile.AG_STATUS,
			agentFile.AG_DSTAT,
			agentFile.AG_COMMENTS
		});
		agentFile.addEditListener(new EditAdapter()
		{
			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
			{
				agentFile_adding(dataSet, newRow);
			}

			public void updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
			{
				agentFile_updating(dataSet, newRow, oldRow);
			}

			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				agentFile_updateError(dataSet, row, ex, response);
			}
		});
		agentFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent de)
			{
				agentFile_dataChanged(de);
			}
		});
		agentFile_Provider = new ClientProvider("select * from AgentMaster where AG_CODE = :agent", new Column[] {param_Agent});
		agentFile.setProvider(agentFile_Provider);
		agentFile_Resolver = new ClientResolver(agentFile_Provider.getSQLQuery(), new Column[] {param_Agent}, new String[] {"AG_CODE"});
		agentFile.setResolver(agentFile_Resolver);

// Parent File
		ParentFile.setColumns(new Column[] {ParentFile.AG_NAME});
		ParentFile_Provider = new ClientProvider("select * from AgentMaster where AG_CODE = :parent", new Column[] {param_Parent});
		ParentFile.setProvider(ParentFile_Provider);

// Table (Group)
		GroupCode.setColumns(new Column[] {GroupCode.P_CODE2, GroupCode.P_DESC});
		GroupCode_Provider = new ClientProvider("select P_CODE2, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbAgentGroup"));
		GroupCode.setProvider(GroupCode_Provider);
		GroupCode.open();

// Table (Level)
		LevelCode.setColumns(new Column[] {LevelCode.P_SELE, LevelCode.P_DESC});
		LevelCode_Provider = new ClientProvider("select P_SELE, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbAgentLevel"));
		LevelCode.setProvider(LevelCode_Provider);
		LevelCode.open();

// Table (Status)
		StatusCode.setColumns(new Column[] {StatusCode.P_SELE, StatusCode.P_DESC});
		StatusCode_Provider = new ClientProvider("select P_SELE, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbAgentStatus"));
		StatusCode.setProvider(StatusCode_Provider);
		StatusCode.open();

//Menu Bar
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
		jMenuBar.jEdit_Delete.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_Delete_actionPerformed(e);
			}
		});

//======ToolBar Components
		if (!isTask)
		   jToolBar.setAction(jToolBar.tbClose,	jMenuBar.jFile_Close,	true);

		jToolBar.setAction(jToolBar.tbPrint,	jMenuBar.jFile_Print,	true);
		jToolBar.setAction(jToolBar.tbSave,		jMenuBar.jFile_Save,	false);
		jToolBar.setAction(jToolBar.tbReset,	jMenuBar.jEdit_Reset,	false);
		jToolBar.setAction(jToolBar.tbDelete,	jMenuBar.jEdit_Delete,	false);

//Inquire Components
		Functions.setToolBar(getClass(), jInq_Code, "Search Agent Code", jmInq_Code, "inquire.gif", true );
		Functions.setToolBar(getClass(), jInq_Parent, "Search Parent Code", jmInq_Parent, "inquire.gif", false);

		jInq_Code.addMouseListener(new IconBox());
		jInq_Code.setPreferredSize(new Dimension(20, 20));

		jmInq_Code.setEnabled(true);
		jmInq_Code.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Inq_Code();
			}
		});

		jInq_Parent.addMouseListener(new IconBox());
		jInq_Parent.setPreferredSize(new Dimension(20, 20));

		jmInq_Parent.setEnabled(true);
		jmInq_Parent.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Inq_Parent();
			}
		});

// Components
		jNewRecord.setVisible(false);
		jNewRecord.setIcon(new ImageIcon(this.getClass().getResource("/mics/resources/toolbars/new.gif")));

		jPanel_Tool.setLayout(bdrL_ToolPanel);
		jPanel_Tool.add(jToolBar, BorderLayout.CENTER);

		jPanel_Body.setLayout(bdrL_Body);

		fL_Head.setAlignment(FlowLayout.LEFT);
		jPanel_Head.setLayout(fL_Head);
		jPanel_Head.setBorder(BorderFactory.createEtchedBorder());

		jL_Code.setFont(Tahoma11);
		jL_Code.setText("Agent Code :");
		jTF_Code.setFont(Tahoma11);
		jTF_Code.setPreferredSize(new Dimension(100, 20));
		jTF_Code.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_Code.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				get_Code();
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
		jPanel_Head.add(jNewRecord);

		jPanel_Detail.setBorder(BorderFactory.createEtchedBorder());
		jPanel_Detail.setLayout(xYL_Detail);

		jL_Group.setLabelFor(jcb_Group);
		jL_Group.setFont(Tahoma11);
		jL_Group.setText("Group :");
		jcb_Group.setFont(Tahoma11);
		jcb_Group.setColumnName("AG_GROUP");
		jcb_Group.setDataSet(agentFile);

		jL_Name.setFont(Tahoma11);
		jL_Name.setLabelFor(jdb_Name);
		jL_Name.setText("Name :");
		jdb_Name.setFont(Tahoma11);
		jdb_Name.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_Name.setColumnName("AG_NAME");
		jdb_Name.setDataSet(agentFile);

		jL_Address.setFont(Tahoma11);
		jL_Address.setLabelFor(jsp_Address);
		jL_Address.setText("Address :");
		jsp_Address.setBorder(BorderFactory.createLoweredBevelBorder());
		jsp_Address.setAutoscrolls(false);
		jdb_Address.setFont(Tahoma11);
		jdb_Address.setEnableFileSaving(false);
		jdb_Address.setEnableFileLoading(false);
		jdb_Address.setEnableUndoRedo(false);
		jdb_Address.setEnablePopupMenu(false);
		jdb_Address.setTabSize(4);
		jdb_Address.setLineWrap(false);
		jdb_Address.setBorder(null);
		jdb_Address.setColumnName("AG_ADDR");
		jdb_Address.setDataSet(agentFile);
		jsp_Address.getViewport().add(jdb_Address);

		jL_TIN.setFont(Tahoma11);
		jL_TIN.setLabelFor(jdb_TIN);
		jL_TIN.setText("TIN :");
		jdb_TIN.setFont(Tahoma11);
		jdb_TIN.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_TIN.setDataSet(agentFile);
		jdb_TIN.setColumnName("AG_TIN");

		jL_Level.setFont(Tahoma11);
		jL_Level.setLabelFor(jcb_Level);
		jL_Level.setText("Level :");
		jcb_Level.setFont(Tahoma11);
		jcb_Level.setDataSet(agentFile);
		jcb_Level.setColumnName("AG_LEVEL");

		jL_Parent.setFont(Tahoma11);
		jL_Parent.setLabelFor(jdb_Parent);
		jL_Parent.setText("Parent :");
		jdb_Parent.setFont(Tahoma11);
		jdb_Parent.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_Parent.setColumnName("AG_PARENT");
		jdb_Parent.setDataSet(agentFile);
		jdb_Parent.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				get_Parent();
			}
		});
		jdb_Parent.addKeyListener(new KeyAdapter()
		{
			public void keyPressed(KeyEvent e)
			{
				jdb_Parent_keyPressed(e);
			}
		});

		jdbL_Parent.setFont(Tahoma11);
		jdbL_Parent.setColumnName("AG_NAME");
		jdbL_Parent.setDataSet(ParentFile);

		jL_Status.setFont(Tahoma11);
		jL_Status.setText("Status :");
		jcb_Status.setFont(Tahoma11);
		jcb_Status.setColumnName("AG_STATUS");
		jcb_Status.setDataSet(agentFile);

		jL_StatusDate.setFont(Tahoma11);
		jL_StatusDate.setText("Status Date :");
		jdb_StatusDate.setFont(Tahoma11);
		jdb_StatusDate.setBorder(BorderFactory.createLoweredBevelBorder());
		jdb_StatusDate.setColumnName("AG_DSTAT");
		jdb_StatusDate.setDataSet(agentFile);

		jPanel_Detail.add(jL_Group,		new XYConstraints(35, 7, -1, -1));
		jPanel_Detail.add(jcb_Group,	new XYConstraints(75, 4, 264, 20));
		jPanel_Detail.add(jdb_Name,		new XYConstraints(75, 27, 264, 20));
		jPanel_Detail.add(jsp_Address,	new XYConstraints(75, 51, 264, 51));
		jPanel_Detail.add(jdb_TIN,		new XYConstraints(75, 106, 184, 20));
		jPanel_Detail.add(jcb_Level,	new XYConstraints(75, 130, 184, 20));
		jPanel_Detail.add(jdb_Parent,	new XYConstraints(75, 153, 94, 20));
		jPanel_Detail.add(jInq_Parent,	new XYConstraints(172, 153, 20, 20));
		jPanel_Detail.add(jdbL_Parent,	new XYConstraints(201, 153, 248, 20));
		jPanel_Detail.add(jcb_Status,	new XYConstraints(75, 177, 184, 20));
		jPanel_Detail.add(jdb_StatusDate,new XYConstraints(75, 200, 68, 20));


		jPanel_Body.add(jPanel_Head, BorderLayout.NORTH);
		jPanel_Body.add(jPanel_Detail, BorderLayout.CENTER);

		jPanel_Detail.add(jL_Name, new XYConstraints(37, 30, -1, -1));
		jPanel_Detail.add(jL_Address, new XYConstraints(25, 51, -1, -1));
		jPanel_Detail.add(jL_TIN, new XYConstraints(47, 109, -1, -1));
		jPanel_Detail.add(jL_Level, new XYConstraints(39, 132, -1, -1));
		jPanel_Detail.add(jL_Parent, new XYConstraints(32, 156, -1, -1));
		jPanel_Detail.add(jL_Status, new XYConstraints(33, 180, -1, -1));
		jPanel_Detail.add(jL_StatusDate, new XYConstraints(7, 203, -1, -1));

		add(jPanel_Tool, BorderLayout.NORTH);
		add(jPanel_Body, BorderLayout.CENTER);
	}

	private void get_Code()
	{
		if (jTF_Code.getText().length() != 0)
		{
			try
			{
				agentFile_Provider.setProvideParams(0, jTF_Code.getText().trim());
				agentFile_Resolver.setResolveParams(0, jTF_Code.getText().trim());
				agentFile.refresh();
				if (!agentFile.inBounds())
				{
					jNewRecord.setVisible(true);
					agentFile.last();
					agentFile.insertRow(false);
				}
				else
					get_Parent();

				jInq_Parent.setEnabled(true);

				jMenuBar.jEdit_Reset.setEnabled(true);
				jMenuBar.jEdit_Delete.setEnabled(true);

				jToolBar.tbReset.setEnabled(true);
				jToolBar.tbDelete.setEnabled(true);

				jMenuBar.jFile_Save.setEnabled(false);
				jToolBar.tbSave.setEnabled(false);
				jTF_Code.setEnabled(false);
				jInq_Code.setEnabled(false);
				Functions.enablePanel(jPanel_Detail);
				jcb_Group.requestFocus();
			}
			catch (DataSetException ex)
			{
				Functions.ErrorMessage(ex.getMessage());
			}
		}
	}

	private void get_Parent()
	{
		if (In_Inquire)
			return;

		if (jdb_Parent.getText().length() != 0)
		{
			try
			{
				ParentFile_Provider.setProvideParams(0, jdb_Parent.getText().trim());
				ParentFile.refresh();
			}
			catch (DataSetException ex)
			{
				Functions.ErrorMessage(ex.getMessage());
			}
		}
	}

	private void Inq_Code()
	{
		In_Inquire = true;
		QueryDialog QFrame = new QueryDialog();
		QFrame.setCaption("Search Agent Code");
		QFrame.setQueryFile("AgentMaster");
		QFrame.setReturnField("AG_CODE");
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
		In_Inquire = false;
	}

	private void Inq_Parent()
	{
		In_Inquire = true;
		QueryDialog QFrame = new QueryDialog();
		QFrame.setCaption("Search Parent Code");
		QFrame.setQueryFile("AgentParent");
		QFrame.setReturnField("AG_CODE");
		if (QFrame.ExecuteQuery())
		{
			QFrame.show();
			if(QFrame.modalResult)
			{
				jdb_Parent.requestFocus();
				jdb_Parent.setText(QFrame.getReturnValue());
			}
		}
		QFrame.dispose();
		In_Inquire = false;
	}

	private void jTF_Code_keyPressed(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_F2)
			Inq_Code();
	}

	private void jdb_Parent_keyPressed(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_F2)
			Inq_Parent();
	}

	private void CheckandSave()
	{
		agentFile.post();
		agentFile.saveChanges();
		setSave(false);
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		CheckandSave();
		jEdit_Reset_actionPerformed(e);
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repAgentMaster");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Delete_actionPerformed(ActionEvent e)
	{
		if (Functions.ConfirmMessage(getTitle(), "Delete this Record?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
		{
			agentFile.deleteRow();
			CheckandSave();
			jEdit_Reset_actionPerformed(e);
		}
	}

	private void jEdit_Reset_actionPerformed(ActionEvent e)
	{
		jNewRecord.setVisible(false);

		ParentFile.empty();
		agentFile.empty();

		jToolBar.tbDelete.setEnabled(false);
		jToolBar.tbReset.setEnabled(false);

		jMenuBar.jEdit_Delete.setEnabled(false);
		jMenuBar.jEdit_Reset.setEnabled(false);

		jInq_Parent.setEnabled(false);

		jInq_Code.setEnabled(true);
		jTF_Code.setEnabled(true);

		Functions.disablePanel(jPanel_Detail);
		setSave(false);
		jTF_Code.setText(null);
		jTF_Code.requestFocus();
	}

	private void agentFile_updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void agentFile_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void agentFile_NewRecord(ReadWriteRow newRow)
	{
		newRow.setString("AG_CODE", jTF_Code.getText().trim());
	}

	private void agentFile_adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
	{
		agentFile_NewRecord(newRow);
	}

	private void agentFile_updating(DataSet dataSet, ReadWriteRow newRow, ReadRow oldRow) throws Exception
	{
		agentFile_NewRecord(newRow);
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

	private void setSave(boolean sw)
	{
		jMenuBar.jFile_Save.setEnabled(sw);
		jToolBar.tbSave.setEnabled(sw);
	}
}
