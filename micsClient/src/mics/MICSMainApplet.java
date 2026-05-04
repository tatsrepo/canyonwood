//-- Ok --//
package mics;

import java.awt.*;
import javax.swing.*;

public class MICSMainApplet extends JApplet
{
	MICSMain micsMain;

	public void init()
	{
		String[] args = new String[3];

		args[0] = getParameter("remotehost");
		args[1] = getParameter("ODBCName");
		args[2] = getParameter("httpWebPage");

		micsMain = new MICSMain(this, args);
		getContentPane().setLayout(new BorderLayout());
		getContentPane().add(micsMain, BorderLayout.CENTER);
	}
}
