//-- Ok --//
package mics;

import java.awt.*;
import java.awt.event.*;
import java.util.*;

import javax.swing.*;
import javax.swing.event.*;

import tools.*;

public class MICSMain extends JPanel
{
	static ResourceBundle		res					= Res.getBundle("mics.Res");
	static Font					Tahoma12			= new Font("Tahoma", 0, 12);

	JDesktopPane				MICSDeskTop			= new JDesktopPane();
	JFrame						frame;

// Menus
	public JMenuBar				menuBar				= new JMenuBar();

// Status Bar
	JPanel						statusPanel			= new JPanel();
	BorderLayout				bdrL_Status			= new BorderLayout();

	public JLabel				jL_User				= new JLabel();
	public JLabel				jL_Title			= new JLabel();
	public JLabel				jL_Cycle			= new JLabel();

	static int					numMICSs			= 0;
	static Vector				MICSSets			= new Vector();

// A place to hold the visible Panel
	JInternalFrame				currentModule;

// List of Loaded Modules
	public Vector				MICSVector			= new Vector();

// Possible Look & Feels
	public final String			mac					= res.getString("LAF_mac");
	public final String			metal				= res.getString("LAF_metal");
	public final String			motif				= res.getString("LAF_motif");
	public final String			windows				= res.getString("LAF_windows");

// LAF Preferences
	public String				startLAF			= metal;
	public String				currentLAF			= metal;
	public String				currentTheme		= metal;

	public boolean				currentAudio		= true;
	public boolean				currentTip			= true;

	public static void main(String[] args)
	{
		new MICSMain(null, GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDefaultConfiguration(), args);
	}

	public MICSMain(MICSMainApplet applet, String[] args)
	{
		this(applet, null, args);
	}

	public MICSMain(MICSMainApplet applet, GraphicsConfiguration gc, String[] args)
	{
		try
		{
			if (args.length != 3)
			{
				Functions.ErrorMessage("Argument Count = " + args.length +  "\nUsage: micsClient remotehost ODBCName httpWebPage" );
				System.exit(1);
			}

			Functions.setMICSMain(this);
			Functions.setHostName(args[0]);
			Functions.setDSName(args[1]);
			Functions.setWebURL(args[2]);
			Functions.setApplet(applet);

			if(!Functions.isApplet())
			{
				frame = createFrame(gc);
				frame.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
				frame.addWindowListener(new WindowAdapter()
				{
					public void windowClosing(WindowEvent e)
					{
						frame_windowClosing(e);
					}
				});
			}
			jbInit();
			updateLookAndFeel(currentLAF);
			showMICSMain();
			setMICSModule(new Login());
		}
		catch (Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
			ex.printStackTrace();
		}
	}

	private void jbInit() throws Exception
	{
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

		setLayout(new BorderLayout());
		setPreferredSize(new Dimension(screenSize.width - 8, screenSize.height - 55));

		bdrL_Status.setHgap(5);
		statusPanel.setLayout(bdrL_Status);
		statusPanel.setBorder(BorderFactory.createEtchedBorder());

		jL_User.setFont(Tahoma12);
		jL_User.setHorizontalAlignment(SwingConstants.LEFT);

		jL_Title.setFont(Tahoma12);
		jL_Title.setHorizontalAlignment(SwingConstants.CENTER);

		jL_Cycle.setFont(Tahoma12);
		jL_Cycle.setHorizontalAlignment(SwingConstants.RIGHT);

		statusPanel.add(jL_User, BorderLayout.WEST);
		statusPanel.add(jL_Title, BorderLayout.CENTER);
		statusPanel.add(jL_Cycle, BorderLayout.EAST);

		MICSDeskTop.setBorder(BorderFactory.createEtchedBorder());
		add(MICSDeskTop, BorderLayout.CENTER);
	}

