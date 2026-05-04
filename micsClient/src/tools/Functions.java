package tools;

import java.awt.*;
import java.awt.event.*;
import java.lang.reflect.*;
import java.util.*;

import javax.swing.*;

import com.borland.dx.dataset.*;
import mics.*;
import micsClient.*;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.File;
import datafiles.MenuLib;

public class Functions
{
	static Cursor				wait_Cursor			= new Cursor(Cursor.WAIT_CURSOR);
	static Cursor				normal_Cursor		= new Cursor(Cursor.DEFAULT_CURSOR);
	static MICSMain				micsMain;
	static TableDataSet			ResourceFile		= new TableDataSet();
	static Font					Tahoma11			= new Font("Tahoma", 0, 11);

	static String				HostName			= "evo";
	static String				DSName				= "MICS3Java";
	static String				URLWebPage			= "http://evo:8080/micsWebPage/index.jsp";
	static MICSMainApplet		micsApplet;

	// Global
	static String				gUSER_ID;
	static int					gUSER_LEVEL;
	static String				gUSER_NAME;
	static String				gUSER_DEPT;
	static String				gUSER_COMP;

	public static void setCursorBusy()
	{
		if (!isApplet())
			getMICSMain().getMICSFrame().setCursor(wait_Cursor);
	}

	public static void setCursorNormal()
	{
		if (!isApplet())
			getMICSMain().getMICSFrame().setCursor(normal_Cursor);
	}

	public static void setMICSMain(MICSMain micsmain)
	{
		micsMain = micsmain;
	}

	public static MICSMain getMICSMain()
	{
		return micsMain;
	}

	public static void setUSER_ID(String user_id)
	{
		gUSER_ID = user_id;
	}

	public static String getUSER_ID()
	{
		return gUSER_ID;
	}

	public static void setUSER_LEVEL(int user_level)
	{
		gUSER_LEVEL = user_level;
	}

	public static int getUSER_LEVEL()
	{
		return gUSER_LEVEL;
	}

	public static void setUSER_NAME(String user_name)
	{
		gUSER_NAME = user_name;
	}

	public static String getUSER_NAME()
	{
		return gUSER_NAME;
	}

	public static void setUSER_DEPT(String user_dept)
	{
		gUSER_DEPT = user_dept;
	}

	public static String getUSER_DEPT()
	{
		return gUSER_DEPT;
	}

	public static void setUSER_COMP(String user_comp)
	{
		gUSER_COMP = user_comp;
	}

	public static String getUSER_COMP()
	{
		return gUSER_COMP;
	}

	public static void setHostName(String hostname)
	{
		HostName = hostname;
	}

	public static String getHostName()
	{
		return HostName;
	}

	public static void setDSName(String dsName)
	{
		DSName = dsName;
	}

	public static String getDSName()
	{
		return DSName;
	}

	public static String getURL()
	{
		return HostName + "/" + DSName;
	}

	public static void setApplet(MICSMainApplet applet)
	{
		micsApplet = applet;
	}

	public static MICSMainApplet getApplet()
	{
		return micsApplet;
	}

	public static void setWebURL(String url)
	{
		URLWebPage = url;
	}

	public static String getWebURL()
	{
		return URLWebPage;
	}

	public static File createTempFile(String fname, String ext) throws IOException
	{
		File file;

		String path = System.getProperty("java.io.tmpdir");
		int count = 0;

		for (file = new File(path + fname + count++ +"." + ext); file.exists(); file = new File(path + fname + count++ +"." + ext));
		(new FileOutputStream(file)).close();

		return file;
	}

	public static boolean isApplet()
	{
		return (micsApplet != null);
	}

	public static boolean checkPassword(char[] pswd1, char[] pswd2)
	{
		if (pswd1.length != pswd2.length)
			return false;

		String p1 = new String(pswd1).toUpperCase();
		p1 = CodePswd(p1);
		String p2 = new String(pswd2).toUpperCase();
		return p1.equals(p2);
	}

	public static String CodePswd(String pswd)
	{
		char res;
		StringBuffer RetPswd = new StringBuffer(pswd.length());

		for (int i = 0; i < pswd.length(); i++)
		{
			res = pswd.charAt(i);
			res ^= 22;
			RetPswd.append(res);
		}
		return RetPswd.substring(0);
	}


