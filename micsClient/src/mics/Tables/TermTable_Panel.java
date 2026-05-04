//-- Ok --//
package mics.Tables;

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

public class TermTable_Panel extends ConsolidatedPanel
{
	private final String	title				= "Term Table";
	private JInternalFrame	callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main			= new BorderLayout();

	DBDisposeMonitor		dBDisposeMonitor	= new DBDisposeMonitor();

	private TermFile		termFile			= new TermFile();
	private ClientProvider	termFile_Provider;
	private ClientResolver	termFile_Resolver;

	private CodeFile		codeFile			= new CodeFile();
	private ClientProvider	codeFile_Provider;

	private MicsToolBar		jToolBar;

	private TableScrollPane	tableScrollPane		= new TableScrollPane();
	private JdbTable		dbTable				= new JdbTable();

	public String getTitle()
	{
		return title;
	}

	public TermTable_Panel(Boolean istask, JInternalFrame frame)
	{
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

// codeFile
		codeFile.P_CODE2.setWidth(5);
		codeFile.P_DESC.setWidth(12);
		codeFile.setColumns(new Column[] {codeFile.P_CODE2, codeFile.P_DESC});
		codeFile_Provider = new ClientProvider("select P_CODE2 as P_CODE2, rTrim(P_DESC) as P_DESC from codeFile where P_CODE1 = "  + Functions.getParamValue("tbTermOption"));
		codeFile.setProvider(codeFile_Provider);
		codeFile.open();

// Term File
		termFile.TM_CODE.setWidth(7);
		termFile.TM_DESC.setWidth(20);
		termFile.TM_TYPE.setPickList(new PickListDescriptor(codeFile, new String[] {"P_CODE2"}, new String[] {"P_DESC"}, new String[] {"TM_TYPE"}, "P_DESC", false));
		termFile.TM_TYPE.setWidth(12);

		termFile.setColumns(new Column[] {termFile.TM_CODE, termFile.TM_DESC, termFile.TM_TYPE, termFile.TM_RATE, termFile.TM_DISC, termFile.TM_DAYS});
		termFile.setSort(new SortDescriptor("", new String[] {"TM_CODE"}, new boolean[] {false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED));
		termFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				termFile_dataChanged(e);
			}
		});
		termFile.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				termFile_updateError(dataSet, row, ex, response);
			}
		});
		termFile_Provider = new ClientProvider("select TM_CODE, TM_DESC, cast(TM_TYPE as char) as TM_TYPE, TM_RATE, TM_DISC, TM_DAYS from TermTable");
		termFile.setProvider(termFile_Provider);
		termFile_Resolver = new ClientResolver(termFile_Provider.getSQLQuery(), new String[] {"TM_CODE"});
		termFile.setResolver(termFile_Resolver);
		termFile.open();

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
		jMenuBar.jEdit_Delete.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_Delete_actionPerformed(e);
			}
		});

// Tool Bar
		if (!isTask)
			jToolBar.setAction(jToolBar.tbClose,	jMenuBar.jFile_Close,		true);

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print,		true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save,		false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add,			true);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert,		true);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete,	true);

// Components
		dbTable.setDataSet(termFile);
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
		Functions.printReport("repTermTable");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		termFile.last();
		termFile.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		termFile.insertRow(false);
	}

	private void jEdit_Delete_actionPerformed(ActionEvent e)
	{
		termFile.deleteRow();
	}

	private void termFile_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void termFile_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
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

	private void saveFile()
	{
		termFile.post();
		termFile.saveChanges();
		termFile.resetPendingStatus(true);
		setSave(false);
	}

	private void setSave(boolean sw)
	{
		jMenuBar.jFile_Save.setEnabled(sw);
		jToolBar.tbSave.setEnabled(sw);
	}
}