	private void showMICSMain()
	{
		if (!Functions.isApplet() && getMICSFrame() != null)
		{
			JFrame jframe = getMICSFrame();
			jframe.setTitle(res.getString("MICS_Title"));
			jframe.getContentPane().add(this, BorderLayout.CENTER);
			jframe.pack();

			Rectangle screenRect = jframe.getGraphicsConfiguration().getBounds();
			Insets screenInsets = Toolkit.getDefaultToolkit().getScreenInsets(jframe.getGraphicsConfiguration());

			int centerWidth = screenRect.width < jframe.getSize().width ? screenRect.x : screenRect.x + screenRect.width / 2 - jframe.getSize().width / 2;
			int centerHeight = screenRect.height < jframe.getSize().height ? screenRect.y : screenRect.y + screenRect.height / 2 - jframe.getSize().height / 2;

			centerHeight = centerHeight < screenInsets.top ? screenInsets.top : centerHeight;

			jframe.setLocation(centerWidth, 0);
			jframe.setVisible(true);
			numMICSs++;
			MICSSets.add(this);
		}
	}
//------------------------------------------------------------------------------
// Utility Methods
//------------------------------------------------------------------------------
	public JInternalFrame addMICSModule(JInternalFrame micsmodule)
	{
		MICSVector.addElement(micsmodule);
		SwingUtilities.invokeLater(new Runnable()
		{
			public void run()
			{
				setMICSModule((JInternalFrame) MICSVector.lastElement());
			}
		});
		return micsmodule;
	}

	public void setMICSModule(JInternalFrame micsmodule)
	{
		System.runFinalization();
		JComponent currentPanel = micsmodule;
		SwingUtilities.updateComponentTreeUI(currentPanel);

		MICSDeskTop.add(currentPanel, 0);
		micsmodule.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
		InternalFrameListener IFListener = new InternalFrameAdapter()
		{
			public void internalFrameClosing(InternalFrameEvent e)
			{
				MICSVector.remove(this);
			}

			public void internalFrameClosed(InternalFrameEvent e)
			{
				System.gc();
			}
		};

		centerFrame(micsmodule);
		currentPanel.setVisible(true);
		micsmodule.addInternalFrameListener(IFListener);
	}

	private static JFrame createFrame(GraphicsConfiguration gc)
	{
		JFrame frame = new JFrame(gc);
		if (numMICSs == 0)
			frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		else
		{
			WindowListener l = new WindowAdapter()
			{
				public void windowClosing(WindowEvent e)
				{
					numMICSs--;
					MICSSets.remove(this);
				}
			};
			frame.addWindowListener(l);
		}
		return frame;
	}

	public JFrame getMICSFrame()
	{
		return frame;
	}

	public void centerFrame(JInternalFrame iFrame)
	{
		if (Functions.isApplet())
		{
			if (Functions.getApplet().getWidth() != 0 && Functions.getApplet().getHeight() != 0)
				iFrame.setLocation(iFrame.getWidth() / 2, iFrame.getHeight() / 2);
			else
				iFrame.setLocation(Functions.getApplet().getWidth() / 2 - iFrame.getWidth() / 2, Functions.getApplet().getHeight() / 2 - iFrame.getHeight() / 2);
		}
		else
			iFrame.setLocation(MICSDeskTop.getWidth() / 2 - iFrame.getWidth() / 2, MICSDeskTop.getHeight() / 2 - iFrame.getHeight() / 2);
	}

	public void updateLookAndFeel(String laf)
	{
		try
		{
			currentLAF = laf;
			UIManager.setLookAndFeel(laf);
			if (!Functions.isApplet())
				SwingUtilities.updateComponentTreeUI(getMICSFrame());
			else
				SwingUtilities.updateComponentTreeUI(Functions.getApplet());

			UIManager.put("AuditoryCues.playList", UIManager.get("AuditoryCues.allAuditoryCues"));
			ToolTipManager.sharedInstance().setEnabled(currentTip);
		}
		catch (Exception ex)
		{
			Functions.ErrorMessage("Unable to update Look & Feel");
		}
	}
//------------------------------------------------------------------------------
// Actions
//------------------------------------------------------------------------------
	private void frame_windowClosing(WindowEvent e)
	{
		addMICSModule(new Exit());
	}
}
