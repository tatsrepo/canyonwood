//-- Ok --//
package mics.Default;

import java.awt.*;
import java.awt.event.*;
import java.util.*;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.tree.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jb.util.*;
import com.borland.jbcl.layout.*;
import datafiles.*;
import micsClient.*;
import tools.*;
import mics.*;
import java.awt.Font;
import java.awt.Dimension;

public class UserProfile_Panel extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main				= new BorderLayout();

	static Font				Tahoma11				= new Font("Tahoma", 0, 11);
	DBDisposeMonitor		dBDisposeMonitor		= new DBDisposeMonitor();

// User Profile (UserProfile)
	private UserFile		userProfile				= new UserFile();
	private ClientProvider	userProfile_Provider;
	private ClientResolver	userProfile_Resolver;

// User Access (UserAccess)
	private UserAccess		userAccess				= new UserAccess();
	private ClientProvider	userAccess_Provider;
	private ClientResolver	userAccess_Resolver;

// User Reports (UserReports)
	private UserReports		userReports				= new UserReports();
	private ClientProvider	userReports_Provider;
	private ClientResolver	userReports_Resolver;

// User Consolidated Task (UserTask)
	private UserTask		userTask				= new UserTask();
	private ClientProvider	userTask_Provider;
	private ClientResolver	userTask_Resolver;

// Menu Library (ResourceFile)
	private MenuLib			menuLib					= new MenuLib();
	private ClientProvider	menuLib_Provider;

// Report Library (ReportFile)
	private ReportFile		ReportLib				= new ReportFile();
	private ClientProvider	ReportLib_Provider;

// Level Codes (CodeFile)
	private SelectFile		QCodeFile				= new SelectFile();
	private ClientProvider	QCodeFile_Provider;

	private MicsToolBar		jToolBar;

	private JSplitPane		jSplitPane				= new JSplitPane();
	private TableScrollPane	tableScrollPane			= new TableScrollPane();
	private JdbTable		jdbTable				= new JdbTable();

	private JTabbedPane		jTabbedPane				= new JTabbedPane();

	private JPanel			jModulePanel			= new JPanel();
	private BorderLayout	brdL_Module				= new BorderLayout();
	private JScrollPane		jSP_Menu				= new JScrollPane();
	private JPanel			jReportPanel			= new JPanel();
	private BorderLayout	brdL_Report				= new BorderLayout();
	private JScrollPane		jSP_Report				= new JScrollPane();

	private JTree			jTreeMenu;
	private JTree			jTreeReport;
	private JTree			jTreeTask;

	private DefaultMutableTreeNode rootTreeMenu		= new DefaultMutableTreeNode("");
	private DefaultMutableTreeNode rootTreeReport	= new DefaultMutableTreeNode("");
	private DefaultMutableTreeNode rootTreeTask		= new DefaultMutableTreeNode("");

	private ImageIcon		IconMenuRequired		= new ImageIcon(getClass().getResource("/mics/resources/toolbars/required.gif"));
	private ImageIcon		IconMenuChecked			= new ImageIcon(getClass().getResource("/mics/resources/toolbars/checked.gif"));
	private ImageIcon		IconMenuUnchecked		= new ImageIcon(getClass().getResource("/mics/resources/toolbars/unchecked.gif"));

	private Column			param_Access			= new Column();
	private Column			param_Reports			= new Column();
	private Column			param_Task				= new Column();

	private JPanel			jPanel_Task				= new JPanel();
	private JSplitPane		jSP_Task				= new JSplitPane();
	private BorderLayout	bdrL_Task				= new BorderLayout();
	private JScrollPane		jSPane_Task				= new JScrollPane();
	private JPanel			jPanel_Assigned			= new JPanel();
	private BorderLayout	bdrL_Assigned			= new BorderLayout();
	private JPanel			jPanel_UpDn				= new JPanel();
	private TableScrollPane	jSP_Assigned			= new TableScrollPane();
	private VerticalFlowLayout vL_UpDn				= new VerticalFlowLayout();
	private JButton			jbtn_MoveDn				= new JButton();
	private JButton			jbtn_MoveUp				= new JButton();
	private JdbTable		jdbTable_Task			= new JdbTable();

	public UserProfile_Panel(Boolean istask, TaskInFrame frame)
	{
		setTitle("User Profile");
		callerFrame = frame;
		isTask		= istask.booleanValue();
		try
		{
			jbInit();
			expandTree(jTreeMenu);
			jTreeMenu.repaint();
			expandTree(jTreeReport);
			jTreeReport.repaint();
			expandTree(jTreeTask);
			jTreeTask.repaint();
		}
		catch(Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void jbInit() throws Exception
	{
		jMenuBar = new MicsMenuBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_TABDELETE);
		jToolBar = new MicsToolBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_TABDELETE);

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
		param_Access.setColumnName("key_id");
		param_Access.setDataType(Variant.STRING);

		param_Reports.setColumnName("key_id");
		param_Reports.setDataType(Variant.STRING);

		param_Task.setColumnName("key_id");
		param_Task.setDataType(Variant.STRING);

// Menu Library
		menuLib_Provider = new ClientProvider("select PROG_MOD, PROG_LEVEL, PROG_INDEX, PROG_MENU, PROG_REQ, PROG_TASK, PROG_WIDTH, PROG_HEIGHT, PROG_PANELS from ResourceFile order by PROG_NUM");
		menuLib.setProvider(menuLib_Provider);

// CodeFile
		QCodeFile.P_DESC.setWidth(16);
		QCodeFile.setColumns(new Column[] {QCodeFile.P_SELE, QCodeFile.P_DESC});
		QCodeFile_Provider = new ClientProvider("select P_SELE, rTrim(P_DESC) as P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbSecurity"));
		QCodeFile.setProvider(QCodeFile_Provider);
		QCodeFile.open();

