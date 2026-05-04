package tools;

import javax.swing.*;

public class TaskButton extends JButton
{
	int				xPos;
	MicsMenuBar		menuBar;

	public TaskButton(int xpos)
	{
		super();
		xPos = xpos;
	}

	public int getXPos()
	{
		return xPos;
	}

	public void setMenuBar(MicsMenuBar menubar)
	{
		menuBar = menubar;
	}

	public void setTaskMenu(JInternalFrame frame)
	{
		frame.setJMenuBar(menuBar);
	}

	public MicsMenuBar getMenuBar()
	{
		return menuBar;
	}
}
