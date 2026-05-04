package tools;

import javax.swing.*;

public class TBLabel extends JLabel
{
	private JMenuItem	actionCommand;

	public TBLabel()
	{
		super();
	}

	public void setAction(JMenuItem	actioncommand)
	{
		actionCommand = actioncommand;
	}

	public JMenuItem getAction()
	{
		return actionCommand;
	}
}
