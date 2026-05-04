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

public class LastNumbers_Panel extends ConsolidatedPanel
{
	private TaskInFrame		callerFrame;
	private boolean 	    isTask;
	private BorderLayout	bdrL_Main			= new BorderLayout();

	static Font				Tahoma11			= new Font("Tahoma", 0, 11);
	DBDisposeMonitor		dBDisposeMonitor	= new DBDisposeMonitor();

	private CodeFile		qLocFile			= new CodeFile();
	private ClientProvider	qLocFile_Provider;

	private LastNumbersFile	LastNumFile			= new LastNumbersFile();
	private ClientProvider	LastNumFile_Provider;
	private ClientResolver	LastNumFile_Resolver;

	private MicsToolBar		jToolBar;

// Components
	private JPanel			jPanel_Main			= new JPanel();
	private BorderLayout	bdrL_MainPanel		= new BorderLayout();

	private JPanel			jPanel_Head			= new JPanel();
	private FlowLayout		flowL_Head			= new FlowLayout();

	private JLabel			jL_Loc				= new JLabel();
	private JdbNavComboBox	jdbcb_Loc			= new JdbNavComboBox();

	private TableScrollPane	tableScrollPane		= new TableScrollPane();
	private JdbTable		dbTable				= new JdbTable();

	private String			loc;

	private Column			param_LastNum		= new Column();

	public LastNumbers_Panel(Boolean istask, TaskInFrame frame)
	{
		setTitle("Last Numbers");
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
		jMenuBar = new MicsMenuBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE);
		jToolBar = new MicsToolBar((isTask ? 0:TBProp.tc_CLOSE) | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE);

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

// Parameter Row
		param_LastNum.setColumnName("loc");
		param_LastNum.setDataType(Variant.STRING);

// Location Code
		qLocFile.setColumns(new Column[] {qLocFile.P_CODE2, qLocFile.P_DESC});
		qLocFile_Provider = new ClientProvider("select P_CODE2, P_DESC from CodeFile where P_CODE1 = " + Functions.getParamValue("tbLocation") + " order by 1");
		qLocFile.setProvider(qLocFile_Provider);
		qLocFile.open();

// Last Numbers
		LastNumFile.LT_LOC.setVisible(TriStateProperty.FALSE);
		LastNumFile.LT_DESC.setWidth(25);
		LastNumFile.LT_LASTNO.setWidth(10);
		LastNumFile.LT_LASTTO.setWidth(10);
		LastNumFile.setColumns(new Column[]
		{
			LastNumFile.LT_LOC,
			LastNumFile.LT_CODE,
			LastNumFile.LT_DESC,
			LastNumFile.LT_LASTNO,
			LastNumFile.LT_LASTTO
		});
		LastNumFile.addDataChangeListener(new DataChangeAdapter()
		{
			public void dataChanged(DataChangeEvent e)
			{
				LastNumFile_dataChanged(e);
			}
		});
		LastNumFile.addEditListener(new EditAdapter()
		{
			public void adding(DataSet dataset, ReadWriteRow newrow) throws Exception
			{
				LastNumFile_adding(dataset, newrow);
			}
			public void updateError(DataSet dataset, ReadWriteRow row, DataSetException ex, ErrorResponse response)
			{
				LastNumFile_updateError(dataset, row, ex, response);
			}
		});
		LastNumFile_Provider = new ClientProvider("select LT_LOC, LT_CODE, LT_DESC, LT_LASTNO, LT_LASTTO from LastNumbers where LT_LOC = :loc", new Column[] {param_LastNum});
		LastNumFile.setProvider(LastNumFile_Provider);
		LastNumFile_Resolver = new ClientResolver(LastNumFile_Provider.getSQLQuery(), new Column[] {param_LastNum}, new String[] {"LT_LOC", "LT_CODE"});
		LastNumFile.setResolver(LastNumFile_Resolver);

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
		jMenuBar.jEdit_Reset.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_Reset_actionPerformed(e);
			}
		});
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
		jMenuBar.jEditMenu.setEnabled(false);
// ToolBar
		if (!isTask)
			jToolBar.setAction(jToolBar.tbClose,	jMenuBar.jFile_Close,		true);

		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print,		true);
		jToolBar.setAction(jToolBar.tbReset,		jMenuBar.jEdit_Reset,		false);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save,		false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add,			false);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert,		false);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete,	false);

