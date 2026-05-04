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

public class GLInterface_Panel extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main				= new BorderLayout();

	DBDisposeMonitor		dBDisposeMonitor		= new DBDisposeMonitor();

	private ParameterFile	parameterFile			= new ParameterFile();
	private ClientProvider	parameterFile_Provider;
	private ClientResolver	parameterFile_Resolver;

	private TableScrollPane	tableScrollPane			= new TableScrollPane();
	private JdbTable		dbTable					= new JdbTable();

	private MicsToolBar		jToolBar;

	public GLInterface_Panel(Boolean istask, TaskInFrame frame)
	{
		setTitle("GL Interface Table");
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
		jMenuBar = new MicsMenuBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE);
		jToolBar = new MicsToolBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE);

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
		parameterFile.SET_DESC.setWidth(25);
		parameterFile.SET_VALUE.setWidth(15);

		parameterFile.setSort(new SortDescriptor("", new String[] {"SET_NAME"}, new boolean[] {false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED));
		parameterFile.setColumns(new Column[]
		{
			parameterFile.SET_NAME,
			parameterFile.SET_DESC,
			parameterFile.SET_VALUE
		});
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
		parameterFile_Provider = new ClientProvider("select SET_NAME, SET_DESC, SET_VALUE from parameterFile where SET_NAME like 'gli_%'");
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
				jEdit_TabDelete_actionPerformed(e);
			}
		});

// Tool Bar
		if (!isTask)
				jToolBar.setAction(jToolBar.tbClose,	jMenuBar.jFile_Close,		true);

		jToolBar.setAction(jToolBar.tbPrint,			jMenuBar.jFile_Print,		true);
		jToolBar.setAction(jToolBar.tbSave,				jMenuBar.jFile_Save,		false);
		jToolBar.setAction(jToolBar.tbAdd,				jMenuBar.jEdit_Add,			true);
		jToolBar.setAction(jToolBar.tbInsert,			jMenuBar.jEdit_Insert,		true);
		jToolBar.setAction(jToolBar.tbTabDelete,		jMenuBar.jEdit_TabDelete,	true);

// Components
		dbTable.setDataSet(parameterFile);
		tableScrollPane.getViewport().add(dbTable);

		add(jToolBar, BorderLayout.NORTH);
		add(tableScrollPane, BorderLayout.CENTER);
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		saveFile();
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repGLInteface");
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

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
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

	void this_internalFrameClosing(InternalFrameEvent e)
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
		parameterFile.post();
		parameterFile.saveChanges();
		parameterFile.resetPendingStatus(true);
		setSave(false);
	}
}
