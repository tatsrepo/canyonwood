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

public class TaxTable_Panel extends ConsolidatedPanel
{
	private final String	title				= "Edit Menu";
	private JInternalFrame	callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main			= new BorderLayout();

	DBDisposeMonitor		dBDisposeMonitor	= new DBDisposeMonitor();

	private TaxFile			taxFile				= new TaxFile();
	private ClientProvider	taxFile_Provider;
	private ClientResolver	taxFile_Resolver;

	private MicsToolBar		jToolBar;

	private TableScrollPane	tableScrollPane		= new TableScrollPane();
	private JdbTable		dbTable				= new JdbTable();

	public String getTitle()
	{
		return title;
	}

	public TaxTable_Panel(Boolean istask, JInternalFrame frame)
	{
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

// Tax File
		taxFile.TX_CODE.setWidth(7);
		taxFile.TX_DESC.setWidth(25);
		taxFile.TX_RATE.setWidth(7);
		taxFile.TX_SALES.setWidth(10);
		taxFile.TX_PURCH.setWidth(10);
		taxFile.setColumns(new Column[] {taxFile.TX_CODE, taxFile.TX_DESC, taxFile.TX_RATE, taxFile.TX_SALES, taxFile.TX_PURCH});
		taxFile.setSort(new SortDescriptor("", new String[] {"TX_CODE"}, new boolean[] {false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED));
		taxFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				taxFile_dataChanged(e);
			}
		});
		taxFile.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				taxFile_updateError(dataSet, row, ex, response);
			}
		});
		taxFile_Provider = new ClientProvider("select TX_CODE, TX_DESC, TX_RATE, TX_SALES, TX_PURCH from TaxTable");
		taxFile.setProvider(taxFile_Provider);
		taxFile_Resolver = new ClientResolver(taxFile_Provider.getSQLQuery(), new String[] {"TX_CODE"});
		taxFile.setResolver(taxFile_Resolver);
		taxFile.open();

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

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print,		true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save, 		false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add,			true);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert,		true);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete,	true);

// Components
		dbTable.setDataSet(taxFile);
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
		Functions.printReport("repTaxTable");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		taxFile.last();
		taxFile.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		taxFile.insertRow(false);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		taxFile.deleteRow();
	}


	private void taxFile_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void taxFile_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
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
		taxFile.post();
		taxFile.saveChanges();
		taxFile.resetPendingStatus(true);
		setSave(false);
	}

	private void setSave(boolean sw)
	{
		jMenuBar.jFile_Save.setEnabled(sw);
		jToolBar.tbSave.setEnabled(sw);
	}
}
