//-- Ok --//
package mics.Tables;

import java.awt.*;
import javax.swing.*;
import tools.*;

public class MessageCodes extends JInternalFrame
{
	public MessageCodes()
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
		getContentPane().add(new MessageCodes_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Message Codes");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 383, 293);
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
	}
}
