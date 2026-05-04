//-- Ok --//
package mics.Default;

import java.awt.*;
import javax.swing.*;
import tools.*;
import mics.*;

public class GLInterface extends TaskInFrame
{
	public GLInterface()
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
		getContentPane().add(new GLInterface_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("GL Interface Table");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 447, 300);
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
	}
}
