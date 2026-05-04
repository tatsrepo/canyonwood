package mics.Edit;

import java.awt.*;
import javax.swing.*;
import tools.*;
import mics.*;

public class AccountChart extends TaskInFrame
{
	public AccountChart()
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
		getContentPane().add(new AccountChart_Panel(new Boolean("false"), this), BorderLayout.CENTER);
		setTitle("Chart of Accounts");
		Dimension dim = Functions.getFrameDim(getClass().getName().substring(5));
		setBounds(0, 0, dim.width, dim.height);
//		setBounds(0, 0, 476, 390);
		setClosable(true);
		setIconifiable(true);
		setMaximizable(true);
		setResizable(true);
	}
}
