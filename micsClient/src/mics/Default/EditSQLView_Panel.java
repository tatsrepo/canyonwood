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

public class EditSQLView_Panel extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main				= new BorderLayout();


	static Font				Tahoma11			= new Font("Tahoma", 0, 11);
	DBDisposeMonitor		dBDisposeMonitor	= new DBDisposeMonitor();

	private SQLView			sqlView				= new SQLView();
	private ClientProvider	sqlView_Provider;
	private ClientResolver	sqlView_Resolver;

	private BorderLayout	bL_SQLPanel			= new BorderLayout();

	private MicsToolBar		jToolBar;

	private JSplitPane		jSplitPane			= new JSplitPane();
	private TableScrollPane	tableScrollPane		= new TableScrollPane();
	private JdbTable		jdbTable			= new JdbTable();
	private JPanel			jSQLPanel			= new JPanel();
	private JLabel			jLabel1				= new JLabel();
	private JScrollPane		jScrollPane			= new JScrollPane();
	private JdbTextArea		jdbSQL_Command		= new JdbTextArea();

	public EditSQLView_Panel(Boolean istask, TaskInFrame frame)
	{
		setTitle("Edit SQL Procedures");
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

// SQLView
		sqlView.SQL_NAME.setWidth(18);
		sqlView.SQL_COMMAND.setVisible(TriStateProperty.FALSE);

		sqlView.setColumns(new Column[] {sqlView.SQL_NAME, sqlView.SQL_COMMAND});
		sqlView.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				SQLView_dataChanged(e);
			}
		});
		sqlView.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				EditSQLView_updateError(dataset, row, ex, response);
			}
		});
		sqlView_Provider = new ClientProvider("select SQL_NAME, SQL_COMMAND from SQLView order by SQL_NAME");
		sqlView.setProvider(sqlView_Provider);
		sqlView_Resolver = new ClientResolver(sqlView_Provider.getSQLQuery(), new String[] {"SQL_NAME"});
		sqlView.setResolver(sqlView_Resolver);
		sqlView.open();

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

// Tool Bar
		if (!isTask)
		   jToolBar.setAction(jToolBar.tbClose,		jMenuBar.jFile_Close,		true);

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print,		true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save,		false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add,			true);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert,		true);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete,	true);
		jToolBar.setAction(jToolBar.tbGen,			jMenuBar.jEdit_Gen,			true);

// Components
		jLabel1.setFont(Tahoma11);
		jLabel1.setBorder(BorderFactory.createEtchedBorder());
		jLabel1.setHorizontalAlignment(SwingConstants.CENTER);
		jLabel1.setText("SQL Statement");

		jdbSQL_Command.setFont(Tahoma11);
		jdbSQL_Command.setColumnName("SQL_COMMAND");
		jdbSQL_Command.setTabSize(4);
		jdbSQL_Command.setLineWrap(false);
		jdbSQL_Command.setDataSet(sqlView);
		jScrollPane.getViewport().add(jdbSQL_Command);

		jSQLPanel.setLayout(bL_SQLPanel);
		jSplitPane.setBottomComponent(jSQLPanel);
		jSplitPane.setTopComponent(tableScrollPane);
		jSplitPane.setContinuousLayout(true);
		jSplitPane.add(tableScrollPane, JSplitPane.LEFT);
		jSplitPane.add(jSQLPanel, JSplitPane.RIGHT);

		jdbTable.setSmartColumnWidths(false);
		jdbTable.setDataSet(sqlView);
		tableScrollPane.getViewport().add(jdbTable);

		jSQLPanel.add(jLabel1, BorderLayout.NORTH);
		jSQLPanel.add(jScrollPane, BorderLayout.CENTER);

		add(jToolBar, BorderLayout.NORTH);
		add(jSplitPane, BorderLayout.CENTER);

		jSplitPane.setDividerSize(2);
		jSplitPane.setDividerLocation(197);
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		saveFile();
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repSQLView");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		sqlView.last();
		sqlView.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		sqlView.insertRow(true);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		sqlView.deleteRow();
		sqlView.post();
	}

	private void jEdit_Generate_actionPerformed(ActionEvent e) throws DataSetException
	{
		try
		{
			String dropSQL = "if exists (select * from sysobjects where id = object_id(N'" + sqlView.getString("SQL_NAME").trim()
				+ "') and OBJECTPROPERTY(id, N'IsView') = 1)"
				+ " drop view " + sqlView.getString("SQL_NAME").trim();
			String createSQL = sqlView.getString("SQL_COMMAND").trim();

			ClientExecSQL	GenerateView = new ClientExecSQL();

			GenerateView.execSQL(dropSQL);
			GenerateView.execSQL(createSQL);
			JOptionPane.showConfirmDialog(null, "View Statement created", "Message", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE);
		}
		catch(DataSetException ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void SQLView_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void EditSQLView_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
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
		jMenuBar.jFile_Save.setEnabled(true);
	}

	private void setSave(boolean sw)
	{
		jToolBar.tbSave.setEnabled(sw);
		jMenuBar.jFile_Save.setEnabled(sw);
	}

	private void saveFile()
	{
		sqlView.post();
		sqlView.saveChanges();
		sqlView.resetPendingStatus(true);
		setSave(false);
	}
}
