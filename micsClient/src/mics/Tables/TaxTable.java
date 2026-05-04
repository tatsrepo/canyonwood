//-- Ok --//
package mics.Tables;

import java.awt.*;
import javax.swing.*;
import tools.*;

public class TaxTable extends JInternalFrame
{
	public TaxTable()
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
		getContentPane().add(new TaxTable_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Tax Table");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 575, 300);
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
	}
}