	public static void setToolBar(Class pClass, TBLabel tbar, String tipText, JMenuItem menu, String gif, boolean enabled) throws Exception
	{
		tbar.setAction(menu);
		tbar.setMaximumSize(new Dimension(25, 25));
		tbar.setMinimumSize(new Dimension(16, 16));
		tbar.setPreferredSize(new Dimension(25, 25));
		tbar.setHorizontalAlignment(SwingConstants.CENTER);
		tbar.setHorizontalTextPosition(SwingConstants.CENTER);
		tbar.setToolTipText(tipText);
		tbar.setIcon(new ImageIcon(pClass.getResource("/mics/resources/toolbars/" + gif)));
		tbar.setEnabled(enabled);
	}

	public static boolean ErrorMessage(String msg)
	{
		JOptionPane.showConfirmDialog(null, msg, "Error", JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE);
		return false;
	}

	public static int ConfirmMessage(String title, String msg, int options)
	{
		int ans = JOptionPane.showConfirmDialog(null, msg, "Confirm Action " + title, options, JOptionPane.QUESTION_MESSAGE) ;
		return ans;
	}

	public static boolean LastNoErrMessage(String msg)
	{
		JOptionPane.showConfirmDialog(null, msg, "Last Number Error", JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE) ;
		return false;
	}

	public static void disablePanel(JPanel jPanel)
	{
		Component[] children = jPanel.getComponents();
		for (int i = 0; i < children.length; i++)
		{
			children[i].setEnabled(false);
			if ((children[i] instanceof Component))
				disablePanel(((Container) children[i]).getComponents());
		}
	}

	public static void disablePanel(Component[] comp)
	{
		for (int i = 0; i < comp.length; i++)
		{
			comp[i].setEnabled(false);
			if ((comp[i] instanceof Component))
				disablePanel(((Container) comp[i]).getComponents());
		}
	}

	public static void enablePanel(JPanel jPanel)
	{
		Component[] children = jPanel.getComponents();
		for (int i = 0; i < children.length; i++)
		{
			children[i].setEnabled(true);
			if ((children[i] instanceof Component))
				enablePanel(((Container) children[i]).getComponents());
		}
	}

	public static void enablePanel(Component[] comp)
	{
		for (int i = 0; i < comp.length; i++)
		{
			comp[i].setEnabled(true);
			if ((comp[i] instanceof Component))
				enablePanel(((Container) comp[i]).getComponents());
		}
	}

	public static String getParamValue(String param)
	{
		TableDataSet ParameterFile = new TableDataSet();

		String	retValue = "";

		ClientProvider ParameterFile_Provider = new ClientProvider("select SET_VALUE from ParameterFile where SET_NAME = '" + param + "'", null);
		ParameterFile.setProvider(ParameterFile_Provider);
		ParameterFile.open();
		if (ParameterFile.inBounds())
			retValue = ParameterFile.getString("SET_VALUE").trim();
		else
			ErrorMessage("Cannot find value for " + param);

		ParameterFile.close();
		return retValue;
	}

	public static boolean CheckPeriods(TableDataSet periodtable)
	{
		boolean err = false;

		if (!periodtable.inBounds())
			err = ErrorMessage("Invalid Date! Not in Periods Table!");
		else if (periodtable.getString("OP_STA").equals("*"))
			err = ErrorMessage("Date not open to entry!");
		else if (periodtable.getString("OP_STA").equals("C"))
			err = ErrorMessage("Period already closed!");

		return err;
	}

	public static String DateToString(long ctime)
	{
		Calendar calendar = Calendar.getInstance();
		calendar.clear();
		calendar.setTimeInMillis(ctime);

		return	new Integer(calendar.get(Calendar.MONTH) - 1).toString() + "/" +
				new Integer(calendar.get(Calendar.DAY_OF_MONTH)).toString() + "/" +
				new Integer(calendar.get(Calendar.YEAR)).toString();
	}


	public static void printReport(String repName)
	{
		String rName = getParamValue(repName);
		if (repName.length() == 0)
			ErrorMessage("Parameter " + repName + " not defined!");
		else
			getMICSMain().setMICSModule(new ReportFrame(rName));
	}

