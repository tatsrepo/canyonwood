package mics.Default;

import java.awt.*;
import java.awt.event.*;
import java.math.*;

import javax.swing.*;
import javax.swing.event.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.dx.text.*;
import com.borland.jb.util.*;
import datafiles.*;
import micsClient.*;
import tools.*;
import mics.*;

public class EditMenu_Panel extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main				= new BorderLayout();

	DBDisposeMonitor		dBDisposeMonitor		= new DBDisposeMonitor();
	static Font				Tahoma11				= new Font("Tahoma", 0, 11);

	private MenuLib			menuLib					= new MenuLib();
	private ClientProvider	menuLib_Provider;
	private ClientResolver	menuLib_Resolver;

	private SelectFile		sepYesNoCode			= new SelectFile();
	private ClientProvider	sepYesNoCode_Provider;

	private SelectFile		reqYesNoCode			= new SelectFile();
	private ClientProvider	reqYesNoCode_Provider;

	private SelectFile		menuType				= new SelectFile();
	private ClientProvider	menuType_Provider;

	private SelectFile		taskYesNoCode			= new SelectFile();
	private ClientProvider	taskYesNoCode_Provider;

	private MicsToolBar		jToolBar;

	private JPanel			jPanel_Menu				= new JPanel();
	private BorderLayout	brdL_Menu				= new BorderLayout();
	private TableScrollPane tSP_Menu				= new TableScrollPane();
	private JdbTable		jdbTable				= new JdbTable();

	private SortDescriptor	progSort;
	private boolean			changed					= false;

	public EditMenu_Panel(Boolean istask, TaskInFrame frame)
	{
		setTitle("Edit Menu");
		callerFrame	= frame;
		isTask		= istask.booleanValue();
		try
		{
			jbInit();
		}
		catch(Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void jbInit() throws Exception
	{
		jMenuBar = new MicsMenuBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE | TBProp.tc_RENUM);
		jToolBar = new MicsToolBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE | TBProp.tc_RENUM);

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

// Task Code (CodeFile)
		taskYesNoCode.P_DESC.setWidth(7);
		taskYesNoCode.setColumns(new Column[] {taskYesNoCode.P_SELE, taskYesNoCode.P_DESC});
		taskYesNoCode_Provider = new ClientProvider("select P_SELE, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbYesNo"));
		taskYesNoCode.setProvider(taskYesNoCode_Provider);
		taskYesNoCode.open();

// Separator Code (CodeFile)
		sepYesNoCode.P_DESC.setWidth(7);
		sepYesNoCode.setColumns(new Column[] {sepYesNoCode.P_SELE, sepYesNoCode.P_DESC});
		sepYesNoCode_Provider = new ClientProvider("select P_SELE, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbYesNo"));
		sepYesNoCode.setProvider(sepYesNoCode_Provider);
		sepYesNoCode.open();

// Required Code (CodeFile)
		reqYesNoCode.P_DESC.setWidth(7);
		reqYesNoCode.setColumns(new Column[] {reqYesNoCode.P_SELE, reqYesNoCode.P_DESC});
		reqYesNoCode_Provider = new ClientProvider("select P_SELE, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbYesNo"));
		reqYesNoCode.setProvider(reqYesNoCode_Provider);
		reqYesNoCode.open();

// Menu Type Code (CodeFile)
		menuType.P_DESC.setWidth(7);
		menuType.setColumns(new Column[] {menuType.P_SELE, menuType.P_DESC});
		menuType_Provider = new ClientProvider("select P_SELE, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbMenuType"));
		menuType.setProvider(menuType_Provider);
		menuType.open();

