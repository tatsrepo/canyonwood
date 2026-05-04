//-- Ok --//
package mics.Default;

import java.awt.*;
import javax.swing.*;
import tools.*;
import mics.*;

public class LastNumbers extends TaskInFrame
{
	public LastNumbers()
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
		getContentPane().add(new LastNumbers_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Last Numbers");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 522, 300);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
		setResizable(true);
	}
}
