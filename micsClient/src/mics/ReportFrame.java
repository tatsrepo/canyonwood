//-- Ok --//
package mics;

import java.awt.*;
import java.awt.event.*;
import java.io.*;

import javax.swing.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jb.util.*;
import datafiles.*;
import micsClient.*;
import tools.*;

public class ReportFrame extends JInternalFrame
{
	DBDisposeMonitor		dBDisposeMonitor		= new DBDisposeMonitor();

// Report Library (ReportFile)
	private ReportFile		ReportLib				= new ReportFile();
	private ClientProvider	ReportLib_Provider;

// User Reports (UserReports)
	private UserReports		userReports				= new UserReports();
	private ClientProvider	userReports_Provider;

	private JPanel			jPanel_Foot				= new JPanel();
	private FlowLayout		fL_Foot					= new FlowLayout();
	private TableScrollPane tsp_Reports				= new TableScrollPane();
	private JdbTable		jdbTable_Reports		= new JdbTable();
	private JButton			btn_Ok					= new JButton();
	private JButton			btn_Cancel				= new JButton();

	public ReportFrame(String repname)
	{
		try
		{
			jbInit();
			ReportLib_Provider = new ClientProvider("select REP_MODULE, REP_DESC, REP_NAME from ReportFile where REP_MODULE = '" + repname + "'	order by REP_SEQ");
			ReportLib.setProvider(ReportLib_Provider);
			ReportLib.open();
			if (!ReportLib.inBounds())
				throw new Exception("Report Group [" + repname + "] not defined!");

			userReports_Provider = new ClientProvider("select KEY_ID, KEY_MODULE from UserReports where KEY_ID = '" + Functions.getUSER_ID() + "'");
			userReports.setProvider(userReports_Provider);
			userReports.open();
		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
			doDefaultCloseAction();
		}
	}

	private void jbInit() throws Exception
	{

		setClosable(true);
		setIconifiable(true);
		setMaximizable(true);
		setResizable(true);
		setBounds(0, 0, 316, 309);
		setTitle("Select Report to Print");

// Report Lib
		ReportLib.REP_MODULE.setVisible(TriStateProperty.FALSE);
		ReportLib.REP_SEQ.setVisible(TriStateProperty.FALSE);
		ReportLib.REP_DESC.setCaption("Report Name");
		ReportLib.REP_NAME.setVisible(TriStateProperty.FALSE);
		ReportLib.REP_GROUP.setVisible(TriStateProperty.FALSE);
		ReportLib.setColumns(new Column[] {ReportLib.REP_MODULE, ReportLib.REP_DESC, ReportLib.REP_NAME});

		btn_Ok.setText("Ok");
		btn_Ok.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btn_Ok.setBorder(BorderFactory.createRaisedBevelBorder());
		btn_Ok.setPreferredSize(new Dimension(67, 25));
		btn_Ok.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				btn_Ok_actionPerformed(e);
			}
		});
		btn_Cancel.setFont(new Font("Tahoma", Font.PLAIN, 11));

		btn_Cancel.setBorder(BorderFactory.createRaisedBevelBorder());
		btn_Cancel.setPreferredSize(new Dimension(67, 25));
		btn_Cancel.setText("Cancel");
		btn_Cancel.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				doDefaultCloseAction();
				System.gc();
			}
		});

		fL_Foot.setHgap(30);
		jPanel_Foot.setLayout(fL_Foot);

		jPanel_Foot.add(btn_Ok);
		jPanel_Foot.add(btn_Cancel);

		jdbTable_Reports.setRowSelectionAllowed(false);
		jdbTable_Reports.setDataSet(ReportLib);
		jdbTable_Reports.setRowHeaderVisible(false);
		jdbTable_Reports.setEditable(false);
		tsp_Reports.getViewport().add(jdbTable_Reports);

		getContentPane().add(jPanel_Foot, BorderLayout.SOUTH);
		getContentPane().add(tsp_Reports, java.awt.BorderLayout.WEST);
	}

	private void btn_Ok_actionPerformed(ActionEvent e)
	{
		String osName = System.getProperty("os.name").toUpperCase();
		String osCMD = "cmd";

		try
		{
			if (osName.startsWith("WINDOWS"))
			{
				File file = Functions.createTempFile("mics", "url");
				FileOutputStream fileoutputstream = new FileOutputStream(file);
				PrintWriter printwriter = new PrintWriter(fileoutputstream);
				printwriter.println("[InternetShortcut]");
				printwriter.println("URL=" + Functions.getWebURL() + "?rpt=" + ReportLib.getString("REP_NAME"));
				printwriter.println("Modified=006F503B3B80C5017B");
				printwriter.close();
				fileoutputstream.close();
				if (osName.endsWith("95") || osName.endsWith("98"))
					osCMD = "command";

				Process process = Runtime.getRuntime().exec( osCMD + " /c start " + file.getAbsolutePath());
				process.waitFor();
				synchronized (this)
				{
					try
					{
						wait(3000L);
					}
					catch (Exception ex)
					{
						Functions.ErrorMessage(ex.getMessage());
					}
				}
				file.delete();
			}
		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
		doDefaultCloseAction();
	}
}
