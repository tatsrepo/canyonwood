package mics.Edit;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import tools.*;

public class CustomerMaster extends  mics.TaskInFrame
{
	static Font				Tahoma10		= new Font("Tahoma", Font.PLAIN, 10);
	static Font				Tahoma11		= new Font("Tahoma", Font.PLAIN, 11);
	static Font				Tahoma11Bold	= new Font("Tahoma", Font.BOLD, 11);

//Body
	private JPanel			jPanel_Body		= new JPanel();
	private BorderLayout	brdL_Body		= new BorderLayout();

	private JTabbedPane		jTabbedPane		= new JTabbedPane();

	private JPanel			jPanel_Head		= new JPanel();
	private FlowLayout		fL_Head			= new FlowLayout();

	private JLabel			jL_Code			= new JLabel();
	private JMenuItem		jmInq_Code		= new JMenuItem();
	private TBLabel			jInq_Code		= new TBLabel();

	public CustomerMaster()
	{
		Functions.setCursorBusy();
		try
		{
			jbInit();
		}
		catch(Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
		Functions.setCursorNormal();
	}

	private void jbInit() throws Exception
	{
		jMenuBar = new MicsMenuBar(TBProp.tc_CLOSE | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE | TBProp.tc_DELETE);
		jToolBar = new MicsToolBar(TBProp.tc_CLOSE | TBProp.tc_PRINT | TBProp.tc_RESET | TBProp.tc_SAVE | TBProp.tc_ADD | TBProp.tc_INSERT | TBProp.tc_TABDELETE | TBProp.tc_DELETE);

		setTitle("Buyer's Information");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(7));
		setBounds(0, 0, dim.width, dim.height);
		setBounds(0, 0, 860, 640);
		setJMenuBar(jMenuBar);
		setClosable(true);
		setIconifiable(true);
		setMaximizable(true);
		setResizable(true);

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
		jToolBar.setAction(jToolBar.tbClose,		jMenuBar.jFile_Close,		true);
		jToolBar.setAction(jToolBar.tbPrint,		jMenuBar.jFile_Print,		true);
		jToolBar.setAction(jToolBar.tbSave,			jMenuBar.jFile_Save,		false);
		jToolBar.setAction(jToolBar.tbReset,		jMenuBar.jEdit_Reset,		false);
		jToolBar.setAction(jToolBar.tbAdd,			jMenuBar.jEdit_Add,			false);
		jToolBar.setAction(jToolBar.tbInsert,		jMenuBar.jEdit_Insert,		false);
		jToolBar.setAction(jToolBar.tbTabDelete,	jMenuBar.jEdit_TabDelete,	false);
		jToolBar.setAction(jToolBar.tbDelete,		jMenuBar.jEdit_Delete,		false);

		jNewRecord.setIcon(new ImageIcon(getClass().getResource("/mics/resources/toolbars/new.gif")));
		jNewRecord.setVisible(false);
		Functions.setToolBar(getClass(), jInq_Code, "Search Customer Code", jmInq_Code, "inquire.gif", true );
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

//Components
		jPanel_Body.setLayout(brdL_Body);

		fL_Head.setAlignment(FlowLayout.LEFT);
		jPanel_Head.setLayout(fL_Head);
		jPanel_Head.setBorder(BorderFactory.createEtchedBorder());

		jL_Code.setFont(Tahoma11Bold);
		jL_Code.setText("Account Number :");
		jTF_Code.setFont(Tahoma11Bold);
		jTF_Code.setPreferredSize(new Dimension(100, 20));
		jTF_Code.setBorder(BorderFactory.createLoweredBevelBorder());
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

		jPanel_Head.add(jL_Code);
		jPanel_Head.add(jTF_Code);
		jPanel_Head.add(jInq_Code);
		jPanel_Head.add(jNewRecord);
		jPanel_Body.add(jPanel_Head, BorderLayout.NORTH);
		jPanel_Body.add(jTabbedPane, BorderLayout.CENTER);

		jTabbedPane.setEnabled(false);
		jTabbedPane.add(new CustomerMaster_Panel_1(new Boolean("false"), this), "Buyer's Information");
		jTabbedPane.add(new CustomerMaster_Panel_2(new Boolean("false"), this), "Reservations");

		getContentPane().add(jToolBar, BorderLayout.NORTH);
		getContentPane().add(jPanel_Body, BorderLayout.CENTER);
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
		jTabbedPane.setEnabled(true);
		Functions.enablePanel(jTabbedPane.getComponents());
		codeMonitor.setMenu(0, null);
		codeMonitor.setCode(getjTF_Code().getText(), System.currentTimeMillis());
	}

	public JTabbedPane getjTabbedPane()
	{
		return jTabbedPane;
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
	{
		Functions.printReport("repCustomerMaster");
	}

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
		jTabbedPane.setEnabled(false);
		jTabbedPane.setSelectedIndex(0);
		Functions.disablePanel(jTabbedPane.getComponents());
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
