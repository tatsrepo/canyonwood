//-- Ok --//
package mics.Default;

import java.awt.*;
import mics.*;
import tools.*;

public class UserProfile extends TaskInFrame
{
	public UserProfile()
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
		getContentPane().add(new UserProfile_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("User Profile");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 685, 475);
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
	}
}
