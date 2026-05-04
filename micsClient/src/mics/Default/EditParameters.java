//-- Ok --//
package mics.Default;

import java.awt.*;
import javax.swing.*;
import tools.*;
import mics.*;

public class EditParameters extends TaskInFrame
{
	public EditParameters()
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
		getContentPane().add(new EditParameters_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Edit Parameter Table");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 560, 300);
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
	}
}
