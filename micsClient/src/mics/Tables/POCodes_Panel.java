//-- Ok --//
package mics.Tables;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.event.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.dx.text.*;
import com.borland.jb.util.*;
import datafiles.*;
import micsClient.*;
import tools.*;

public class POCodes_Panel extends ConsolidatedPanel
{
	private final String	title			= "Purchase Order Codes";
	private JInternalFrame	callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main		= new BorderLayout();

	DBDisposeMonitor		dBDisposeMonitor= new DBDisposeMonitor();

	private POCodeFile		POCode			= new POCodeFile();
	private ClientProvider	POCode_Provider;
	private ClientResolver	POCode_Resolver;

	private AccountMaster	AcctMaster		= new AccountMaster();
	private ClientProvider	AcctMaster_Provider;

	private SelectFile		TYNCode			= new SelectFile();
	private ClientProvider	TYNCode_Provider;

	private SelectFile		DYNCode			= new SelectFile();
	private ClientProvider	DYNCode_Provider;

	private MicsToolBar		jToolBar;

	private TableScrollPane	tableScrollPane	= new TableScrollPane();
	private JdbTable		dbTable			= new JdbTable();

	public String getTitle()
	{
		return title;
	}

	public POCodes_Panel(Boolean istask, JInternalFrame frame)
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

// PO Code File
		POCode.MS_TYPE.setVisible(TriStateProperty.FALSE);
		POCode.MS_CODE.setWidth(7);
		POCode.MS_DESC.setWidth(20);
		POCode.MS_ACCT.setPickList(new PickListDescriptor(AcctMaster, new String[] {"AC_CODE"}, new String[] {"AC_CODE", "AC_NAME"}, new String[] {"MS_ACCT"}, "AC_NAME", false));
		POCode.MS_ACCT.setWidth(20);
		POCode.MS_TAX.setAlignment(Alignment.CENTER | Alignment.MIDDLE);
		POCode.MS_TAX.setPickList(new PickListDescriptor(TYNCode, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"MS_TAX"}, "P_DESC", false));
		POCode.MS_TAX.setWidth(8);
		POCode.MS_DISC.setAlignment(Alignment.CENTER | Alignment.MIDDLE);
		POCode.MS_DISC.setPickList(new PickListDescriptor(DYNCode, new String[] {"P_SELE"}, new String[] {"P_DESC"}, new String[] {"MS_DISC"}, "P_DESC", false));
		POCode.MS_DISC.setWidth(8);
		POCode.MS_AMT.setWidth(10);
		POCode.setSort(new SortDescriptor("", new String[] {"MS_CODE"}, new boolean[] {false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED));
		POCode.setColumns(new Column[]
		{
			POCode.MS_TYPE,
			POCode.MS_CODE,
			POCode.MS_DESC,
			POCode.MS_ACCT,
			POCode.MS_TAX,
			POCode.MS_DISC,
			POCode.MS_AMT
		});
		POCode.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				POCode_dataChanged(e);
			}
		});
		POCode.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				POCode_updateError(dataSet, row, ex, response);
			}

			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception, Exception
			{
				POCode_adding(dataSet, newRow);
			}
		});
		POCode_Provider = new ClientProvider("select MS_TYPE, MS_CODE, MS_DESC, MS_ACCT, MS_TAX, MS_DISC, MS_AMT from MessageCodes where MS_TYPE = 'P'");
		POCode.setProvider(POCode_Provider);
		POCode_Resolver = new ClientResolver(POCode_Provider.getSQLQuery(), new String[] {"MS_TYPE", "MS_CODE"});
		POCode.setResolver(POCode_Resolver);
		POCode.open();

// Account Master
		AcctMaster.AC_NAME.setWidth(20);
		AcctMaster.setColumns(new Column[] {AcctMaster.AC_CODE, AcctMaster.AC_NAME});
		AcctMaster_Provider = new ClientProvider("select AC_CODE, AC_NAME from AccountChartMaster where AC_TYPE = 2 order by AC_CODE");
		AcctMaster.setProvider(AcctMaster_Provider);
		AcctMaster.open();

// Tax YesNo Code (CodeFile)
		TYNCode.P_DESC.setWidth(8);
		TYNCode.setColumns(new Column[] {TYNCode.P_SELE, TYNCode.P_DESC});
		TYNCode_Provider = new ClientProvider("select P_SELE, rTrim(P_DESC) as P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbYesNo"));
		TYNCode.setProvider(TYNCode_Provider);
		TYNCode.open();

// Disc YesNo Code (CodeFile)
		DYNCode.P_DESC.setWidth(8);
		DYNCode.setColumns(new Column[] {DYNCode.P_SELE, DYNCode.P_DESC});
		DYNCode.close();
		DYNCode_Provider = new ClientProvider("select P_SELE, rTrim(P_DESC) as P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbYesNo"));
		DYNCode.setProvider(DYNCode_Provider);
		DYNCode.open();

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

// ToolBar
		if (!isTask)
		   jToolBar.setAction(jToolBar.tbClose,		jMenuBar.jFile_Close,		true);

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print,		true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save,		false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add,			true);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert,		true);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete,	true);

// Components
		dbTable.setDataSet(POCode);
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
		Functions.printReport("repPOCodes");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		POCode.last();
		POCode.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		POCode.insertRow(false);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		POCode.deleteRow();
	}

	private void POCode_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void POCode_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void POCode_adding(DataSet dataset, ReadWriteRow newRow) throws Exception
	{
		newRow.setString("MS_TYPE", "P");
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
		POCode.post();
		POCode.saveChanges();
		POCode.resetPendingStatus(true);
		setSave(false);
	}

	private void setSave(boolean sw)
	{
		jToolBar.tbSave.setEnabled(sw);
		jMenuBar.jFile_Save.setEnabled(sw);
	}
}
