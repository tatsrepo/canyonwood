package mics;

import java.util.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.reflect.*;

import javax.swing.*;

import com.borland.dbswing.*;
import com.borland.jbcl.layout.*;
import datafiles.*;
import micsClient.*;
import tools.*;

public class Tasks extends TaskInFrame
{
	static Font					Tahoma11			= new Font("Tahoma", Font.PLAIN, 11);
	static Font					TahomaB12			= new Font("Tahoma", Font.BOLD, 12);
	static Font					Tahoma11Bold		= new Font("Tahoma", Font.BOLD, 11);

	DBDisposeMonitor			dBDisposeMonitor	= new DBDisposeMonitor();

// User Consolidated Task (UserTask)
	private UserTask			userTask			= new UserTask();
	private ClientProvider		userTask_Provider;

// Components
	private JPanel				jPanel_Main			= new JPanel();

	private JPanel				jPanel_Top			= new JPanel();
	private FlowLayout			fL_Top				= new FlowLayout();

	private JPanel				jPanel_Body			= new JPanel();
	private BorderLayout		brdL_Body			= new BorderLayout();

	private JLabel				jL_Code				= new JLabel();
	private TBLabel				jInq_Code			= new TBLabel();
	private JMenuItem			jmInq_Code			= new JMenuItem();

	private BorderLayout		brdL_Menu			= new BorderLayout();
	private JPanel				jPanel_Menu			= new JPanel();
	private JPanel				jPanel_Task			= new JPanel();
	private JScrollPane			jSPane_Menu			= new JScrollPane();
	private BorderLayout		bdrL_Menu			= new BorderLayout();
	private JScrollPane			jSP_Task			= new JScrollPane();
	private BorderLayout		borderLayout1		= new BorderLayout();
	private JPanel				jPanel_Assign		= new JPanel();
	private VerticalFlowLayout	verticalFlowLayout1	= new VerticalFlowLayout();
	private JPanel				jPanel_Icon			= new JPanel();
	private JLabel				jL_MenuTitle		= new JLabel();
	private VerticalFlowLayout	verticalFlowLayout2	= new VerticalFlowLayout();
	private XYLayout			xYLayout1			= new XYLayout();

	public Tasks()
	{
		Functions.setCursorBusy();
		try
		{
			jbInit();

// User Tasks
			userTask_Provider = new ClientProvider("select KEY_ID, KEY_SEQ, KEY_MODULE, KEY_TITLE, KEY_WIDTH, KEY_HEIGHT, KEY_PANELS from UserTasks where KEY_ID = '" + Functions.getUSER_ID()+ "' order by KEY_ID, KEY_SEQ");
			userTask.setProvider(userTask_Provider);
			userTask.open();
			int xpnt = 0;
			while (userTask.inBounds())
			{
				for ( int x = 0; x < userTask.getInt("KEY_PANELS"); x++)
				{
				// Create Class
					ConsolidatedPanel taskPanel = null;
					Constructor taskConstructor = null;

					Class taskClass = Class.forName("mics." + userTask.getString("KEY_MODULE") + (userTask.getInt("KEY_PANELS") > 1 ? ("_Panel_" + (x + 1)):"_Panel"));
					taskConstructor = taskClass.getConstructor(new Class[] {Boolean.class, TaskInFrame.class});
					taskPanel = (ConsolidatedPanel) taskConstructor.newInstance(new Object[] {new Boolean("true"), this});

				// Button
					JButton taskButton = new TaskButton(xpnt);
					taskButton.setFont(Tahoma11);
					taskButton.setBorder(BorderFactory.createRaisedBevelBorder());
					taskButton.setText(taskPanel.getTitle());
					taskButton.setHorizontalAlignment(SwingConstants.CENTER);
					taskButton.setHorizontalTextPosition(SwingConstants.CENTER);
					taskButton.setMaximumSize(new Dimension(90, 20));
					((TaskButton) taskButton).setMenuBar(((ConsolidatedPanel) taskPanel).getTaskMenu());
					taskButton.addActionListener(new ActionListener()
					{
						public void actionPerformed(ActionEvent e)
						{
							taskButton_actionPerformed(e);
						}
					});
					jPanel_Icon.add(taskButton);

					Dimension dim = new Dimension(userTask.getInt("KEY_WIDTH"), userTask.getInt("KEY_HEIGHT"));
				// Task Title
					JLabel label = new JLabel();
					label.setFont(TahomaB12);
					label.setText(userTask.getString("KEY_TITLE"));
					label.setBorder(BorderFactory.createEtchedBorder());
					jPanel_Assign.add(label, new XYConstraints(0, xpnt, dim.width, 24));
					xpnt += 26;

				// Task Panel
					taskPanel.setBorder(BorderFactory.createEtchedBorder());
					taskPanel.setMaximumSize(dim);
					jPanel_Assign.add(taskPanel, new XYConstraints(0, xpnt, dim.width, dim.height));

					xpnt += dim.height + 2;
				}
				userTask.next();
			}
			userTask.close();
			setJMenuBar(jMenuBar);
		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
			ex.printStackTrace();
		}
		Functions.setCursorNormal();
	}

