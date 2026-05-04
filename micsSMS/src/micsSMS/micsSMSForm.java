package micsSMS;

import javax.microedition.lcdui.*;

public class micsSMSForm extends Form
{
	 TextField txF_Message = new TextField("", "", 15, TextField.ANY);
	 javax.microedition.lcdui.Command cmdSend = new Command("Send", "", Command.SCREEN, 1);

	 public micsSMSForm()
	 {
		  super("MICS Messaging System");
		  setCommandListener(new CommandListener()
		  {
			   public void commandAction(Command c, Displayable d)
			   {
					if ( c.getCommandType() == Command.EXIT )
						 micsSMS.quit();
			   }
		  });
		  try
		  {
			   jbInit();
		  }
		  catch (Exception e)
		  {
			   e.printStackTrace();
		  }
	 }

	 private void jbInit() throws Exception
	 {
		  txF_Message.setLabel("Message");
		  append(txF_Message);
		  addCommand(new Command("Send", Command.BACK, 1));
		  addCommand(new Command("Exit", Command.EXIT, 1));
		  addCommand(cmdSend);
		  txF_Message.setPreferredSize(-1, -1);
		  txF_Message.setString("Test");
	 }
}