// Menu Library (ResourceFile)
		menuLib.PROG_NUM.setFont(Tahoma11);
		menuLib.PROG_NUM.setWidth(5);
		menuLib.PROG_CODE.setFont(Tahoma11);
		menuLib.PROG_CODE.setWidth(20);
		menuLib.PROG_NAME.setFont(Tahoma11);
		menuLib.PROG_NAME.setWidth(20);
		menuLib.PROG_INDEX.setFont(Tahoma11);
		menuLib.PROG_INDEX.setWidth(5);
		menuLib.PROG_LEVEL.setFont(Tahoma11);
		menuLib.PROG_LEVEL.setWidth(5);
		menuLib.PROG_TYPE.setFont(Tahoma11);
		menuLib.PROG_TYPE.setAlignment(Alignment.CENTER | Alignment.MIDDLE);
		menuLib.PROG_TYPE.setWidth(5);
		menuLib.PROG_MENU.setFont(Tahoma11);
		menuLib.PROG_MENU.setWidth(20);
		menuLib.PROG_SCUT.setFont(Tahoma11);
		menuLib.PROG_SCUT.setWidth(7);
		menuLib.PROG_MOD.setFont(Tahoma11);
		menuLib.PROG_MOD.setWidth(10);
		menuLib.PROG_PARAM.setFont(Tahoma11);
		menuLib.PROG_PARAM.setWidth(10);
		menuLib.PROG_SEP.setFont(Tahoma11);
		menuLib.PROG_SEP.setAlignment(Alignment.CENTER | Alignment.MIDDLE);
		menuLib.PROG_SEP.setWidth(7);
		menuLib.PROG_REQ.setFont(Tahoma11);
		menuLib.PROG_REQ.setAlignment(Alignment.CENTER | Alignment.MIDDLE);
		menuLib.PROG_REQ.setWidth(7);
		menuLib.PROG_TASK.setFont(Tahoma11);
		menuLib.PROG_TASK.setAlignment(Alignment.CENTER | Alignment.MIDDLE);
		menuLib.PROG_TASK.setWidth(7);
		menuLib.PROG_WIDTH.setFont(Tahoma11);
		menuLib.PROG_WIDTH.setWidth(7);
		menuLib.PROG_HEIGHT.setFont(Tahoma11);
		menuLib.PROG_HEIGHT.setWidth(7);
		menuLib.PROG_PANELS.setFont(Tahoma11);
		menuLib.PROG_PANELS.setWidth(7);


		menuLib.PROG_TYPE.setPickList(new PickListDescriptor(menuType, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"PROG_TYPE"}, "P_DESC", false));
		menuLib.PROG_SEP.setPickList(new PickListDescriptor(sepYesNoCode, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"PROG_SEP"}, "P_DESC", false));
		menuLib.PROG_REQ.setPickList(new PickListDescriptor(reqYesNoCode, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"PROG_REQ"}, "P_DESC", false));
		menuLib.PROG_TASK.setPickList(new PickListDescriptor(taskYesNoCode, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"PROG_TASK"}, "P_DESC", false));

		progSort = new SortDescriptor("", new String[] {"PROG_NUM"}, new boolean[] {false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED);

		menuLib.setSort(progSort);
		menuLib.setColumns(new Column[]
		{
			menuLib.PROG_NUM,
			menuLib.PROG_CODE,
			menuLib.PROG_NAME,
			menuLib.PROG_INDEX,
			menuLib.PROG_TYPE,
			menuLib.PROG_LEVEL,
			menuLib.PROG_MENU,
			menuLib.PROG_SCUT,
			menuLib.PROG_MOD,
			menuLib.PROG_PARAM,
			menuLib.PROG_SEP,
			menuLib.PROG_REQ,
			menuLib.PROG_TASK,
			menuLib.PROG_WIDTH,
			menuLib.PROG_HEIGHT,
			menuLib.PROG_PANELS
		});
		menuLib.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				Menu_DataChanged();
			}
		});
		menuLib.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				EditMenu_updateError(dataset, row, ex, response);
			}
		});
		menuLib_Provider = new ClientProvider("select PROG_NUM, PROG_CODE, PROG_NAME, PROG_INDEX, PROG_LEVEL, PROG_TYPE, PROG_MENU, PROG_SCUT, PROG_MOD, PROG_PARAM, PROG_SEP, PROG_REQ, PROG_TASK, PROG_WIDTH, PROG_HEIGHT, PROG_PANELS from ResourceFile order by PROG_NUM");
		menuLib.setProvider(menuLib_Provider);
		menuLib_Resolver = new ClientResolver(menuLib_Provider.getSQLQuery(), new String[] {"PROG_NUM"});
		menuLib.setResolver(menuLib_Resolver);
		menuLib.open();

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
			public void actionPerformed(ActionEvent ae)
			{
				jFile_Print_actionPerformed(ae);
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
		jMenuBar.jEdit_Renum.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_Renum_actionPerformed(e);
			}
		});

// Tool Bar
		if (!isTask)
		   jToolBar.setAction(jToolBar.tbClose,		jMenuBar.jFile_Close, 		true);

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print, 		true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save, 		false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add, 		true);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert, 		true);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete, 	true);
		jToolBar.setAction(jToolBar.tbRenum,		jMenuBar.jEdit_Renum, 		true);

// Components
		jdbTable.setFont(Tahoma11);
		jdbTable.setDataSet(menuLib);
		jPanel_Menu.setLayout(brdL_Menu);
		jPanel_Menu.add(tSP_Menu, BorderLayout.CENTER);
		tSP_Menu.getViewport().add(jdbTable);

		add(jToolBar, BorderLayout.NORTH);
		add(jPanel_Menu, BorderLayout.CENTER);
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		EditMenu_CheckandSave();
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repEditMenu");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		menuLib.last();
		menuLib.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		menuLib.insertRow(false);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		menuLib.deleteRow();
	}

	private void jEdit_Renum_actionPerformed(ActionEvent e)
	{
		int x = 0;

		EditMenu_CheckandSave();

		menuLib.refresh();
		menuLib.setSort(null);
		menuLib.first();
		while (menuLib.inBounds())
		{
			menuLib.setBigDecimal("PROG_NUM", new BigDecimal(menuLib.getBigDecimal("PROG_NUM").intValue() + 1000000));
			menuLib.next();
		}
		EditMenu_CheckandSave();

		x = 0;
		menuLib.first();
		while (menuLib.inBounds())
		{
			menuLib.setBigDecimal("PROG_NUM", new BigDecimal(++x * 10));
			menuLib.next();
		}
		EditMenu_CheckandSave();
		menuLib.setSort(progSort);
		menuLib.first();
	}

	private void Menu_DataChanged()
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void EditMenu_CheckandSave()
	{
		menuLib.post();
		menuLib.saveChanges();
		menuLib.resetPendingStatus(true);
		changed = true;
		setSave(false);
	}

	private void EditMenu_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void this_internalFrameClosing(InternalFrameEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			if (Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
				EditMenu_CheckandSave();
		}

		jMenuBar.jFile_Save.setEnabled(false) ;

		if (changed)
		{
			changed = false;
			Functions.getMICSMain().menuBar.removeAll();
			Functions.createMenus();
			Functions.getMICSMain().menuBar.revalidate();
		}
	}

	private void setSave(boolean sw)
	{
		jToolBar.tbSave.setEnabled(sw);
		jMenuBar.jFile_Save.setEnabled(sw);
	}
}
