package mics.Default;

import java.awt.*;
import java.awt.event.*;
import java.math.*;

import javax.swing.*;
import javax.swing.event.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jb.util.*;
import datafiles.*;
import micsClient.*;
import tools.*;
import mics.*;

public class EditQuery_Panel extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main			= new BorderLayout();

	static Font				Tahoma11			= new Font("Tahoma", 0, 11);
	DBDisposeMonitor		dBDisposeMonitor	= new DBDisposeMonitor();

	private QueryLib		queryLib			= new QueryLib();
	private ClientProvider	queryLib_Provider;
	private ClientResolver	queryLib_Resolver;

	private MicsToolBar		jToolBar;

	private BorderLayout	bdrL_MainPanel		= new BorderLayout();
	private JSplitPane		jSplitPane			= new JSplitPane();
	private TableScrollPane	tSP_Head			= new TableScrollPane();
	private JdbTable		jdb_Head			= new JdbTable();
	private JTabbedPane		jTabbedPane			= new JTabbedPane();
	private TableScrollPane	tSP_Format			= new TableScrollPane();
	private JScrollPane		jSP_SQL				= new JScrollPane();
	private JdbTextArea		jdbTA_SQL			= new JdbTextArea();
	private JPanel			jPanel_Main			= new JPanel();
	private JPanel			jPanel_Header		= new JPanel();
	private GridLayout		gridL_Header		= new GridLayout();
	private JPanel			jPanel_Detail		= new JPanel();
	private GridLayout		gridL_Detail		= new GridLayout();

	private JLabel			jL_Caption			= new JLabel();
	private JLabel			jL_Width			= new JLabel();
	private JLabel			jL_DataField		= new JLabel();
	private JLabel			jL_KeyName			= new JLabel();
	private JLabel			jL_IndexKeys		= new JLabel();

	private JdbTextArea		jdbTA_Caption		= new JdbTextArea();
	private JdbTextArea		jdbTA_Width			= new JdbTextArea();
	private JdbTextArea		jdbTA_DataField		= new JdbTextArea();
	private JdbTextArea		jdbTA_KeyName		= new JdbTextArea();
	private JdbTextArea		jdbTA_IndexKeys		= new JdbTextArea();

	public EditQuery_Panel(Boolean istask, TaskInFrame frame)
	{
		setTitle("Edit Query Library");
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

// Query Lib
		queryLib.Q_SET.setWidth(18);
		queryLib.Q_FILE.setWidth(18);
		queryLib.Q_CAPTION.setVisible(TriStateProperty.FALSE);
		queryLib.Q_WIDTH.setVisible(TriStateProperty.FALSE);
		queryLib.Q_FIELD.setVisible(TriStateProperty.FALSE);
		queryLib.Q_ORDER.setVisible(TriStateProperty.FALSE);
		queryLib.Q_KEYS.setVisible(TriStateProperty.FALSE);
		queryLib.Q_SQL.setVisible(TriStateProperty.FALSE);
		queryLib.setColumns(new Column[]
		{
			queryLib.Q_SET,
			queryLib.Q_FILE,
			queryLib.Q_CAPTION,
			queryLib.Q_WIDTH,
			queryLib.Q_FIELD,
			queryLib.Q_ORDER,
			queryLib.Q_KEYS,
			queryLib.Q_SQL
		});
		queryLib.setSort(new SortDescriptor("", new String[] {"Q_SET"}, new boolean[] {false, }, null, Sort.CASEINSENSITIVE | Sort.UNIQUE));
		queryLib.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				queryLib_dataChanged(e);
			}
		});
		queryLib.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				EditQuery_updateError(dataset, row, ex, response);
			}
		});
		queryLib_Provider = new ClientProvider("select Q_SET, Q_FILE, Q_CAPTION, Q_WIDTH, Q_FIELD, Q_ORDER, Q_KEYS, Q_SQL from queryLibrary");
		queryLib.setProvider(queryLib_Provider);
		queryLib_Resolver = new ClientResolver(queryLib_Provider.getSQLQuery(), new String[] {"Q_SET"});
		queryLib.setResolver(queryLib_Resolver);
		queryLib.open();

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
			jToolBar.setAction(jToolBar.tbClose,	jMenuBar.jFile_Close, true);

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print, true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save, false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add, true);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert, true);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete, true);
		jToolBar.setAction(jToolBar.tbRenum,		jMenuBar.jEdit_Renum, true);

