package tools;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

public class MicsMenuBar extends JMenuBar
{
	static Font			Tahoma11		= new Font("Tahoma", 0, 11);

	public JMenu		jFileMenu		= new JMenu();
	public JMenu		jEditMenu		= new JMenu();

	public JMenuItem	jFile_Save		= new JMenuItem();
	public JMenuItem	jFile_Print		= new JMenuItem();
	public JMenuItem	jFile_Close		= new JMenuItem();
	public JMenuItem	jEdit_Reset		= new JMenuItem();	
	public JMenuItem	jEdit_Add		= new JMenuItem();
	public JMenuItem	jEdit_Insert	= new JMenuItem();
	public JMenuItem	jEdit_TabDelete	= new JMenuItem();
	public JMenuItem	jEdit_Delete	= new JMenuItem();
	public JMenuItem	jEdit_Renum		= new JMenuItem();
	public JMenuItem	jEdit_Gen		= new JMenuItem();	
	public JMenuItem	jEdit_Cancel	= new JMenuItem();	
	
	public MicsMenuBar(int opt)
	{
		super();
		
		if ((opt & TBProp.tc_SAVE) != 0)
		{
			jFile_Save.setFont(Tahoma11);
			jFile_Save.setEnabled(false);
			jFile_Save.setMnemonic('S');
			jFile_Save.setText("Save Records");
			jFile_Save.setAccelerator(KeyStroke.getKeyStroke((char) KeyEvent.VK_S, InputEvent.CTRL_MASK));
		}

		if ((opt & TBProp.tc_PRINT) != 0)
		{
			jFile_Print.setFont(Tahoma11);
			jFile_Print.setMnemonic('P');
			jFile_Print.setText("Print File");
			jFile_Print.setAccelerator(KeyStroke.getKeyStroke((char) KeyEvent.VK_P, InputEvent.CTRL_MASK));
		}

		if ((opt & TBProp.tc_CLOSE) != 0)
		{
			jFile_Close.setFont(Tahoma11);
			jFile_Close.setMnemonic('C');
			jFile_Close.setText("Close");
			jFile_Close.setAccelerator(KeyStroke.getKeyStroke((char) KeyEvent.VK_F4, InputEvent.CTRL_MASK));
		}
		
		if ((opt & TBProp.tc_RESET) != 0)
		{
			jEdit_Reset.setFont(Tahoma11);
			jEdit_Reset.setMnemonic('R');
			jEdit_Reset.setText("Reset Input");
			jEdit_Reset.setAccelerator(KeyStroke.getKeyStroke((char) KeyEvent.VK_R, InputEvent.CTRL_MASK));
		}

		if ((opt & TBProp.tc_ADD) != 0)
		{
			jEdit_Add.setFont(Tahoma11);
			jEdit_Add.setMnemonic('A');
			jEdit_Add.setText("Add Row");
			jEdit_Add.setAccelerator(KeyStroke.getKeyStroke((char) KeyEvent.VK_N, InputEvent.CTRL_MASK));
		}

		if ((opt & TBProp.tc_INSERT) != 0)
		{
			jEdit_Insert.setFont(Tahoma11);
			jEdit_Insert.setMnemonic('I');
			jEdit_Insert.setText("Insert Row");
			jEdit_Insert.setAccelerator(KeyStroke.getKeyStroke((char) KeyEvent.VK_INSERT, InputEvent.CTRL_MASK));
		}

		if ((opt & TBProp.tc_TABDELETE) != 0)
		{
			jEdit_TabDelete.setFont(Tahoma11);
			jEdit_TabDelete.setMnemonic('D');
			jEdit_TabDelete.setText("Delete Row");
			jEdit_TabDelete.setAccelerator(KeyStroke.getKeyStroke((char) KeyEvent.VK_DELETE, InputEvent.CTRL_MASK));
		}

		if ((opt & TBProp.tc_DELETE) != 0)
		{
			jEdit_Delete.setFont(Tahoma11);
			jEdit_Delete.setMnemonic('D');
			jEdit_Delete.setText("Delete Record");
			jEdit_Delete.setAccelerator(KeyStroke.getKeyStroke((char) KeyEvent.VK_DELETE, InputEvent.CTRL_MASK));
		}

		if ((opt & TBProp.tc_RENUM) != 0)
		{
			jEdit_Renum.setFont(Tahoma11);
			jEdit_Renum.setMnemonic('R');
			jEdit_Renum.setText("Resequence");
			jEdit_Renum.setAccelerator(KeyStroke.getKeyStroke((char) KeyEvent.VK_R, InputEvent.CTRL_MASK));
		}

		if ((opt & TBProp.tc_GEN) != 0)
		{
			jEdit_Gen.setFont(Tahoma11);
			jEdit_Gen.setMnemonic('G');
			jEdit_Gen.setText("Generate SQL");
			jEdit_Gen.setAccelerator(KeyStroke.getKeyStroke((char) KeyEvent.VK_G, InputEvent.CTRL_MASK));
		}

		if ((opt & TBProp.tc_CANCEL) != 0)
		{
			jEdit_Cancel.setFont(Tahoma11);
			jEdit_Cancel.setMnemonic('G');
			jEdit_Cancel.setText("Cancel Record");
		}

		if ((opt & TBProp.tc_SAVE) != 0 || (opt & TBProp.tc_PRINT) != 0 || (opt & TBProp.tc_CLOSE) != 0)
		{
			jFileMenu.setFont(Tahoma11);
			jFileMenu.setMnemonic('F');
			jFileMenu.setText("File");
			add(jFileMenu);
			if ((opt & TBProp.tc_SAVE) != 0)
				jFileMenu.add(jFile_Save);
			if ((opt & TBProp.tc_PRINT) != 0)
				jFileMenu.add(jFile_Print);
			if ((opt & TBProp.tc_CLOSE) != 0)
			{
				jFileMenu.addSeparator();
				jFileMenu.add(jFile_Close);
			}
		}
		
		if ((opt & TBProp.tc_RESET) != 0 || (opt & TBProp.tc_ADD) != 0 || (opt & TBProp.tc_INSERT) != 0 || (opt & TBProp.tc_TABDELETE) != 0 || (opt & TBProp.tc_DELETE) != 0 || (opt & TBProp.tc_RENUM) != 0 || (opt & TBProp.tc_GEN) != 0 || (opt & TBProp.tc_CANCEL) != 0)
		{
			jEditMenu.setFont(Tahoma11);
			jEditMenu.setMnemonic('E');
			jEditMenu.setText("Edit");
			add(jEditMenu);
			
			if ((opt & TBProp.tc_RESET) != 0)
			{
				jEditMenu.add(jEdit_Reset);
				jEditMenu.addSeparator();
			}
			if ((opt & TBProp.tc_ADD) != 0)
				jEditMenu.add(jEdit_Add);
			if ((opt & TBProp.tc_INSERT) != 0)
				jEditMenu.add(jEdit_Insert);
			if ((opt & TBProp.tc_DELETE) != 0)
				jEditMenu.add(jEdit_Delete);
			if ((opt & TBProp.tc_TABDELETE) != 0)
				jEditMenu.add(jEdit_TabDelete);
			if ((opt & TBProp.tc_RENUM) != 0)
			{
				jEditMenu.addSeparator();
				jEditMenu.add(jEdit_Renum);
			}
			if ((opt & TBProp.tc_GEN) != 0)
			{
				jEditMenu.addSeparator();
				jEditMenu.add(jEdit_Gen);
			}

			if ((opt & TBProp.tc_CANCEL) != 0)
			{
				jEditMenu.addSeparator();
				jEditMenu.add(jEdit_Cancel);
			}
		}
	}
}
