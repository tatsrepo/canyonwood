//-- Ok --//
package mics.Default;

import java.awt.*;
import javax.swing.*;
import tools.*;
import mics.*;

public class EditSQLProc extends TaskInFrame
{
	public EditSQLProc()
	{
		Functions.setCursorBusy();
		try
		{
			jbInit();
		}
		catch(Exception e)
		{
			Functions.ErrorMessage(e.getMessage());
		}
		Functions.setCursorNormal();
	}

	private void jbInit() throws Exception
	{
		getContentPane().add(new EditSQLProc_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Edit SQL Procedures");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 545, 392);
		setClosable(true);
		setIconifiable(true);
		setMaximizable(true);
		setResizable(true);
	}
}
