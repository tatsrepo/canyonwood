//-- Ok --//
package mics.Edit;

import java.awt.*;
import mics.*;
import tools.*;

public class AgentMaster extends TaskInFrame
{
	public AgentMaster()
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
		getContentPane().add(new AgentMaster_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Agent Masterfile");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 470, 370);
		setClosable(true);
		setIconifiable(true);
		setMaximizable(true);
		setResizable(true);
	}
}