// User Access
		userAccess.setColumns(new Column[] {userAccess.KEY_ID, userAccess.KEY_MODULE});
		userAccess.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				User_dataChanged(e);
			}
		});
		userAccess_Provider = new ClientProvider("select KEY_ID, KEY_MODULE from UserAccess where KEY_ID = :key_id", new Column[] {param_Access});
		userAccess.setProvider(userAccess_Provider);
		userAccess_Resolver = new ClientResolver(userAccess_Provider.getSQLQuery(), new Column[] {param_Access}, new String[] {"KEY_ID", "KEY_MODULE"});
		userAccess.setResolver(userAccess_Resolver);

// User Reports
		userReports.setColumns(new Column[] {userReports.KEY_ID, userReports.KEY_MODULE});
		userReports.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				User_dataChanged(e);
			}
		});
		userReports_Provider = new ClientProvider("select KEY_ID, KEY_MODULE from UserReports where KEY_ID = :key_id", new Column[] {param_Reports});
		userReports.setProvider(userReports_Provider);
		userReports_Resolver = new ClientResolver(userReports_Provider.getSQLQuery(), new Column[] {param_Reports}, new String[] {"KEY_ID", "KEY_MODULE"});
		userReports.setResolver(userReports_Resolver);

// User Task
		userTask.KEY_ID.setVisible(TriStateProperty.FALSE);
		userTask.KEY_SEQ.setVisible(TriStateProperty.FALSE);
		userTask.KEY_MODULE.setVisible(TriStateProperty.FALSE);
		userTask.KEY_TITLE.setWidth(25);
		userTask.KEY_WIDTH.setWidth(7);
		userTask.KEY_HEIGHT.setWidth(7);
		userTask.KEY_PANELS.setVisible(TriStateProperty.FALSE);
		userTask.setColumns(new Column[] {userTask.KEY_ID, userTask.KEY_SEQ, userTask.KEY_MODULE, userTask.KEY_TITLE, userTask.KEY_WIDTH, userTask.KEY_HEIGHT, userTask.KEY_PANELS});
		userTask.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				User_dataChanged(e);
			}
		});
		userTask_Provider = new ClientProvider("select KEY_ID, KEY_SEQ, KEY_MODULE, KEY_TITLE, KEY_WIDTH, KEY_HEIGHT, KEY_PANELS from UserTasks where KEY_ID = :key_id order by KEY_SEQ", new Column[] {param_Task});
		userTask.setProvider(userTask_Provider);
		userTask_Resolver = new ClientResolver(userTask_Provider.getSQLQuery(), new Column[] {param_Task}, new String[] {"KEY_ID", "KEY_SEQ", "KEY_MODULE"});
		userTask.setResolver(userTask_Resolver);

// UserProfile
		userProfile.USER_ID.setWidth(15);
		userProfile.USER_LEVEL.setWidth(16);
		userProfile.USER_LEVEL.setPickList(new PickListDescriptor(QCodeFile, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"USER_LEVEL"}, "P_DESC", false));
		userProfile.USER_NAME.setWidth(25);
		userProfile.USER_DEPT.setWidth(12);
		userProfile.USER_COMP.setWidth(12);
		userProfile.setSort(new SortDescriptor("", new String[] {"USER_ID"}, new boolean[] {false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED));
		userProfile.addNavigationListener(new NavigationListener()
		{
			public void navigated(NavigationEvent navigationEvent)
			{
				userProfile_navigated(navigationEvent);
			}
		});
		userProfile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				UserProfile_dataChanged(e);
			}
		});

		userProfile.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				UserProfile_updateError(dataSet, row, ex, response);
			}
		});
		userProfile_Provider = new ClientProvider("select USER_ID, USER_LEVEL, USER_NAME, USER_DEPT, USER_COMP from UserProfile");
		userProfile.setProvider(userProfile_Provider);
		userProfile_Resolver = new ClientResolver(userProfile_Provider.getSQLQuery(), new String[] {"USER_ID"});
		userProfile.setResolver(userProfile_Resolver);
		userProfile.open();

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
		if (!isTask)
			jToolBar.setAction(jToolBar.tbClose,	jMenuBar.jFile_Close,		true);

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print,		true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save,		false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add, 		true);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete,	true);