	private void jbInit() throws Exception
	{
		setTitle("Consolidated Task");
		setBounds(0, 0, 900, 640);
		setClosable(true);
		setIconifiable(true);
		setMaximizable(true);
		setResizable(true);

//======Menu Components
		//MenuBar Components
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
		jMenuBar.jFile_Close.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jFile_Close_actionPerformed(e);
			}
		});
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
		jMenuBar.jEdit_Delete.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jEdit_Delete_actionPerformed(e);
			}
		});

	//ToolBar Components
		jToolBar.tbSave.setEnabled(false);
		jToolBar.setAction(jToolBar.tbClose,		jMenuBar.jFile_Close, true);
		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print, true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save, false);
		jToolBar.setAction(jToolBar.tbReset,		jMenuBar.jEdit_Reset, false);
		jToolBar.setAction(jToolBar.tbAdd, 			jMenuBar.jEdit_Add, false);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert, false);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete, false);
		jToolBar.setAction(jToolBar.tbDelete, 		jMenuBar.jEdit_Delete, false);

		jNewRecord.setIcon(new ImageIcon(getClass().getResource("/mics/resources/toolbars/new.gif")));
		jNewRecord.setVisible(false);
		Functions.setToolBar(getClass(), jInq_Code, "Search Customer Code", jmInq_Code, "inquire.gif", true);
		jInq_Code.addMouseListener(new IconBox());
		jInq_Code.setPreferredSize(new Dimension(20, 20));

		jmInq_Code.setEnabled(true);
		jmInq_Code.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				Inq_Code();
			}
		});

