package mics.Default;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.event.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jb.util.*;
import datafiles.*;
import mics.*;
import micsClient.*;
import tools.*;

public class EditParameters_Panel extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main			= new BorderLayout();

	static Font				Tahoma11			= new Font("Tahoma", 0, 11);
	DBDisposeMonitor		dBDisposeMonitor	= new DBDisposeMonitor();

	private ParameterFile	parameterFile		= new ParameterFile();
	private ClientProvider	parameterFile_Provider;
	private ClientResolver	parameterFile_Resolver;

	private MicsToolBar		jToolBar;

	private JSplitPane		jSplitPane			= new JSplitPane();
	private TableScrollPane	tableScrollPane		= new TableScrollPane();
	private JScrollPane		jSP_Memo			= new JScrollPane();
	private JdbTable		jdbTable			= new JdbTable();
	private JdbTextArea		jdbTextArea			= new JdbTextArea();

	public String getTitle()
	{
		return title;
	}

	public EditParameters_Panel(Boolean istask, TaskInFrame frame)
	{
		super.setTitle("Edit Parameter Table");
		callerFrame = frame;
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

// Parameter File
		parameterFile.SET_NAME.setWidth(10);
		parameterFile.SET_DESC.setWidth(20);
		parameterFile.SET_VALUE.setVisible(TriStateProperty.FALSE);
		parameterFile.SET_VALUE.setWidth(15);

		parameterFile.setSort(new SortDescriptor("", new String[] {"SET_NAME"}, new boolean[] {false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED));
		parameterFile.setColumns(new Column[] {parameterFile.SET_NAME, parameterFile.SET_DESC, parameterFile.SET_VALUE});
		parameterFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				parameterFile_dataChanged(e);
			}
		});
		parameterFile.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				parameterFile_updateError(dataset, row, ex, response);
			}
		});
		parameterFile_Provider = new ClientProvider("select SET_NAME, SET_DESC, SET_VALUE from parameterFile");
		parameterFile.setProvider(parameterFile_Provider);
		parameterFile_Resolver = new ClientResolver(parameterFile_Provider.getSQLQuery(), new String[] {"SET_NAME"});
		parameterFile.setResolver(parameterFile_Resolver);
		parameterFile.open();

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
				jEdit_Delete_actionPerformed(e);
			}
		});

// Tool Bar
		if (!isTask)
		   jToolBar.setAction(jToolBar.tbClose,		jMenuBar.jFile_Close, true);

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print, true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save, false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add, true);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert, true);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete, true);

// Components
		jSplitPane.setOrientation(JSplitPane.HORIZONTAL_SPLIT);
		jSplitPane.setLeftComponent(tableScrollPane);
		jSplitPane.setRightComponent(jSP_Memo);
		jdbTable.setDataSet(parameterFile);
		jdbTextArea.setColumnName("SET_VALUE");
		jdbTextArea.setDataSet(parameterFile);

		jSplitPane.add(tableScrollPane, JSplitPane.LEFT);
		jSplitPane.add(jSP_Memo, JSplitPane.RIGHT);
		tableScrollPane.getViewport().add(jdbTable);
		jSP_Memo.getViewport().add(jdbTextArea);
		jdbTextArea.setTabSize(4);

		jSplitPane.setDividerLocation(310);
		jSplitPane.setDividerSize(3);

		add(jToolBar, BorderLayout.NORTH);
		add(jSplitPane, BorderLayout.CENTER);
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		saveFile();
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repEditParameters");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		parameterFile.last();
		parameterFile.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		parameterFile.insertRow(false);
	}

	private void jEdit_Delete_actionPerformed(ActionEvent e)
	{
		parameterFile.deleteRow();
	}

	private void parameterFile_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void parameterFile_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void this_internalFrameClosing(InternalFrameEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			if (Functions.ConfirmMessage("Edit Parameters", "Save Changes?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
				saveFile();
		}
		jMenuBar.jFile_Save.setEnabled(false);
	}

	private void saveFile()
	{
		parameterFile.post();
		parameterFile.saveChanges();
		setSave(false);
	}

	private void setSave(boolean sw)
	{
		jMenuBar.jFile_Save.setEnabled(sw);
		jToolBar.tbSave.setEnabled(sw);
	}
}