// Menu Tree
		SetMenuTree();
		jTreeMenu.setRootVisible(false);
		jTreeMenu.setToggleClickCount(1);
		jTreeMenu.addMouseListener(new MouseAdapter()
		{
			public void mouseClicked(MouseEvent e)
			{
				jTreeMenu_mouseClicked(e);
			}
		});
		jTreeMenu.setCellRenderer(new myRenderer());
		jTreeMenu.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
		jTreeMenu.setFont(Tahoma11);
		setModuleAccess();

// Report Tree
		SetReportTree();
		jTreeReport.setRootVisible(false);
		jTreeReport.setToggleClickCount(1);
		jTreeReport.addMouseListener(new MouseAdapter()
		{
			public void mouseClicked(MouseEvent e)
			{
				jTreeReport_mouseClicked(e);
			}
		});
		jTreeReport.setCellRenderer(new myRenderer());
		jTreeReport.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
		jTreeReport.setFont(Tahoma11);
		setReportAccess();

// Task Tree
		SetTaskTree();
		jTreeTask.setRootVisible(false);
		jTreeTask.setToggleClickCount(1);
		jTreeTask.addMouseListener(new MouseAdapter()
		{
			public void mouseClicked(MouseEvent e)
			{
				jTreeTask_mouseClicked(e);
			}
		});
		jTreeTask.setCellRenderer(new taskRenderer());
		jTreeTask.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
		jTreeTask.setFont(Tahoma11);
		setTaskAccess();

// Components
		jdbTable.setFont(Tahoma11);
		jdbTable.setDataSet(userProfile);
		jPanel_Task.setLayout(bdrL_Task);
		jSP_Task.setLeftComponent(jSP_Menu);
		jPanel_Assigned.setLayout(bdrL_Assigned);
		jPanel_UpDn.setLayout(vL_UpDn);
		vL_UpDn.setAlignment(VerticalFlowLayout.MIDDLE);
		vL_UpDn.setVgap(15);
		vL_UpDn.setHorizontalFill(false);
		jbtn_MoveDn.setFont(Tahoma11);
		jbtn_MoveDn.setPreferredSize(new Dimension(95, 25));
		jbtn_MoveDn.setText("Move Down");
		jbtn_MoveDn.setBorder(BorderFactory.createRaisedBevelBorder());
		jbtn_MoveDn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent actionEvent)
			{
				jbtn_MoveDn_actionPerformed(actionEvent);
			}
		});
		jbtn_MoveUp.setFont(Tahoma11);
		jbtn_MoveUp.setPreferredSize(new Dimension(95, 25));
		jbtn_MoveUp.setText("Move Up");
		jbtn_MoveUp.setBorder(BorderFactory.createRaisedBevelBorder());
		jbtn_MoveUp.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent actionEvent)
			{
				jbtn_MoveUp_actionPerformed(actionEvent);
			}
		});
		jPanel_UpDn.setBorder(BorderFactory.createEtchedBorder());
		jdbTable_Task.setFont(Tahoma11);
		jdbTable_Task.setDataSet(userTask);
		tableScrollPane.getViewport().add(jdbTable);

		jTabbedPane.setFont(Tahoma11);
		jTabbedPane.add(jModulePanel, "Module Access");
		jModulePanel.setLayout(brdL_Module);
		jModulePanel.add(jSP_Menu, BorderLayout.CENTER);
		jSP_Menu.getViewport().add(jTreeMenu);

		jTabbedPane.add(jReportPanel, "Report Access");
		jReportPanel.setLayout(brdL_Report);
		jReportPanel.add(jSP_Report, BorderLayout.CENTER);
		jSP_Report.getViewport().add(jTreeReport);

		jSplitPane.setOrientation(JSplitPane.VERTICAL_SPLIT);
		jSplitPane.setTopComponent(tableScrollPane);
		jSplitPane.add(tableScrollPane, JSplitPane.TOP);
		jSplitPane.add(jTabbedPane, JSplitPane.BOTTOM);
		jSplitPane.setLastDividerLocation(115);
		jSplitPane.setDividerSize(3);

		add(jToolBar,  BorderLayout.NORTH);
		add(jSplitPane, BorderLayout.CENTER);
		jTabbedPane.add(jPanel_Task, "Consolidated Task");
		jPanel_Task.add(jSP_Task, BorderLayout.CENTER);
		jSP_Task.add(jSPane_Task, JSplitPane.TOP);
		jSPane_Task.getViewport().add(jTreeTask);
		jSP_Task.add(jPanel_Assigned, JSplitPane.RIGHT);
		jPanel_Assigned.add(jSP_Assigned, BorderLayout.CENTER);
		jPanel_Assigned.add(jPanel_UpDn, BorderLayout.WEST);
		jPanel_UpDn.add(jbtn_MoveUp);
		jPanel_UpDn.add(jbtn_MoveDn);
		jSP_Assigned.getViewport().add(jdbTable_Task);
		jSplitPane.setDividerLocation(105);
		jSP_Task.setDividerLocation(200);
	}

