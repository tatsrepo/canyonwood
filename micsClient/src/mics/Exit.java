//-- Ok --//
package mics;

import javax.swing.*;
import tools.*;
import mics.*;

public class Exit extends TaskInFrame
{
	public Exit()
	{
		boolean result = false;
		try
		{
			ExitDialog eFrame = new ExitDialog();
			eFrame.show();
			result = eFrame.modalResult;
			eFrame.dispose();
			if (result)
			{
				for (int i = 0; i < Functions.getMICSMain().MICSVector.size(); i++)
					((JInternalFrame) Functions.getMICSMain().MICSVector.get(i)).doDefaultCloseAction();

				Functions.getMICSMain().updateLookAndFeel(Functions.getMICSMain().startLAF);
				Functions.getMICSMain().MICSVector.clear();
				Functions.getMICSMain().removeAll();
				repaint();
				if (!Functions.isApplet())
					System.exit(0);
				else
					Functions.getApplet().destroy();
			}
		}
		catch(Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}
}
