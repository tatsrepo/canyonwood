// -- Ok --//
package mics.Default;

import java.awt.*;
import javax.swing.*;
import tools.*;
import mics.*;

public class PeriodsTable extends TaskInFrame
{
	public PeriodsTable()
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
		getContentPane().add(new PeriodsTable_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Periods Table");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 410, 305);
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
	}
}
