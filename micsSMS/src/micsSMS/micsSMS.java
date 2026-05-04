package micsSMS;

import javax.microedition.lcdui.*;
import javax.microedition.midlet.*;

public class micsSMS extends MIDlet implements CommandListener
{
	Display					display;
	static micsSMS			instance;
	micsSMSForm				smsForm;

	public micsSMS()
	{
		instance = this;
		smsForm = new micsSMSForm();
	}

	public void startApp()
	{
		Display.getDisplay(this).setCurrent(smsForm);
	}

	public void pauseApp()
	{}

	public void destroyApp(boolean unconditional)
	{
		smsForm = null;
	}

	public static void quit()
	{
		instance.destroyApp(true);
		instance.notifyDestroyed();
		instance = null;
	}

	public void commandAction(Command c, Displayable s)
	{
		try
		{
			if (c.getCommandType() == Command.EXIT)
			{
				destroyApp(false);
				notifyDestroyed();
			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}
}
