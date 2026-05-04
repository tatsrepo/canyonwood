//-- Ok --//
package mics.Tables;

import java.awt.*;
import javax.swing.*;
import tools.*;

public class TableCodes extends JInternalFrame
{
	public TableCodes()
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
		getContentPane().add(new TableCodes_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Table Code Maintenance");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 500, 310);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
		setResizable(true);
	}
}
