package mics.Default;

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

public class EditSQLProc_Panel extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main				= new BorderLayout();

	DBDisposeMonitor		dBDisposeMonitor		= new DBDisposeMonitor();

	private SQLProcName		sqlProcName				= new SQLProcName();
	private ClientProvider	sqlProcName_Provider;
	private ClientResolver	sqlProcName_Resolver;
	private TableScrollPane tSP_Name				= new TableScrollPane();
	private JdbTable		jdb_Name				= new JdbTable();

	private SQLProcChild	sqlProcChild			= new SQLProcChild();
	private ClientProvider	sqlProcChild_Provider;
	private ClientResolver	sqlProcChild_Resolver;
	private TableScrollPane	tSP_Child				= new TableScrollPane();
	private JdbTable		jdb_Child 				= new JdbTable();

	private MicsToolBar		jToolBar;

	private JPanel			jBodyPanel				= new JPanel();
	private BorderLayout	bL_Body					= new BorderLayout();
	private BorderLayout	borderLayout2			= new BorderLayout();

	private JSplitPane		jSplitPane1				= new JSplitPane();
	private JSplitPane		jSplitPane2				= new JSplitPane();
	private JPanel			jPanel1					= new JPanel();
	private JLabel			jLabel1					= new JLabel();
	private JScrollPane		jScrollPane1			= new JScrollPane();
	private JdbTextArea		jdbSQL_COMMAND			= new JdbTextArea();

	// Local Variables
	private boolean			NameFocus;
	private boolean			ChildFocus;

	public EditSQLProc_Panel(Boolean istask, TaskInFrame frame)
	{
		setTitle("Edit SQL Procedures");
		callerFrame = frame;
		isTask		= istask.booleanValue();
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
		jMenuBar = new MicsMenuBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE | TBProp.tc_GEN);
		jToolBar = new MicsToolBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE | TBProp.tc_GEN);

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

// SQL Proc Name
		sqlProcName.ProcSQL_NAME.setWidth(20);
		sqlProcName.setSort(new SortDescriptor("", new String[] {"SQL_NAME"}, new boolean[] {false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED));
		sqlProcName.setColumns(new Column[] {sqlProcName.ProcSQL_NAME});
		sqlProcName.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				sqlProcName_dataChanged(e);
			}
		});
		sqlProcName.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				sqlProcName_updateError(dataset, row, ex, response);
			}
			public void updating(DataSet dataset, ReadWriteRow newRow, ReadRow oldRow) throws Exception
			{
				sqlProcName_updating(dataset, newRow, oldRow);
			}
		});
		sqlProcName_Provider = new ClientProvider("select SQL_NAME from sqlProcName");
		sqlProcName.setResolver(sqlProcName_Resolver);
		sqlProcName_Resolver = new ClientResolver(sqlProcName_Provider.getSQLQuery(), new String[] {"SQL_NAME"});
		sqlProcName.setProvider(sqlProcName_Provider);
		sqlProcName.open();

// SQL Proc Child
		sqlProcChild.ChildSQL_SEQ.setWidth(3);
		sqlProcChild.ChildSQL_PROCESS.setWidth(30);
		sqlProcChild.ChildSQL_NAME.setVisible(TriStateProperty.FALSE);
		sqlProcChild.ChildSQL_COMMAND.setVisible(TriStateProperty.FALSE);

		sqlProcChild.setSort(new SortDescriptor("", new String[] {"SQL_NAME", "SQL_SEQ"}, new boolean[] {false, false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED));
		sqlProcChild.setColumns(new Column[]
		{
			sqlProcChild.ChildSQL_SEQ,
			sqlProcChild.ChildSQL_PROCESS,
			sqlProcChild.ChildSQL_COMMAND,
			sqlProcChild.ChildSQL_NAME
		});
		sqlProcChild.addEditListener(new EditAdapter()
		{
			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
			{
				sqlProcChild_adding(dataSet, newRow);
			}
			public void updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				sqlProcChild_updateError(dataset, row, ex, response);
			}
		});
		sqlProcChild.setMasterLink(new MasterLinkDescriptor(sqlProcName, new String[] {"SQL_NAME"}, new String[] {"SQL_NAME"}, false, true, true));
		sqlProcChild.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				sqlProcChild_dataChanged(e);
			}
		});
		sqlProcChild_Provider = new ClientProvider("select SQL_NAME, SQL_SEQ, SQL_PROCESS, SQL_COMMAND from sqlProcChild");
		sqlProcChild.setProvider(sqlProcChild_Provider);
		sqlProcChild_Resolver = new ClientResolver(sqlProcChild_Provider.getSQLQuery(), new String[] {"SQL_NAME", "SQL_SEQ"});
		sqlProcChild.setResolver(sqlProcChild_Resolver);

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
		jMenuBar.jEdit_Gen.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_Generate_actionPerformed(e);
			}
		});

// Tool Bars
		if (!isTask)
		   jToolBar.setAction(jToolBar.tbClose,		jMenuBar.jFile_Close, 		true);

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print, 		true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save, 		false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add,			true);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert,		true);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete,	true);
		jToolBar.setAction(jToolBar.tbGen,			jMenuBar.jEdit_Gen,			true);

