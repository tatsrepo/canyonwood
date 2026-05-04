//-- Ok --//
package mics.Default;

import java.awt.*;
import javax.swing.*;
import tools.*;
import mics.*;

public class EditSQLView extends TaskInFrame
{
	public EditSQLView()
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
		getContentPane().add(new EditSQLView_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Edit SQL Views");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 600, 300);
		setClosable(true);
		setIconifiable(true);
		setMaximizable(true);
		setResizable(true);
	}
}
