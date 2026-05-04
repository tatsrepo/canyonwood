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

public class MessageCodes_Panel extends ConsolidatedPanel
{
	private final String	title				= "Message Codes";
	private JInternalFrame	callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main			= new BorderLayout();

	DBDisposeMonitor		dBDisposeMonitor	= new DBDisposeMonitor();

// Message Codes
	private MessageFile		msgCode				= new MessageFile();
	private ClientProvider	msgCode_Provider;
	private ClientResolver	msgCode_Resolver;

	private MicsToolBar		jToolBar;

	private TableScrollPane	tableScrollPane		= new TableScrollPane();
	private JdbTable		dbTable				= new JdbTable();

	public String getTitle()
	{
		return title;
	}

	public MessageCodes_Panel(Boolean istask, JInternalFrame frame)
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

// Message Codes
		msgCode.MS_TYPE.setVisible(TriStateProperty.FALSE);
		msgCode.MS_CODE.setWidth(7);
		msgCode.MS_DESC.setWidth(30);

		msgCode.setSort(new SortDescriptor("", new String[] {"MS_CODE"}, new boolean[] {false, }, null, Sort.CASEINSENSITIVE | Sort.SORT_AS_INSERTED));
		msgCode.setColumns(new Column[] {msgCode.MS_TYPE, msgCode.MS_CODE, msgCode.MS_DESC});
		msgCode.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				msgCode_dataChanged(e);
			}
		});
		msgCode.addEditListener(new EditAdapter()
		{
			public void updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				msgCode_updateError(dataSet, row, ex, response);
			}

			public void adding(DataSet dataSet, ReadWriteRow newRow) throws Exception, Exception
			{
				msgCode_adding(dataSet, newRow);
			}
		});
		msgCode_Provider = new ClientProvider("select MS_TYPE, MS_CODE, MS_DESC from MessageCodes where MS_TYPE = 'M'");
		msgCode.setProvider(msgCode_Provider);
		msgCode_Resolver = new ClientResolver(msgCode_Provider.getSQLQuery(), new String[] {"MS_TYPE", "MS_CODE"});
		msgCode.setResolver(msgCode_Resolver);
		msgCode.open();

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
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save,		false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add,			true);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert,		true);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete,	true);

// Components
		dbTable.setDataSet(msgCode);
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
		Functions.printReport("repMessageCodes");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		msgCode.last();
		msgCode.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		msgCode.insertRow(false);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		msgCode.deleteRow();
	}

	private void msgCode_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void msgCode_updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
	{
		Functions.ErrorMessage(ex.getMessage());
	}

	private void msgCode_adding(DataSet dataset, ReadWriteRow newRow) throws Exception
	{
		newRow.setString("MS_TYPE", "M");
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
		msgCode.post();
		msgCode.saveChanges();
		msgCode.resetPendingStatus(true);
		setSave(false);
	}

	private void setSave(boolean sw)
	{
		jMenuBar.jFile_Save.setEnabled(sw);
		jToolBar.tbSave.setEnabled(sw);
	}
}
