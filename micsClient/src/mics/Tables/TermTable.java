//-- Ok --//
package mics.Tables;

import java.awt.*;
import javax.swing.*;
import tools.*;

public class TermTable extends JInternalFrame
{
	public TermTable()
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
		getContentPane().add(new TermTable_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Term Table");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 665, 293);
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
	}
}