// Components
		fL_Top.setAlignment(FlowLayout.LEFT);
		jPanel_Top.setLayout(fL_Top);
		jPanel_Top.setBorder(BorderFactory.createEtchedBorder());
		jL_Code.setFont(Tahoma11);
		jL_Code.setText("Account Number :");
		jTF_Code.setFont(Tahoma11Bold);
		jTF_Code.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_Code.setPreferredSize(new Dimension(80, 21));
		jTF_Code.addKeyListener(new KeyAdapter()
		{
			public void keyPressed(KeyEvent e)
			{
				jTF_Code_keyPressed(e);
			}
		});
		jTF_Code.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jTF_Code_actionPerformed(e);
			}
		});

		jPanel_Main.setLayout(brdL_Menu);
		jPanel_Body.setLayout(brdL_Body);
		jPanel_Menu.setBorder(BorderFactory.createEtchedBorder());
		jPanel_Menu.setLayout(bdrL_Menu);
		jPanel_Task.setBorder(BorderFactory.createLineBorder(Color.black));
		jPanel_Task.setLayout(borderLayout1);
		verticalFlowLayout1.setAlignment(VerticalFlowLayout.MIDDLE);
		jPanel_Assign.setLayout(xYLayout1);
		jPanel_Icon.setLayout(verticalFlowLayout2);
		jL_MenuTitle.setBackground(Color.blue);
		jL_MenuTitle.setFont(new java.awt.Font("Tahoma", Font.BOLD, 11));
		jL_MenuTitle.setForeground(Color.white);
		jL_MenuTitle.setAlignmentY((float) 0.0);
		jL_MenuTitle.setBorder(BorderFactory.createEtchedBorder());
		jL_MenuTitle.setMaximumSize(new Dimension(90, 20));
		jL_MenuTitle.setHorizontalAlignment(SwingConstants.CENTER);
		jL_MenuTitle.setHorizontalTextPosition(SwingConstants.CENTER);
		jL_MenuTitle.setText("Running Tasks");
		jPanel_Top.add(jL_Code);
		jPanel_Top.add(jTF_Code);
		jPanel_Top.add(jInq_Code);
		jPanel_Main.add(jPanel_Top, BorderLayout.NORTH);
		jPanel_Main.add(jPanel_Body, BorderLayout.CENTER);
		jPanel_Body.add(jPanel_Menu, BorderLayout.WEST);
		jPanel_Body.add(jPanel_Task, BorderLayout.CENTER);
		jPanel_Task.add(jSP_Task, BorderLayout.CENTER);
		jSPane_Menu.getViewport().add(jPanel_Icon);
		jSP_Task.getViewport().add(jPanel_Assign);
		jPanel_Icon.add(jL_MenuTitle);
		jPanel_Menu.add(jSPane_Menu, BorderLayout.CENTER);

		getContentPane().add(jToolBar, BorderLayout.NORTH);
		getContentPane().add(jPanel_Main, BorderLayout.CENTER);
	}

	private void taskButton_actionPerformed(ActionEvent e)
	{
		jSP_Task.getVerticalScrollBar().setValue(((TaskButton) e.getSource()).getXPos());
		((TaskButton) e.getSource()).setTaskMenu(this);
	}

	private void jTF_Code_keyPressed(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_F2)
			Inq_Code();
	}

	private void Inq_Code()
	{
		QueryDialog QFrame = new QueryDialog();
		QFrame.setCaption("Search Customer Code");
		QFrame.setQueryFile("CustomerMaster");
		QFrame.setReturnField("CS_CODE");
		if (QFrame.ExecuteQuery())
		{
			QFrame.show();
			if(QFrame.modalResult)
			{
				jTF_Code.requestFocus();
				jTF_Code.setText(QFrame.getReturnValue());
			}
		}
		QFrame.dispose();
	}

	private void jTF_Code_actionPerformed(ActionEvent e)
	{
		jTF_Code.setEnabled(false);
		jInq_Code.setEnabled(false);
		codeMonitor.setMenu(0, null);
		codeMonitor.setCode(getjTF_Code().getText(), System.currentTimeMillis());
	}

	public TBLabel getjInq_Code()
	{
		return jInq_Code;
	}

	public void jFile_Save_actionPerformed(ActionEvent e)
	{
		sendMenu(TBProp.tc_SAVE, e);
		jEdit_Reset_actionPerformed(e);
	}

	public void jFile_Print_actionPerformed(ActionEvent e)
	{}

	public void jFile_Close_actionPerformed(ActionEvent e)
	{
		codeMonitor.stopIt = true;
		doDefaultCloseAction();
	}

	public void jEdit_Reset_actionPerformed(ActionEvent e)
	{
		sendMenu(TBProp.tc_RESET, e);
		jTF_Code.setText("");
		jInq_Code.setEnabled(true);
		jTF_Code.setEnabled(true);
		jTF_Code.requestFocus();
	}

	public void jEdit_Add_actionPerformed(ActionEvent e)
	{
		sendMenu(TBProp.tc_ADD, e);
	}

	public void jEdit_Insert_actionPerformed(ActionEvent e)
	{
		sendMenu(TBProp.tc_INSERT, e);
	}

	public void jEdit_TabDelete_actionPerformed(ActionEvent e)
	{
		sendMenu(TBProp.tc_TABDELETE, e);
	}

	public void jEdit_Delete_actionPerformed(ActionEvent e)
	{
		sendMenu(TBProp.tc_DELETE, e);
	}
}
