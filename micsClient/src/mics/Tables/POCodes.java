//-- Ok --//
package mics.Tables;

import java.awt.*;
import javax.swing.*;
import tools.*;

public class POCodes extends JInternalFrame
{
	public POCodes()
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
		getContentPane().add(new POCodes_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Purchase Order Codes");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 710, 290);
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
	}
}