	public static void createMenus()
	{
		JMenu		MICSMenu		= null;
		JMenuItem	MICSMenuItem	= null;

		String		SQLQuery;

		getMICSMain().menuBar.setBorder(BorderFactory.createEtchedBorder());
		getMICSMain().menuBar.getAccessibleContext().setAccessibleName("Main Menu");

		SQLQuery  = "select PROG_NUM, PROG_NAME, PROG_MOD, PROG_SCUT, PROG_LEVEL, PROG_TYPE, PROG_PARAM, PROG_SEP from ResourceFile";
		if (gUSER_LEVEL != 1)
		{
			SQLQuery += " where PROG_REQ = 1 union" +
				" select PROG_NUM, PROG_NAME, PROG_MOD, PROG_SCUT, PROG_LEVEL, PROG_TYPE, PROG_PARAM, PROG_SEP" +
				" from ResourceFile inner join UserAccess on  ResourceFile.PROG_MOD = UserAccess.KEY_MODULE" +
				" where UserAccess.KEY_ID = '" + gUSER_ID + "'";
		}
		SQLQuery += " order by 1";

		try
		{
			ClientProvider ResourceFile_Provider = new ClientProvider(SQLQuery, null);
			ResourceFile.setProvider(ResourceFile_Provider);
			ResourceFile.open();

			while (ResourceFile.inBounds())
			{
				String	pMenu	= ResourceFile.getString("PROG_NAME").trim();
				String	pMod	= ResourceFile.getString("PROG_MOD").trim();
				String	pSCut	= ResourceFile.getString("PROG_SCUT").trim();
				String	pParam	= ResourceFile.getString("PROG_PARAM").trim();
				int		pLevel	= ResourceFile.getInt("PROG_LEVEL");
				boolean pSep	= ResourceFile.getShort("PROG_SEP") == 1;
				boolean mType	= ResourceFile.getShort("PROG_TYPE") != 0;

				if (mType)
				{
					MICSMenuItem = new JMenuItem(pMenu.trim());
					MICSMenuItem.setFont(Tahoma11);
					MICSMenuItem.getAccessibleContext().setAccessibleDescription(pMod);
					if (pParam.length() == 0)
						MICSMenuItem.addActionListener(new ClassLoaderAction(pMod, null));
					else
						MICSMenuItem.addActionListener(new ClassLoaderAction(pMod, pParam));


					if (pSCut.length() > 0)
						MICSMenuItem.setMnemonic(pSCut.charAt(0));
				}
				else
				{
					MICSMenu = new JMenu(pMenu.trim());
					MICSMenu.setFont(Tahoma11);
					if (pSCut.length() > 0)
						MICSMenu.setMnemonic(pSCut.charAt(0));
				}

				ResourceFile.next();
				if (ResourceFile.inBounds())
				{
					if (ResourceFile.getInt("PROG_LEVEL") > pLevel)
					{
						if (mType)
							RecurseMenuItem(MICSMenuItem, ResourceFile.getInt("PROG_LEVEL"));
						else
							RecurseMenu(MICSMenu, ResourceFile.getInt("PROG_LEVEL"));
					}
				}

				if (mType)
					getMICSMain().menuBar.add(MICSMenuItem);
				else
					getMICSMain().menuBar.add(MICSMenu);

				if (pSep && ResourceFile.inBounds())
					MICSMenu.addSeparator();
			}
		}
		catch(DataSetException ex)
		{
			ErrorMessage(ex.getMessage());
		}
		finally
		{
			ResourceFile.close();
		}
	}

	private static void RecurseMenu(JMenu pMICSPop, int sLevel)
	{
		JMenu		MICSMenu		= null;
		JMenuItem	MICSMenuItem	= null;

		while (ResourceFile.getInt("PROG_LEVEL") >= sLevel && ResourceFile.inBounds())
		{
			String	pMenu	= ResourceFile.getString("PROG_NAME").trim();
			String	pMod	= ResourceFile.getString("PROG_MOD").trim();
			String	pSCut	= ResourceFile.getString("PROG_SCUT").trim();
			String	pParam	= ResourceFile.getString("PROG_PARAM").trim();
			int		pLevel	= ResourceFile.getInt("PROG_LEVEL");
			boolean pSep 	= ResourceFile.getShort("PROG_SEP") == 1;
			boolean mType	= ResourceFile.getShort("PROG_TYPE") != 0;

			if (mType)
			{
				MICSMenuItem = new JMenuItem(pMenu.trim());
				MICSMenuItem.setFont(Tahoma11);
				MICSMenuItem.getAccessibleContext().setAccessibleDescription(pMod);
				if (pParam.length() == 0)
					MICSMenuItem.addActionListener(new ClassLoaderAction(pMod, null));
				else
					MICSMenuItem.addActionListener(new ClassLoaderAction(pMod, pParam));

				if (pSCut.length() > 0)
					MICSMenuItem.setMnemonic(pSCut.charAt(0));
			}
			else
			{
				MICSMenu = new JMenu(pMenu.trim());
				MICSMenu.setFont(Tahoma11);
				if (pSCut.length() > 0)
					MICSMenu.setMnemonic(pSCut.charAt(0));
			}

			ResourceFile.next();
			if (ResourceFile.inBounds())
			{
				if (ResourceFile.getInt("PROG_LEVEL") > pLevel)
				{
					if (mType)
						RecurseMenuItem(MICSMenuItem, ResourceFile.getInt("PROG_LEVEL"));
					else
						RecurseMenu(MICSMenu, ResourceFile.getInt("PROG_LEVEL"));
				}
			}

			if (mType)
				pMICSPop.add(MICSMenuItem);
			else
				pMICSPop.add(MICSMenu);

			if (pSep && ResourceFile.inBounds() && ResourceFile.getInt("PROG_LEVEL") == sLevel)
				pMICSPop.addSeparator();
		}
	}

