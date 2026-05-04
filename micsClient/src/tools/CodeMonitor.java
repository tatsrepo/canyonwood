package tools;

import java.awt.event.ActionEvent;

public class CodeMonitor
{
	public	int			callerCount	= 0;
	public 	boolean		stopIt		= false;
	private	int			menu		= 0;
	private	ActionEvent	action;
	private	String		code		= "";
	private	long 		when		= 0L;

	public synchronized void callerInc()
	{
		callerCount++;
	}

	public synchronized void callerDec()
	{
		callerCount--;
	}

	public synchronized boolean getStop()
	{
		return stopIt;
	}

	public synchronized Object[] getMenu()
	{
		notifyAll();
		return new Object[] {(Object) new Integer(menu), (Object) action};
	}

	public synchronized void setMenu(int value, ActionEvent act)
	{
		menu = value;
		action = act;
		notifyAll();
	}

	public synchronized Object[] getCode()
	{
		notifyAll();
		return new Object[] {(Object) new String(code), (Object) new Long(when)};
	}

	public synchronized void setCode(String value, long whenC)
	{
		code = value;
		when = whenC;
		notifyAll();
	}
}