// Components
		jSplitPane.setOrientation(JSplitPane.VERTICAL_SPLIT);

		jTabbedPane.setTabPlacement(JTabbedPane.TOP);

		jdb_Head.setDataSet(queryLib);

		jPanel_Main.setLayout(bdrL_MainPanel);
		jL_Caption.setFont(Tahoma11);
		jL_Caption.setBorder(BorderFactory.createRaisedBevelBorder());
		jL_Caption.setHorizontalAlignment(SwingConstants.CENTER);
		jL_Caption.setText("Caption");

		jPanel_Header.setLayout(gridL_Header);
		jL_IndexKeys.setFont(Tahoma11);
		jL_IndexKeys.setBorder(BorderFactory.createRaisedBevelBorder());
		jL_IndexKeys.setHorizontalAlignment(SwingConstants.CENTER);
		jL_IndexKeys.setText("Index Keys");

		jL_KeyName.setFont(Tahoma11);
		jL_KeyName.setBorder(BorderFactory.createRaisedBevelBorder());
		jL_KeyName.setHorizontalAlignment(SwingConstants.CENTER);
		jL_KeyName.setText("Key Name");

		jL_DataField.setFont(Tahoma11);
		jL_DataField.setBorder(BorderFactory.createRaisedBevelBorder());
		jL_DataField.setHorizontalAlignment(SwingConstants.CENTER);
		jL_DataField.setText("Data Field");

		jL_Width.setFont(Tahoma11);
		jL_Width.setBorder(BorderFactory.createRaisedBevelBorder());
		jL_Width.setHorizontalAlignment(SwingConstants.CENTER);
		jL_Width.setText("Width");

		jdbTA_SQL.setColumnName("Q_SQL");
		jdbTA_SQL.setDataSet(queryLib);

		jdbTA_Caption.setBorder(BorderFactory.createRaisedBevelBorder());
		jdbTA_Caption.setColumnName("Q_CAPTION");
		jdbTA_Caption.setDataSet(queryLib);

		jdbTA_Width.setBorder(BorderFactory.createRaisedBevelBorder());
		jdbTA_Width.setColumnName("Q_WIDTH");
		jdbTA_Width.setDataSet(queryLib);

		jdbTA_DataField.setBorder(BorderFactory.createRaisedBevelBorder());
		jdbTA_DataField.setColumnName("Q_FIELD");
		jdbTA_DataField.setDataSet(queryLib);

		jdbTA_KeyName.setBorder(BorderFactory.createRaisedBevelBorder());
		jdbTA_KeyName.setColumnName("Q_ORDER");
		jdbTA_KeyName.setDataSet(queryLib);

		jdbTA_IndexKeys.setBorder(BorderFactory.createRaisedBevelBorder());
		jdbTA_IndexKeys.setColumnName("Q_KEYS");
		jdbTA_IndexKeys.setDataSet(queryLib);

		jPanel_Detail.setLayout(gridL_Detail);

		jPanel_Main.add(jPanel_Header, BorderLayout.NORTH);
		jPanel_Header.add(jL_Caption);
		jPanel_Header.add(jL_Width);
		jPanel_Header.add(jL_DataField);
		jPanel_Header.add(jL_KeyName);
		jPanel_Header.add(jL_IndexKeys);
		jPanel_Main.add(jPanel_Detail, BorderLayout.CENTER);
		jPanel_Detail.add(jdbTA_Caption);
		jPanel_Detail.add(jdbTA_Width);
		jPanel_Detail.add(jdbTA_DataField);
		jPanel_Detail.add(jdbTA_KeyName);
		jPanel_Detail.add(jdbTA_IndexKeys);

		jTabbedPane.setFont(Tahoma11);
		jSP_SQL.getViewport().add(jdbTA_SQL);

		tSP_Head.getViewport().add(jdb_Head);
		tSP_Format.getViewport().add(jPanel_Main);

		jSplitPane.add(tSP_Head, JSplitPane.TOP);
		jSplitPane.add(jTabbedPane, JSplitPane.BOTTOM);
		jTabbedPane.add(tSP_Format, "Format");
		jTabbedPane.add(jSP_SQL, "SQL Statement");

		add(jToolBar,  BorderLayout.NORTH);
		add(jSplitPane, BorderLayout.CENTER);
		jSplitPane.setDividerSize(3);
		jSplitPane.setDividerLocation(150);
	}

	private void queryLib_Save()
	{
		try
		{
			queryLib.post();
			queryLib.saveChanges();
			queryLib.resetPendingStatus(true);
			setSave(false);
		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		queryLib_Save();
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repEditQuery");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		queryLib.last();
		queryLib.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		queryLib.insertRow(false);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		queryLib.deleteRow();
	}

	private void queryLib_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void EditQuery_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void this_internalFrameClosing(InternalFrameEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			if (Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
				queryLib_Save();
		}
		jMenuBar.jFile_Save.setEnabled(false);
	}

	private void setSave(boolean sw)
	{
		jToolBar.tbSave.setEnabled(sw);
		jMenuBar.jFile_Save.setEnabled(sw);
	}
}