	private static void RecurseMenuItem(JMenuItem pMICSPop, int sLevel)
	{
		JMenu		MICSMenu		= null;
		JMenuItem	MICSMenuItem	= null;

		while (ResourceFile.getInt("PROG_LEVEL") >= sLevel && ResourceFile.inBounds())
		{
			String	pMenu	= ResourceFile.getString("PROG_NAME").trim();
			String	pMod	= ResourceFile.getString("PROG_MOD").trim();
			String	pSCut	= ResourceFile.getString("PROG_SCUT").trim();
			String	pParam	= ResourceFile.getString("PROG_PARAM").trim();
			int		pLevel	= ResourceFile.getInt("PROG_LEVEL");
			boolean mType	= ResourceFile.getShort("PROG_TYPE") != 0;

			if (mType)
			{
				MICSMenuItem = new JMenuItem(pMenu.trim());
				MICSMenuItem.setFont(Tahoma11);
				MICSMenuItem.getAccessibleContext().setAccessibleDescription(pMod);
				if (pParam.length() == 0)
					MICSMenuItem.addActionListener(new ClassLoaderAction(pMod, null));
				else
					MICSMenuItem.addActionListener(new ClassLoaderAction(pMod, pParam));

				if (pSCut.length() > 0)
					MICSMenuItem.setMnemonic(pSCut.charAt(0));
			}
			else
			{
				MICSMenu = new JMenu(pMenu.trim());
				MICSMenu.setFont(Tahoma11);
				if (pSCut.length() > 0)
					MICSMenu.setMnemonic(pSCut.charAt(0));
			}

			ResourceFile.next();
			if (ResourceFile.getInt("PROG_LEVEL") > pLevel)
			{
				if (mType)
					RecurseMenuItem(MICSMenuItem, ResourceFile.getInt("PROG_LEVEL"));
				else
					RecurseMenu(MICSMenu, ResourceFile.getInt("PROG_LEVEL"));
			}

			if (mType)
				pMICSPop.add(MICSMenuItem);
			else
				pMICSPop.add(MICSMenu);
		}
	}

	private static class ClassLoaderAction extends AbstractAction
	{
		String			className		= null;
		String			Parameter		= null;
		JInternalFrame	MICSFrame		= null;
		Constructor		MICSConstructor	= null;

		protected ClassLoaderAction(String classname, String param)
		{
			super("ClassLoaderAction");
			className = classname;
			Parameter = param;
		}

		public void actionPerformed(ActionEvent e)
		{
			try
			{
				Class MICSClass = Class.forName("mics." + className);
				if (Parameter == null)
				{
					MICSConstructor = MICSClass.getConstructor(new Class[] {});
					MICSFrame = (JInternalFrame) MICSConstructor.newInstance(new Object[] {});
				}
				else
				{
					MICSConstructor = MICSClass.getConstructor(new Class[] {String.class});
					MICSFrame = (JInternalFrame) MICSConstructor.newInstance(new Object[] {Parameter});
				}

				getMICSMain().addMICSModule(MICSFrame);
			}
			catch (Exception ex)
			{
				ErrorMessage("Error Loading : " + className + " - " + ex.getMessage());
			}
		}
	}

	public static Dimension getFrameDim(String classname)
	{
		Dimension dim = new Dimension();

		MenuLib			menuLib = new MenuLib();
		ClientProvider	menuLib_Provider;

		menuLib_Provider = new ClientProvider("select PROG_WIDTH, PROG_HEIGHT from ResourceFile where PROG_MOD = '" + classname + "'");
		menuLib.setProvider(menuLib_Provider);
		menuLib.open();
		if (menuLib.inBounds())
		{
			dim.width = menuLib.getInt("PROG_WIDTH");
			dim.height = menuLib.getInt("PROG_HEIGHT");
		}
		return dim;
	}
}
