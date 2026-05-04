package mics;

import javax.swing.JInternalFrame;
import tools.CodeMonitor;
import java.awt.event.ActionEvent;
import tools.MicsToolBar;
import tools.MicsMenuBar;
import javax.swing.JLabel;
import tools.NumberField;

public class TaskInFrame extends JInternalFrame
{
	public CodeMonitor	codeMonitor		= new CodeMonitor();
	public JLabel		jNewRecord		= new JLabel();
	public NumberField	jTF_Code		= new NumberField();

//Menu/Tool Bar
	public MicsMenuBar	jMenuBar;
	public MicsToolBar	jToolBar;

	public CodeMonitor getCodeMonitor()
	{
		return codeMonitor;
	}

	public void sendMenu(int prop, ActionEvent e)
	{
		codeMonitor.setMenu(prop, e);
		for (int x = 0; x < codeMonitor.callerCount; x++)
		{
			try
			{
				Thread.sleep(500);
			}
			catch (Exception ex)
			{}
		}
		codeMonitor.setMenu(0, null);
	}

	public MicsMenuBar getCMenuBar()
	{
		return jMenuBar;
	}

	public MicsToolBar getCToolBar()
	{
		return jToolBar;
	}

	public JLabel getNewRecord()
	{
		return jNewRecord;
	}

	public NumberField getjTF_Code()
	{
		return jTF_Code;
	}
}
