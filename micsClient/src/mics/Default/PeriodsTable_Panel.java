// -- Ok --//
package mics.Default;

import java.awt.*;
import java.awt.event.*;
import java.util.*;

import javax.swing.*;
import javax.swing.event.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jb.util.*;
import datafiles.*;
import mics.*;
import micsClient.*;
import tools.*;

public class PeriodsTable_Panel extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main				= new BorderLayout();

	static Font				Tahoma11				= new Font("Tahoma", 0, 11);
	DBDisposeMonitor		dBDisposeMonitor		= new DBDisposeMonitor();

// Query Code File (Period Table Status)
	private CodeFile		QCodeFile				= new CodeFile();
	private ClientProvider	QCodeFile_Provider;

// Open Period Table
	private PeriodsFile		periodsFile				= new PeriodsFile();
	private ClientProvider	periodsFile_Provider;
	private ClientResolver	periodsFile_Resolver;

	private JdbTable		dbTable					= new JdbTable();
	private TableScrollPane	tableScrollPane			= new TableScrollPane();

	private MicsToolBar		jToolBar;

	private JPanel			jPanelBottom			= new JPanel();
	private JButton			btn_Open				= new JButton();
	private JButton			btn_Generate			= new JButton();

	public PeriodsTable_Panel(Boolean istask, TaskInFrame frame)
	{
		setTitle("Periods Table");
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
		jMenuBar = new MicsMenuBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_SAVE);
		jToolBar = new MicsToolBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_SAVE);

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

// CodeFile
		QCodeFile.P_DESC.setWidth(20);
		QCodeFile.setColumns(new Column[] {QCodeFile.P_CODE2, QCodeFile.P_DESC});
		QCodeFile_Provider = new ClientProvider("select P_CODE2, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbPeriods"));
		QCodeFile.setProvider(QCodeFile_Provider);
		QCodeFile.open();

// Periods File
		periodsFile.OP_MON.setWidth(20);
		periodsFile.OP_STA.setWidth(20);
		periodsFile.OP_STA.setPickList(new PickListDescriptor(QCodeFile, new String[] {"P_CODE2"}, new String[] {"P_DESC"}, new String[] {"OP_STA"}, "P_DESC", false));

		periodsFile.setSort(new SortDescriptor("", new String[] {"OP_MON"}, new boolean[] {false, }, null, Sort.SORT_AS_INSERTED));
		periodsFile.setColumns(new Column[] {periodsFile.OP_MON, periodsFile.OP_STA});
		periodsFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				periodsFile_dataChanged(e);
			}
		});
		periodsFile.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				periodsFile_updateError(dataSet, row, ex, response);
			}
		});
		periodsFile_Provider = new ClientProvider("select OP_MON, OP_STA from PeriodsTable");
		periodsFile.setProvider(periodsFile_Provider);
		periodsFile_Resolver = new ClientResolver(periodsFile_Provider.getSQLQuery(), new String[] {"OP_MON"});
		periodsFile.setResolver(periodsFile_Resolver);
		periodsFile.open();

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
// Tool Bar
		if (!isTask)
			jToolBar.setAction(jToolBar.tbClose,	jMenuBar.jFile_Close,	true);

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print,	true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save,	false);

// Conponents
		btn_Open.setBorder(BorderFactory.createRaisedBevelBorder());
		btn_Generate.setBorder(BorderFactory.createRaisedBevelBorder());

		btn_Open.setFont(Tahoma11);
		btn_Open.setText("Open Period");
		btn_Open.setPreferredSize(new Dimension(144, 26));
		btn_Open.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				btn_Open_actionPerformed(e);
			}
		});

		btn_Generate.setFont(Tahoma11);
		btn_Generate.setPreferredSize(new Dimension(144, 26));
		btn_Generate.setText("Generate Next Year");
		btn_Generate.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				btn_Generate_actionPerformed(e);
			}
		});

		jPanelBottom.add(btn_Open);
		jPanelBottom.add(btn_Generate);

		dbTable.setDataSet(periodsFile);
		tableScrollPane.setFont(Tahoma11);
		tableScrollPane.getViewport().add(dbTable);

		add(jToolBar,  BorderLayout.NORTH);
		add(tableScrollPane, BorderLayout.CENTER);
		add(jPanelBottom, BorderLayout.SOUTH);
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		saveFile();
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repPeriodsTable");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void btn_Open_actionPerformed(ActionEvent e)
	{
		if (periodsFile.getString("OP_STA").equals("*"))
			periodsFile.setString("OP_STA", "O");
	}

	private void btn_Generate_actionPerformed(ActionEvent e)
	{
		Calendar	calendar = Calendar.getInstance();

		periodsFile.last();
		calendar.clear();
		calendar.setTimeInMillis(periodsFile.getTimestamp("OP_MON").getTime());
		while (true)
		{
			calendar.add(Calendar.MONTH, 1);
			calendar.set(Calendar.DAY_OF_MONTH, 1);
			periodsFile.insertRow(false);
			periodsFile.setTimestamp("OP_MON", calendar.getTimeInMillis());
			periodsFile.setString("OP_STA", "*");
			periodsFile.post();
			if (calendar.get(Calendar.MONTH) == calendar.DECEMBER)
				break;
		}
	}

	private void periodsFile_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void periodsFile_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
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

	private void setSave(boolean sw)
	{
		jToolBar.tbSave.setEnabled(sw);
		jMenuBar.jFile_Save.setEnabled(sw);
	}

	private void saveFile()
	{
		periodsFile.post();
		periodsFile.saveChanges();
		periodsFile.resetPendingStatus(true);
		setSave(false);
	}
}