// Menu Tree
	private void SetMenuTree()
	{
		int level;
		DefaultMutableTreeNode kids = null;

		menuLib.refresh();
		menuLib.first();
		while(menuLib.inBounds())
		{
			level = menuLib.getInt("PROG_LEVEL");
			kids = new DefaultMutableTreeNode
			(
				new ModuleInfo
				(
					menuLib.getString("PROG_MENU"),
					menuLib.getShort("PROG_REQ"),
					menuLib.getString("PROG_MOD"),
					menuLib.getRow(),
					menuLib.getShort("PROG_TASK"),
					menuLib.getInt("PROG_WIDTH"),
					menuLib.getInt("PROG_HEIGHT"),
					menuLib.getInt("PROG_PANELS")
				)
			);
			menuLib.next();
			if (menuLib.getInt("PROG_LEVEL") > level)
				RecurseMenuTree(menuLib.getInt("PROG_LEVEL"), kids) ;

			rootTreeMenu.add(kids);
		}
		jTreeMenu = new JTree(rootTreeMenu);
	}

	private void RecurseMenuTree(int plevel, DefaultMutableTreeNode parent)
	{
		DefaultMutableTreeNode child = null;

		while(plevel == menuLib.getInt("PROG_LEVEL") && menuLib.inBounds())
		{
			child = new DefaultMutableTreeNode
			(
				 new ModuleInfo
				 (
					 menuLib.getString("PROG_MENU"),
					 menuLib.getShort("PROG_REQ"),
					 menuLib.getString("PROG_MOD"),
					 menuLib.getRow(),
					 menuLib.getShort("PROG_TASK"),
					 menuLib.getInt("PROG_WIDTH"),
					 menuLib.getInt("PROG_HEIGHT"),
					menuLib.getInt("PROG_PANELS")
				 )
			);
			menuLib.next();
			if (menuLib.getInt("PROG_LEVEL") > plevel)
				RecurseMenuTree(menuLib.getInt("PROG_LEVEL"), child);

			parent.add(child);
		}
	}

	public void jTreeMenu_mouseClicked(MouseEvent e)
	{
		if (e.getClickCount() > 1)
		{
			DefaultMutableTreeNode node = (DefaultMutableTreeNode) jTreeMenu.getLastSelectedPathComponent();
			if (node != null)
			{
				Object nodeInfo = node.getUserObject();
				if (node.isLeaf())
				{
					if (nodeInfo instanceof ModuleInfo)
					{
						DataRow	locateRow = new DataRow(userAccess, new String[] {"KEY_MODULE"});
						ModuleInfo mAss = (ModuleInfo) nodeInfo;
						if (mAss.required)
							return;
						if (mAss.assigned)
						{
							locateRow.setString("KEY_MODULE", mAss.modName);
							while (userAccess.locate(locateRow, Locate.FIRST))
								userAccess.deleteRow();
						}
						else
						{
							userAccess.last();
							userAccess.insertRow(false);
							userAccess.setString("KEY_ID", userProfile.getString("USER_ID"));
							userAccess.setString("KEY_MODULE", mAss.modName);
							userAccess.post();
							getMenuParent(mAss.recPos);
						}
						mAss.assigned = !mAss.assigned;
						jTreeMenu.repaint();
					}
				}
			}
		}
	}

	private void setModuleAccess()
	{
		openUserAccess();

		DataRow	locateRow = new DataRow(userAccess, new String[] {"KEY_MODULE"});
		Enumeration ModuleTree = rootTreeMenu.postorderEnumeration();
		while (ModuleTree.hasMoreElements())
		{
			DefaultMutableTreeNode tn = (DefaultMutableTreeNode) ModuleTree.nextElement();
			if (tn.getUserObject() instanceof ModuleInfo)
			{
				ModuleInfo mInfo = (ModuleInfo) tn.getUserObject();
				locateRow.setString("KEY_MODULE", mInfo.modName);
				mInfo.assigned = false;
				if (!mInfo.required)
					mInfo.assigned = userAccess.locate(locateRow, Locate.FIRST);
			}
		}
	}

	private void openUserAccess()
	{
		if (userAccess.isOpen())
		{
			if (userAccess.changesPending())
				userAccess.saveChanges();
		}
		try
		{
			userAccess_Provider.setProvideParams(0, userProfile.getString("USER_ID").trim());
			userAccess_Resolver.setResolveParams(0, userProfile.getString("USER_ID").trim());
			userAccess.refresh();
		}
		catch (Exception ex)
		{}
	}

	private void getMenuParent(int recpos)
	{
		menuLib.goToRow(recpos);
		int progIndex = menuLib.getInt("PROG_INDEX");

		while (menuLib.inBounds() && (progIndex == menuLib.getInt("PROG_INDEX")))
		{
			int lev = menuLib.getInt("PROG_LEVEL");
			while (menuLib.inBounds() && (progIndex == menuLib.getInt("PROG_INDEX")) && (lev == menuLib.getInt("PROG_LEVEL")))
				menuLib.prior();

			if (progIndex == menuLib.getInt("PROG_INDEX"))
			{
				DataRow	locateRow = new DataRow(userAccess, new String[] {"KEY_MODULE"});
				locateRow.setString("KEY_MODULE", menuLib.getString("PROG_MOD"));
				if (!userAccess.locate(locateRow, Locate.FIRST))
				{
					userAccess.last();
					userAccess.insertRow(false);
					userAccess.setString("KEY_ID", userProfile.getString("USER_ID"));
					userAccess.setString("KEY_MODULE", menuLib.getString("PROG_MOD"));
					userAccess.post();
				}
			}
			lev = menuLib.getInt("PROG_LEVEL");
		}
	}

