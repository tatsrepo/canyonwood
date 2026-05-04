//-- Ok --//
package mics.Default;

import java.awt.*;
import javax.swing.*;
import tools.*;
import mics.*;

public class EditReports extends TaskInFrame
{

	public EditReports()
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
		getContentPane().add(new EditReports_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Reports Table");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 673, 300);
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
	}
}
