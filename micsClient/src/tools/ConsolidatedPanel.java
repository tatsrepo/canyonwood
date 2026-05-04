package tools;

import javax.swing.*;

public class ConsolidatedPanel extends JPanel
{
	public  MicsMenuBar		jMenuBar;
	public  String			title;

	public ConsolidatedPanel()
	{
		super();
	}

	public MicsMenuBar getTaskMenu()
	{
		return jMenuBar;
	}

	public String getTitle()
	{
		return title;
	}

	public void setTitle(String title)
	{
		this.title = title;
	}
}