// Components
		jBodyPanel.setLayout(bL_Body);
		jSplitPane2.setOrientation(JSplitPane.HORIZONTAL_SPLIT);
		jSplitPane1.setOrientation(JSplitPane.VERTICAL_SPLIT);

		jLabel1.setBorder(BorderFactory.createEtchedBorder());
		jLabel1.setHorizontalAlignment(SwingConstants.CENTER);
		jLabel1.setText("SQL Command");
		jPanel1.setLayout(borderLayout2);

		jdb_Name.setDataSet(sqlProcName);
		jdb_Name.addFocusListener(new FocusAdapter()
		{
			public void focusGained(FocusEvent e)
			{
				jdb_Name_focusGained(e);
			}
			public void focusLost(FocusEvent e)
			{
				jdb_Name_focusLost(e);
			}
		});

		jdb_Child.setColumnHeaderVisible(true);
		jdb_Child.setDataSet(sqlProcChild);
		jdb_Child.setRowHeaderVisible(false);
		jdb_Child.addFocusListener(new FocusAdapter()
		{
			public void focusGained(FocusEvent e)
			{
				jdb_Child_focusGained(e);
			}

			public void focusLost(FocusEvent e)
			{
				jdb_Child_focusLost(e);
			}
		});

		jdbSQL_COMMAND.setLineWrap(false);
		jdbSQL_COMMAND.setTabSize(4);
		jdbSQL_COMMAND.setColumnName("SQL_COMMAND");
		jdbSQL_COMMAND.setDataSet(sqlProcChild);

		jBodyPanel.add(jSplitPane1, BorderLayout.CENTER);
		jSplitPane1.add(jSplitPane2, JSplitPane.LEFT);
		jSplitPane2.add(tSP_Name, JSplitPane.LEFT);
		jSplitPane2.add(tSP_Child, JSplitPane.RIGHT);
		jSplitPane1.add(jPanel1, JSplitPane.RIGHT);
		jPanel1.add(jLabel1, BorderLayout.NORTH);
		jPanel1.add(jScrollPane1, BorderLayout.CENTER);
		jScrollPane1.getViewport().add(jdbSQL_COMMAND);

		tSP_Child.getViewport().add(jdb_Child);
		tSP_Name.getViewport().add(jdb_Name);

		add(jToolBar, BorderLayout.NORTH);
		add(jBodyPanel, BorderLayout.CENTER);
		jSplitPane1.setDividerLocation(120);
		jSplitPane1.setDividerSize(5);
		jSplitPane2.setDividerLocation(215);
		jSplitPane2.setDividerSize(5);
	}

	private void EditSQLProc_CheckandSave()
	{
		sqlProcChild.post();
		sqlProcChild.saveChanges();
		sqlProcChild.resetPendingStatus(true);

		sqlProcName.post();
		sqlProcName.saveChanges();
		sqlProcName.resetPendingStatus(true);

		setSave(false);
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		EditSQLProc_CheckandSave();
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repSQLProc");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		if (NameFocus)
		{
			sqlProcName.last();
			sqlProcName.insertRow(false);
		}
		else if (ChildFocus)
		{
			sqlProcChild.last();
			sqlProcChild.insertRow(false);
		}
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		if (NameFocus)
			sqlProcName.insertRow(true);
		else if (ChildFocus)
			sqlProcChild.insertRow(true);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		if (NameFocus)
		{
			if (sqlProcName.inBounds())
			{
				sqlProcChild.first();
				while (sqlProcChild.inBounds() && sqlProcChild.getString("SQL_NAME").equals(sqlProcName.getString("SQL_NAME")))
					sqlProcChild.deleteRow();
			}
			sqlProcName.deleteRow();
		}
		else if (ChildFocus)
		{
			if(sqlProcChild.inBounds())
				sqlProcChild.deleteRow();
		}
	}

	private void jEdit_Generate_actionPerformed(ActionEvent e) throws DataSetException
	{
		try
		{
			TableDataSet GenerateView = new TableDataSet() ;
			ClientProvider GenerateView_Provider = new ClientProvider(sqlProcChild.getString("SQL_Command").trim(), null);
			GenerateView.setProvider(GenerateView_Provider) ;
			GenerateView.open();
			GenerateView.close();
			JOptionPane.showConfirmDialog(null, "Procedure Statement Installed", "Message", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE);
		}
		catch(DataSetException ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void sqlProcName_dataChanged(DataChangeEvent e)
	{
		sqlProcChild_dataChanged(e);
	}

	private void sqlProcChild_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
		   setSave(true);
	}

	private void sqlProcName_updating(DataSet dataset, ReadWriteRow newRow, ReadRow oldRow) throws Exception
	{
		sqlProcChild.first();
		while (sqlProcChild.inBounds() && sqlProcChild.getString("SQL_NAME").equals(oldRow.getString("SQL_NAME")))
			sqlProcChild.setString("SQL_NAME", newRow.getString("SQL_NAME"));
	}

	private void sqlProcChild_adding(DataSet dataset, ReadWriteRow newRow) throws Exception
	{
		newRow.setString("SQL_NAME", sqlProcName.getString("SQL_NAME"));
	}

	private void jdb_Name_focusGained(FocusEvent e)
	{
		NameFocus = true;
	}

	private void jdb_Name_focusLost(FocusEvent e)
	{
		NameFocus = false;
	}

	private void jdb_Child_focusGained(FocusEvent e)
	{
		ChildFocus = true;
	}

	private void jdb_Child_focusLost(FocusEvent e)
	{
		ChildFocus = false;
	}

	private void sqlProcName_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void sqlProcChild_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void this_internalFrameClosing(InternalFrameEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			if (Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
				EditSQLProc_CheckandSave();
		}
		jMenuBar.jFile_Save.setEnabled(false);
	}

	private void setSave(boolean sw)
	{
		jToolBar.tbSave.setEnabled(sw);
		jMenuBar.jFile_Save.setEnabled(sw) ;
	}
}
