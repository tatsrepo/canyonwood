package mics;

import java.util.*;

public class Res extends ListResourceBundle
{
	static final Object[][] contents =
	{
		// MICSMain
		{"MICS_Title",		"MindBridge Information Control System"},

		// Look and Feel
		{"LAF_mac",			"com.sun.java.swing.plaf.mac.MacLookAndFeel"},
		{"LAF_metal",		"javax.swing.plaf.metal.MetalLookAndFeel"},
		{"LAF_motif",		"com.sun.java.swing.plaf.motif.MotifLookAndFeel"},
		{"LAF_windows",		"com.sun.java.swing.plaf.windows.WindowsLookAndFeel"},
	};

	public Object[][] getContents()
	{
		return contents;
	}
}