// Report Tree
	private void SetReportTree()
	{
		String reportModule;

		DefaultMutableTreeNode parent	= null;
		DefaultMutableTreeNode child	= null;

		ReportLib_Provider = new ClientProvider("select REP_MODULE, REP_DESC, REP_NAME from ReportFile order by REP_MODULE, REP_SEQ", null);
		ReportLib.setProvider(ReportLib_Provider);
		ReportLib.open();

		while(ReportLib.inBounds())
		{
			reportModule = ReportLib.getString("REP_MODULE").trim();
			parent = new DefaultMutableTreeNode(new ModuleInfo(reportModule, 0, "", 0, 0, 0, 0, 0));
			while(ReportLib.getString("REP_MODULE").trim().compareTo(reportModule) == 0 && ReportLib.inBounds())
			{
				child = new DefaultMutableTreeNode(new ModuleInfo(ReportLib.getString("REP_NAME").trim(), 0, ReportLib.getString("REP_NAME").trim(), 0, 0, 0, 0, 0));
				parent.add(child);
				ReportLib.next();
			}
			rootTreeReport.add(parent);
		}
		jTreeReport = new JTree(rootTreeReport);
	}

	public void jTreeReport_mouseClicked(MouseEvent e)
	{
		if (e.getClickCount() > 1)
		{
			DefaultMutableTreeNode node = (DefaultMutableTreeNode) jTreeReport.getLastSelectedPathComponent();
			if (node != null)
			{
				Object nodeInfo = node.getUserObject();
				if (node.isLeaf())
				{
					if (nodeInfo instanceof ModuleInfo)
					{
						DataRow	locateRow	= new DataRow(userReports, new String[] {"KEY_MODULE"});
						ModuleInfo mAss = (ModuleInfo) nodeInfo;
						if (mAss.assigned)
						{
							locateRow.setString("KEY_MODULE", mAss.modName);
							while (userReports.locate(locateRow, Locate.FIRST))
								userReports.deleteRow();
						}
						else
						{
							userReports.last();
							userReports.insertRow(false);
							userReports.setString("KEY_ID", userProfile.getString("USER_ID"));
							userReports.setString("KEY_MODULE", mAss.modName);
							userReports.post();
						}
						mAss.assigned = !mAss.assigned;
						jTreeReport.repaint();
					}
				}
			}
		}
	}

	private void setReportAccess()
	{
		openReportAccess();

		DataRow	locateRow	= new DataRow(userReports, new String[] {"KEY_MODULE"});
		Enumeration ReportTree = rootTreeReport.postorderEnumeration();
		while (ReportTree.hasMoreElements())
		{
			DefaultMutableTreeNode tn = (DefaultMutableTreeNode) ReportTree.nextElement();
			if (tn.getUserObject() instanceof ModuleInfo)
			{
				ModuleInfo mInfo = (ModuleInfo) tn.getUserObject();
				locateRow.setString("KEY_MODULE", mInfo.modName);
				mInfo.assigned = false;
				if (!mInfo.required)
					mInfo.assigned = userReports.locate(locateRow, Locate.FIRST);
			}
		}
	}

	private void openReportAccess()
	{
		if (userReports.isOpen())
		{
			if (userReports.changesPending())
				userReports.saveChanges();
		}
		try
		{
			userReports_Provider.setProvideParams(0, userProfile.getString("USER_ID").trim());
			userReports_Resolver.setResolveParams(0, userProfile.getString("USER_ID").trim());
			userReports.refresh();
		}
		catch (Exception ex)
		{}
	}