// Components
		jPanel_Head.setLayout(flowL_Head);
		jPanel_Head.setBorder(BorderFactory.createEtchedBorder());

		jL_Loc.setFont(Tahoma11);
		jL_Loc.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_Loc.setText("Location : ");

		flowL_Head.setAlignment(FlowLayout.LEFT);

		jdbcb_Loc.setFont(Tahoma11);
		jdbcb_Loc.setColumnName("P_DESC");
		jdbcb_Loc.setDataSet(qLocFile);
		jdbcb_Loc.setPreferredSize(new Dimension(250, 20));
		jdbcb_Loc.addPopupMenuListener(new PopupMenuListener()
		{
			int vType;

			public void popupMenuWillBecomeVisible(PopupMenuEvent e)
			{
				vType = 1;
			}

			public void popupMenuWillBecomeInvisible(PopupMenuEvent e)
			{
				if (vType <= 1)
					jdbcb_ShowLocation(e);

				vType = 0;
			}

			public void popupMenuCanceled(PopupMenuEvent e)
			{
				vType = 2;
			}
		});
		jPanel_Main.setLayout(bdrL_MainPanel);
		dbTable.setEnabled(false);
		dbTable.setRowHeaderVisible(false);
		dbTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

		jPanel_Head.add(jL_Loc);
		jPanel_Head.add(jdbcb_Loc);

		dbTable.setDataSet(LastNumFile);
		tableScrollPane.getViewport().add(dbTable);

		jPanel_Main.add(jPanel_Head, BorderLayout.NORTH);
		jPanel_Main.add(tableScrollPane, BorderLayout.CENTER);

		add(jToolBar, BorderLayout.NORTH);
		add(jPanel_Main, BorderLayout.CENTER);
	}

	public void jdbcb_ShowLocation(PopupMenuEvent e)
	{
		try
		{
			LastNumFile_Provider.setProvideParams(0, qLocFile.getString("P_CODE2").trim());
			LastNumFile_Resolver.setResolveParams(0, qLocFile.getString("P_CODE2").trim());
			LastNumFile.refresh();
		}
		catch (Exception ex)
		{}

		if (!LastNumFile.inBounds())
		{
			LastNumFile.insertRow(false);
			LastNumFile.setString("LT_LOC", loc);
			LastNumFile.post();
		}
		jToolBar.tbReset.setEnabled(true);
		jToolBar.tbAdd.setEnabled(true);
		jToolBar.tbInsert.setEnabled(true);
		jToolBar.tbTabDelete.setEnabled(true);

		jMenuBar.jEditMenu.setEnabled(true);
		dbTable.setEnabled(true);
		jdbcb_Loc.setEnabled(false);
		setSave(false);
	}

	private void jFile_Save_actionPerformed(ActionEvent e)
	{
		saveFile();
		jEdit_Reset_actionPerformed(e) ;
	}

	private void jFile_Print_actionPerformed(ActionEvent e)
	{
		Functions.printReport("repLastNumbers");
	}

	private void jFile_Close_actionPerformed(ActionEvent e)
	{
		callerFrame.doDefaultCloseAction();
	}

	private void jEdit_Reset_actionPerformed(ActionEvent e)
	{
		if (jMenuBar.jFile_Save.isEnabled())
		{
			int ans = Functions.ConfirmMessage(getTitle(), "Save Changes?", JOptionPane.YES_NO_CANCEL_OPTION);
			if (ans == JOptionPane.CANCEL_OPTION)
			{
				LastNumFile.cancel();
				setSave(false);
				return;
			}

			if (ans == JOptionPane.YES_OPTION)
				saveFile();
		}
		jToolBar.tbReset.setEnabled(false);
		jToolBar.tbAdd.setEnabled(false);
		jToolBar.tbInsert.setEnabled(false);
		jToolBar.tbTabDelete.setEnabled(false);
		setSave(false);

		jMenuBar.jEditMenu.setEnabled(false);
		dbTable.setEnabled(false);

		LastNumFile.empty();
		jdbcb_Loc.setEnabled(true);
		jdbcb_Loc.requestFocus();
	}

	private void jEdit_Add_actionPerformed(ActionEvent e)
	{
		LastNumFile.last();
		LastNumFile.insertRow(false);
	}

	private void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		LastNumFile.insertRow(true);
	}

	private void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		LastNumFile.deleteRow();
	}

	private void LastNumFile_adding(DataSet dataSet, ReadWriteRow newRow) throws Exception
	{
		newRow.setString("LT_LOC", loc);
	}

	private void LastNumFile_dataChanged(DataChangeEvent e)
	{
		if (!jMenuBar.jFile_Save.isEnabled())
			setSave(true);
	}

	private void LastNumFile_updateError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response)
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
		LastNumFile.post();
		LastNumFile.saveChanges();
		LastNumFile.resetPendingStatus(true);
		setSave(false);
	}
}
