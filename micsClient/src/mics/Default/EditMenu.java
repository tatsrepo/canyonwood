//-- Ok --//
package mics.Default;

import java.awt.*;
import javax.swing.*;
import tools.*;
import mics.*;

public class EditMenu extends TaskInFrame
{
	public EditMenu()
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
		getContentPane().add(new EditMenu_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Edit Menu");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 966, 473);
		setClosable(true);
		setIconifiable(true);
		setMaximizable(true);
		setResizable(true);
	}
}