// Task Tree
	private void SetTaskTree()
	{
		int level;
		DefaultMutableTreeNode kids = null;

		menuLib.refresh();
		menuLib.first();
		while(menuLib.inBounds())
		{
			level = menuLib.getInt("PROG_LEVEL");
			kids = new DefaultMutableTreeNode
			(
				new ModuleInfo
				(
					menuLib.getString("PROG_MENU"),
					menuLib.getShort("PROG_REQ"),
					menuLib.getString("PROG_MOD"),
					menuLib.getRow(),
					menuLib.getShort("PROG_TASK"),
					menuLib.getInt("PROG_WIDTH"),
					menuLib.getInt("PROG_HEIGHT"),
					menuLib.getInt("PROG_PANELS")
				)
			);
			menuLib.next();
			if (menuLib.getInt("PROG_LEVEL") > level)
				RecurseTaskTree(menuLib.getInt("PROG_LEVEL"), kids) ;

			rootTreeTask.add(kids);
		}
		jTreeTask = new JTree(rootTreeTask);
	}

	private void RecurseTaskTree(int plevel, DefaultMutableTreeNode parent)
	{
		DefaultMutableTreeNode child = null;

		while(plevel == menuLib.getInt("PROG_LEVEL") && menuLib.inBounds())
		{
			child = new DefaultMutableTreeNode
			(
				 new ModuleInfo
				 (
					menuLib.getString("PROG_MENU"),
					menuLib.getShort("PROG_REQ"),
					menuLib.getString("PROG_MOD"),
					menuLib.getRow(),
					menuLib.getShort("PROG_TASK"),
					menuLib.getInt("PROG_WIDTH"),
					menuLib.getInt("PROG_HEIGHT"),
					menuLib.getInt("PROG_PANELS")
				 )
			);
			menuLib.next();
			if (menuLib.getInt("PROG_LEVEL") > plevel)
				RecurseMenuTree(menuLib.getInt("PROG_LEVEL"), child);

			parent.add(child);
		}
	}

	public void jTreeTask_mouseClicked(MouseEvent e)
	{
		if (e.getClickCount() > 1)
		{
			DefaultMutableTreeNode node = (DefaultMutableTreeNode) jTreeTask.getLastSelectedPathComponent();
			if (node != null)
			{
				Object nodeInfo = node.getUserObject();
				if (node.isLeaf())
				{
					if (nodeInfo instanceof ModuleInfo)
					{
						DataRow	locateRow	= new DataRow(userTask, new String[] {"KEY_MODULE"});
						ModuleInfo mAss = (ModuleInfo) nodeInfo;
						if (mAss.required)
							return;

						if (!mAss.taskAble)
							return;

						if (mAss.assigned)
						{
							locateRow.setString("KEY_MODULE", mAss.modName);
							while (userTask.locate(locateRow, Locate.FIRST))
								userTask.deleteRow();
						}
						else
						{
							userTask.last();
							int row = 0;
							if (userTask.inBounds())
								row = userTask.getInt("KEY_SEQ");

							userTask.insertRow(false);
							userTask.setString("KEY_ID", userProfile.getString("USER_ID"));
							userTask.setInt("KEY_SEQ", ++row);
							userTask.setString("KEY_MODULE", mAss.modName);
							userTask.setString("KEY_TITLE", mAss.progName);
							userTask.setInt("KEY_WIDTH", mAss.conWidth);
							userTask.setInt("KEY_HEIGHT", mAss.conHeight);
							userTask.setInt("KEY_PANELS", mAss.conPanels);
							userTask.post();
						}
						mAss.assigned = !mAss.assigned;
						jTreeTask.repaint();
					}
				}
			}
		}
	}

	private void setTaskAccess()
	{
		openTaskAccess();
		DataRow	locateRow = new DataRow(userTask, new String[] {"KEY_MODULE"});
		Enumeration TaskTree = rootTreeTask.postorderEnumeration();
		while (TaskTree.hasMoreElements())
		{
			DefaultMutableTreeNode tn = (DefaultMutableTreeNode) TaskTree.nextElement();
			if (tn.getUserObject() instanceof ModuleInfo)
			{
				ModuleInfo mInfo = (ModuleInfo) tn.getUserObject();
				locateRow.setString("KEY_MODULE", mInfo.modName);
				mInfo.assigned = false;
				if (!mInfo.required)
					mInfo.assigned = userTask.locate(locateRow, Locate.FIRST);
			}
		}
	}

	private void openTaskAccess()
	{
		if (userTask.isOpen())
		{
			if (userTask.changesPending())
				userTask.saveChanges();
		}
		try
		{
			userTask_Provider.setProvideParams(0, userProfile.getString("USER_ID").trim());
			userTask_Resolver.setResolveParams(0, userProfile.getString("USER_ID").trim());
			userTask.refresh();
		}
		catch (Exception ex)
		{}
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		UserProfile_CheckandSave();
		setSave(false);
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repUserProfile");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		userProfile.last();
		userProfile.insertRow(false);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		openUserAccess();
		if (userAccess.inBounds())
			userAccess.deleteAllRows();

		openReportAccess();
		if (userReports.inBounds())
			userReports.deleteAllRows();

		openTaskAccess();
		if (userTask.inBounds())
			userTask.deleteAllRows();

		userProfile.deleteRow();
	}

	private void UserProfile_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void UserProfile_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void UserProfile_CheckandSave()
	{
		if (userAccess.changesPending())
		{
			userAccess.post();
			userAccess.saveChanges();
			userAccess.resetPendingStatus(true);
		}
		if (userReports.changesPending())
		{
			userReports.post();
			userReports.saveChanges();
			userReports.resetPendingStatus(true);
		}
		if (userTask.changesPending())
		{
			userTask.post();
			userTask.first();
			int row = 0;
			while (userTask.inBounds())
			{
				userTask.setInt("KEY_SEQ", ++row);
				userTask.next();
			}
			userTask.saveChanges();

			userTask.resetPendingStatus(true);
		}
		userProfile.post();
		userProfile.saveChanges();
		userProfile.resetPendingStatus(true);
		setSave(false);
	}

	private void this_internalFrameClosing(InternalFrameEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			if (Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
				UserProfile_CheckandSave();
		}
		jMenuBar.jFile_Save.setEnabled(false);
	}

	private void User_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void setSave(boolean sw)
	{
		jToolBar.tbSave.setEnabled(sw);
		jMenuBar.jFile_Save.setEnabled(sw);
	}

	private void userProfile_navigated(NavigationEvent e)
	{
		setModuleAccess();
		jTreeMenu.repaint();

		setReportAccess();
		jTreeReport.repaint();

		setTaskAccess();
		jTreeTask.repaint();
	}

	private void expandTree(JTree jTree)
	{
		for (int i = 0; i < jTree.getRowCount(); i++)
			jTree.expandPath(jTree.getPathForRow(i));
	}

	public void jbtn_MoveUp_actionPerformed(ActionEvent e)
	{
		if (userTask.getRow() == 0)
		   return;

		String key1_id		= userTask.getString("KEY_ID");
		String key1_module	= userTask.getString("KEY_MODULE");
		String key1_title	= userTask.getString("KEY_TITLE");
		int key1_width		= userTask.getInt("KEY_WIDTH");
		int key1_height		= userTask.getInt("KEY_HEIGHT");
		int key1_panels		= userTask.getInt("KEY_PANELS");

		userTask.prior();
		if (userTask.inBounds())
		{
			String key2_id		= userTask.getString("KEY_ID");
			String key2_module	= userTask.getString("KEY_MODULE");
			String key2_title	= userTask.getString("KEY_TITLE");
			int key2_width		= userTask.getInt("KEY_WIDTH");
			int key2_height		= userTask.getInt("KEY_HEIGHT");
			int key2_panels		= userTask.getInt("KEY_PANELS");

			userTask.setString("KEY_ID", key1_id);
			userTask.setString("KEY_MODULE", key1_module);
			userTask.setString("KEY_TITLE", key1_title);
			userTask.setInt("KEY_WIDTH", key1_width);
			userTask.setInt("KEY_HEIGHT", key1_height);
			userTask.setInt("KEY_PANELS", key1_panels);
			userTask.next();
			userTask.setString("KEY_ID", key2_id);
			userTask.setString("KEY_MODULE", key2_module);
			userTask.setString("KEY_TITLE", key2_title);
			userTask.setInt("KEY_WIDTH", key2_width);
			userTask.setInt("KEY_HEIGHT", key2_height);
			userTask.setInt("KEY_PANELS", key2_panels);
			userTask.prior();
		}
	}

	public void jbtn_MoveDn_actionPerformed(ActionEvent e)
	{
		if (userTask.getRow() == userTask.rowCount())
		   return;

		String key1_id		= userTask.getString("KEY_ID");
		String key1_module	= userTask.getString("KEY_MODULE");
		String key1_title	= userTask.getString("KEY_TITLE");
		int key1_width		= userTask.getInt("KEY_WIDTH");
		int key1_height		= userTask.getInt("KEY_HEIGHT");
		int key1_panels		= userTask.getInt("KEY_PANELS");

		userTask.next();
		if (userTask.inBounds())
		{
			String key2_id		= userTask.getString("KEY_ID");
			String key2_module	= userTask.getString("KEY_MODULE");
			String key2_title	= userTask.getString("KEY_TITLE");
			int key2_width		= userTask.getInt("KEY_WIDTH");
			int key2_height		= userTask.getInt("KEY_HEIGHT");
			int key2_panels		= userTask.getInt("KEY_PANELS");

			userTask.setString("KEY_ID", key1_id);
			userTask.setString("KEY_MODULE", key1_module);
			userTask.setString("KEY_TITLE", key1_title);
			userTask.setInt("KEY_WIDTH", key1_width);
			userTask.setInt("KEY_HEIGHT", key1_height);
			userTask.setInt("KEY_PANELS", key1_panels);
			userTask.prior();
			userTask.setString("KEY_ID", key2_id);
			userTask.setString("KEY_MODULE", key2_module);
			userTask.setString("KEY_TITLE", key2_title);
			userTask.setInt("KEY_WIDTH", key2_width);
			userTask.setInt("KEY_HEIGHT", key2_height);
			userTask.setInt("KEY_PANELS", key2_panels);
			userTask.next();
		}
	}
	//-----------------------------------------------------------------------------
	private class taskRenderer extends DefaultTreeCellRenderer
	{
		public taskRenderer()
		{}

		public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel, boolean expanded, boolean leaf, int row, boolean hasFocus)
		{
			super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);

			if (leaf)
			{
				switch (isAssigned(value))
				{
					case 1:
						setIcon(IconMenuRequired);
						break;
					case 2:
						setIcon(IconMenuChecked);
						break;
					case 3:
						setIcon(IconMenuUnchecked);
						break;
				}
			}
			return this;
		}

		protected int isAssigned(Object value)
		{
			DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;
			ModuleInfo nodeInfo = (ModuleInfo) (node.getUserObject());

			if (nodeInfo.required)
				return 1;
			else if (!nodeInfo.taskAble)
				return 1;
			else if (nodeInfo.assigned)
				return 2;

			return 3;
		}
	}
	//-----------------------------------------------------------------------------
	private class myRenderer extends DefaultTreeCellRenderer
	{
		public myRenderer()
		{}

		public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel, boolean expanded, boolean leaf, int row, boolean hasFocus)
		{
			super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);

			if (leaf)
			{
				switch (isAssigned(value))
				{
					case 1:
						setIcon(IconMenuRequired);
						break;
					case 2:
						setIcon(IconMenuChecked);
						break;
					case 3:
						setIcon(IconMenuUnchecked);
						break;
				}
			}
			return this;
		}

		protected int isAssigned(Object value)
		{
			DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;
			ModuleInfo nodeInfo = (ModuleInfo) (node.getUserObject());

			if (nodeInfo.required)
				return 1;
			else if (userProfile.getShort("USER_LEVEL") == 1)
				return 1;
			else if (nodeInfo.assigned)
				return 2;

			return 3;
		}
	}
//-----------------------------------------------------------------------------
	private class ModuleInfo
	{
		public String	progName;
		public boolean	required;
		public boolean	assigned;
		public String	modName;
		public int		recPos;
		public boolean	taskAble;
		public int	 	conWidth;
		public int	 	conHeight;
		public int	 	conPanels;

		public ModuleInfo(String progname, int req, String modname, int recpos, int task, int width, int height, int panels)
		{
			progName	= progname;
			required	= (req != 0);
			assigned	= false;
			modName		= modname;
			recPos		= recpos;
			taskAble	= (task != 0);
			conWidth	= width;
			conHeight	= height;
			conPanels	= panels;
		}

		public String toString()
		{
			return progName;
		}
	}
}
