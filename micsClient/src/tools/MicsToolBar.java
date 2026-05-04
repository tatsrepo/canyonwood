package tools;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

public class MicsToolBar extends JToolBar
{
	static Font			Tahoma11		= new Font("Tahoma", 0, 11);

	public TBLabel		tbClose			= new TBLabel();
	public TBLabel		tbPrint			= new TBLabel();
	public TBLabel		tbSave			= new TBLabel();
	public TBLabel		tbReset			= new TBLabel();
	public TBLabel		tbAdd			= new TBLabel();
	public TBLabel		tbInsert		= new TBLabel();
	public TBLabel		tbDelete		= new TBLabel();
	public TBLabel		tbTabDelete		= new TBLabel();
	public TBLabel		tbRenum			= new TBLabel();
	public TBLabel		tbGen			= new TBLabel();
	public TBLabel		tbCancel		= new TBLabel();

	public MicsToolBar(int opt)
	{
		super();
		try
		{
			MouseAdapter this_MouseActions = new IconBox();

			if ((opt & TBProp.tc_CLOSE) != 0)
			{
				tbClose.addMouseListener(this_MouseActions);
				setToolBar(tbClose, "Close", "close.gif");
				add(tbClose);
			}

			if ((opt & TBProp.tc_PRINT) != 0)
			{
				tbPrint.addMouseListener(this_MouseActions);
				setToolBar(tbPrint, "Print", "print.gif");
				add(tbPrint);
			}

			if ((opt & TBProp.tc_RESET) != 0)
			{
				tbReset.addMouseListener(this_MouseActions);
				setToolBar(tbReset, "Reset Input", "reset.gif");
				add(tbReset);
			}

			if ((opt & TBProp.tc_SAVE) != 0)
			{
				tbSave.addMouseListener(this_MouseActions);
				setToolBar(tbSave, "Save Records", "save.gif");
				add(tbSave);
			}

			if ((opt & TBProp.tc_ADD) != 0)
			{
				tbAdd.addMouseListener(this_MouseActions);
				setToolBar(tbAdd, "Add Row", "add.gif");
				add(tbAdd);
			}

			if ((opt & TBProp.tc_INSERT) != 0)
			{
				tbInsert.addMouseListener(this_MouseActions);
				setToolBar(tbInsert, "Insert Row", "insert.gif");
				add(tbInsert);
			}

			if ((opt & TBProp.tc_TABDELETE) != 0)
			{
				tbTabDelete.addMouseListener(this_MouseActions);
				setToolBar(tbTabDelete, "Delete Row", "tabdelete.gif");
				add(tbTabDelete);
			}

			if ((opt & TBProp.tc_DELETE) != 0)
			{
				tbDelete.addMouseListener(this_MouseActions);
				setToolBar(tbDelete, "Delete Record", "delete.gif");
				add(tbDelete);
			}

			if ((opt & TBProp.tc_RENUM) != 0)
			{
				tbRenum.addMouseListener(this_MouseActions);
				setToolBar(tbRenum, "Resequence", "renum.gif");
				add(tbRenum);
			}

			if ((opt & TBProp.tc_GEN) != 0)
			{
				tbGen.addMouseListener(this_MouseActions);
				setToolBar(tbGen, "Generate SQL", "generate.gif");
				add(tbGen);
			}

			if ((opt & TBProp.tc_CANCEL) != 0)
			{
				tbCancel.addMouseListener(this_MouseActions);
				setToolBar(tbCancel, "Cancel Record", "cancel.gif");
				add(tbCancel);
			}

			setFont(Tahoma11);
			setFloatable(false);
		}
		catch (Exception ex)
		{
			JOptionPane.showConfirmDialog(null, ex.getMessage(), "ToolBar Error", JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE);
		}
	}

	public void setToolBar(TBLabel tbar, String tipText, String gif) throws Exception
	{
		tbar.setMaximumSize(new Dimension(25, 25));
		tbar.setMinimumSize(new Dimension(16, 16));
		tbar.setPreferredSize(new Dimension(25, 25));
		tbar.setHorizontalAlignment(SwingConstants.CENTER);
		tbar.setHorizontalTextPosition(SwingConstants.CENTER);
		tbar.setToolTipText(tipText);
		tbar.setIcon(new ImageIcon(getClass().getResource("/mics/resources/toolbars/" + gif)));
	}

	public void setAction(TBLabel label, JMenuItem menuItem)
	{
		label.setAction(menuItem);
	}

	public void setAction(TBLabel label, JMenuItem menuItem, boolean enable)
	{
		label.setAction(menuItem);
		label.setEnabled(enable);
	}
}
