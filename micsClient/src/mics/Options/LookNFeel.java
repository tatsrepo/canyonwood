//-- Ok --//
package mics.Options;

import java.awt.*;
import java.awt.event.*;
import java.util.*;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.*;
import javax.swing.plaf.*;
import javax.swing.plaf.basic.*;
import javax.swing.plaf.metal.*;

import com.borland.jbcl.layout.*;
import mics.*;
import tools.*;

public class LookNFeel extends TaskInFrame
{
	static Font				Tahoma11			= new Font("Tahoma", 0, 11);

	private JPanel			ThisPanel			= new JPanel();

	private XYLayout		xYLayout0			= new XYLayout();
	private XYLayout		xYLayout1			= new XYLayout();
	private XYLayout		xYLayout2			= new XYLayout();
	private XYLayout		xYLayout3			= new XYLayout();

	private ButtonGroup		LAFbuttonGroup		= new ButtonGroup();
	private ButtonGroup		ThemesbuttonGroup	= new ButtonGroup();
	private ButtonGroup		AudiobuttonGroup	= new ButtonGroup();
	private ButtonGroup		TipbuttonGroup		= new ButtonGroup();

	private JPanel			jPanel1				= new JPanel();
	private JLabel			jLabel1				= new JLabel();
	private JRadioButton	rbJava				= new JRadioButton();
	private JRadioButton	rbMac				= new JRadioButton();
	private JRadioButton	rbMotif				= new JRadioButton();
	private JRadioButton	rbWindows			= new JRadioButton();

	private JPanel			jPanel2				= new JPanel();
	private JLabel			jLabel2				= new JLabel();

	private JRadioButton	rbTheme1			= new JRadioButton();
	private JRadioButton	rbTheme2			= new JRadioButton();
	private JRadioButton	rbTheme3			= new JRadioButton();
	private JRadioButton	rbTheme4			= new JRadioButton();
	private JRadioButton	rbTheme5			= new JRadioButton();
	private JRadioButton	rbTheme6			= new JRadioButton();

	private JPanel			jPanel3				= new JPanel();
	private JLabel			jLabel3				= new JLabel();
	private JRadioButton	rbAudioOn			= new JRadioButton();
	private JRadioButton	rbAudioOff			= new JRadioButton();

	private JLabel			jLabel4				= new JLabel();
	private JRadioButton	rbTipOn				= new JRadioButton();
	private JRadioButton	rbTipOff			= new JRadioButton();

	private JButton btnClose					= new JButton();

	public LookNFeel()
	{
		try
		{
			jbInit();
		}
		catch(Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	void jbInit() throws Exception
	{
		setTitle("Set Look and Feel");
		setBounds(0, 0, 435, 276);
		setIconifiable(true);
		setClosable(true);
		addInternalFrameListener(new javax.swing.event.InternalFrameAdapter()
		{
			public void internalFrameClosing(InternalFrameEvent e)
			{
				System.gc();
			}
		});

		// Panel 0 Layout
		xYLayout0.setWidth(427);
		xYLayout0.setHeight(252);
		ThisPanel.setLayout(xYLayout0);
		getContentPane().setLayout(new BorderLayout());

		// Panel 1 Layout
		jPanel1.setFont(Tahoma11);
		jPanel1.setBorder(BorderFactory.createEtchedBorder());
		jPanel1.setLayout(xYLayout1);

		jLabel1.setFont(Tahoma11);
		jLabel1.setText("Look and Feel");

		rbJava.setFont(Tahoma11);
		rbJava.setText("Java");
		rbJava.setEnabled(isAvailableLookAndFeel(Functions.getMICSMain().metal));
		rbJava.setSelected(Functions.getMICSMain().currentLAF == Functions.getMICSMain().metal);
		rbJava.addActionListener(new LAFbuttonGroupAction(this, Functions.getMICSMain().metal));

		rbMotif.setFont(Tahoma11);
		rbMotif.setText("Motif");
		rbMotif.setEnabled(isAvailableLookAndFeel(Functions.getMICSMain().motif));
		rbMotif.setSelected(Functions.getMICSMain().currentLAF == Functions.getMICSMain().motif);
		rbMotif.addActionListener(new LAFbuttonGroupAction(this, Functions.getMICSMain().motif));

		rbMac.setFont(Tahoma11);
		rbMac.setText("Macintosh");
		rbMac.setEnabled(isAvailableLookAndFeel(Functions.getMICSMain().mac));
		rbMac.setSelected(Functions.getMICSMain().currentLAF == Functions.getMICSMain().mac);
		rbMac.addActionListener(new LAFbuttonGroupAction(this, Functions.getMICSMain().mac));

		rbWindows.setFont(Tahoma11);
		rbWindows.setText("Windows");
		rbWindows.setEnabled(isAvailableLookAndFeel(Functions.getMICSMain().windows));
		rbWindows.setSelected(Functions.getMICSMain().currentLAF == Functions.getMICSMain().windows);
		rbWindows.addActionListener(new LAFbuttonGroupAction(this, Functions.getMICSMain().windows));

		jPanel3.setOpaque(true);
		btnClose.setFont(Tahoma11);
		rbTheme6.setFont(Tahoma11);
		rbTheme5.setFont(Tahoma11);
		rbTheme4.setFont(Tahoma11);
		rbTheme3.setFont(Tahoma11);
		rbTheme2.setFont(Tahoma11);
		rbTheme1.setFont(Tahoma11);
		rbAudioOn.setFont(Tahoma11);
		rbAudioOff.setFont(Tahoma11);
		rbTipOn.setFont(Tahoma11);
		rbTipOff.setFont(Tahoma11);
		jPanel1.add(rbMac, new XYConstraints(11, 51, -1, 23));
		jPanel1.add(rbJava, new XYConstraints(11, 22, -1, 23));
		jPanel1.add(rbMotif, new XYConstraints(11, 81, -1, 23));
		jPanel1.add(rbWindows, new XYConstraints(11, 110, -1, 23));
		jPanel1.add(jLabel1, new XYConstraints(2, 3, -1, -1));

		// Panel 2 Layout
		jPanel2.setLayout(xYLayout2);
		jPanel2.setBorder(BorderFactory.createEtchedBorder());

		jLabel2.setFont(Tahoma11);
		jLabel2.setText("Themes");

		rbTheme1.setText("Tahoma");
		rbTheme1.setSelected(true);
		rbTheme1.addActionListener(new ThemeAction(this, new DefaultMetalTheme()));

		rbTheme2.setText("Aqua");
		rbTheme2.setSelected(Functions.getMICSMain().currentTheme == rbTheme2.getText());
		rbTheme2.addActionListener(new ThemeAction(this, new AquaTheme()));

		rbTheme3.setText("Charcoal");
		rbTheme3.setSelected(Functions.getMICSMain().currentTheme == rbTheme3.getText());
		rbTheme3.addActionListener(new ThemeAction(this, new CharcoalTheme()));

		rbTheme4.setText("High Contrast");
		rbTheme4.setSelected(Functions.getMICSMain().currentTheme == rbTheme4.getText());
		rbTheme4.addActionListener(new ThemeAction(this, new ContrastTheme()));

		rbTheme5.setText("Emerald");
		rbTheme5.setSelected(Functions.getMICSMain().currentTheme == rbTheme5.getText());
		rbTheme5.addActionListener(new ThemeAction(this, new EmeraldTheme()));

		rbTheme6.setText("Ruby");
		rbTheme6.setSelected(Functions.getMICSMain().currentTheme == rbTheme6.getText());
		rbTheme6.addActionListener(new ThemeAction(this, new RubyTheme()));

		jPanel2.add(jLabel2, new XYConstraints(2, 3, -1, -1));
		jPanel2.add(rbTheme1, new XYConstraints(14, 17, -1, -1));
		jPanel2.add(rbTheme2, new XYConstraints(14, 45, -1, -1));
		jPanel2.add(rbTheme3, new XYConstraints(14, 73, -1, -1));
		jPanel2.add(rbTheme4, new XYConstraints(14, 100, -1, -1));
		jPanel2.add(rbTheme5, new XYConstraints(14, 128, -1, -1));
		jPanel2.add(rbTheme6, new XYConstraints(14, 156, -1, -1));

		// Panel 3 Layout
		jPanel3.setBorder(BorderFactory.createEtchedBorder());
		jPanel3.setLayout(xYLayout3);

		jLabel3.setFont(Tahoma11);
		jLabel3.setText("Audio");

		rbAudioOn.setText("On");
		rbAudioOn.setSelected(Functions.getMICSMain().currentAudio);
		rbAudioOn.addActionListener(new AudioAction(this, true));

		rbAudioOff.setText("Off");
		rbAudioOff.setSelected(!Functions.getMICSMain().currentAudio);
		rbAudioOff.addActionListener(new AudioAction(this, false));

		jLabel4.setText("Tool Tips");
		jLabel4.setFont(Tahoma11);

		rbTipOn.setText("On");
		rbTipOn.setSelected(Functions.getMICSMain().currentTip);
		rbTipOn.addActionListener(new ToolTipAction(this, true));

		rbTipOff.setText("Off");
		rbTipOff.setSelected(!Functions.getMICSMain().currentTip);
		rbTipOff.addActionListener(new ToolTipAction(this, false));

		jPanel3.add(jLabel3, new XYConstraints(2, 3, -1, -1));
		jPanel3.add(rbAudioOn, new XYConstraints(10, 24, -1, -1));
		jPanel3.add(jLabel4, new XYConstraints(2, 85, -1, -1));
		jPanel3.add(rbTipOn, new XYConstraints(10, 101, -1, -1));
		jPanel3.add(rbAudioOff, new XYConstraints(10, 51, -1, -1));
		jPanel3.add(rbTipOff, new XYConstraints(10, 130, -1, -1));

		btnClose.setText("Close");
		btnClose.setHorizontalTextPosition(SwingConstants.CENTER);
		btnClose.setMnemonic('C');
		btnClose.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				btnClose_actionPerformed(e);
			}
		});

		LAFbuttonGroup.add(rbJava);
		LAFbuttonGroup.add(rbMac);
		LAFbuttonGroup.add(rbMotif);
		LAFbuttonGroup.add(rbWindows);

		ThemesbuttonGroup.add(rbTheme1);
		ThemesbuttonGroup.add(rbTheme2);
		ThemesbuttonGroup.add(rbTheme3);
		ThemesbuttonGroup.add(rbTheme4);
		ThemesbuttonGroup.add(rbTheme5);
		ThemesbuttonGroup.add(rbTheme6);

		for (Enumeration eNum = ThemesbuttonGroup.getElements(); eNum.hasMoreElements(); )
		{
			JRadioButton btn = (JRadioButton) eNum.nextElement();
			btn.setEnabled(rbJava.isSelected());
		}

		AudiobuttonGroup.add(rbAudioOn);
		AudiobuttonGroup.add(rbAudioOff);

		TipbuttonGroup.add(rbTipOn);
		TipbuttonGroup.add(rbTipOff);

		ThisPanel.add(jPanel1, new XYConstraints(11, 11, 124, 187));
		ThisPanel.add(jPanel2,   new XYConstraints(151, 11, 124, 187));
		ThisPanel.add(jPanel3,   new XYConstraints(290, 9, 124, 187));
		ThisPanel.add(btnClose,   new XYConstraints(167, 212, 94, -1));

		this.getContentPane().add(ThisPanel, BorderLayout.CENTER);
	}

	private void btnClose_actionPerformed(ActionEvent e)
	{
		doDefaultCloseAction();
	}

	protected boolean isAvailableLookAndFeel(String laf)
	{
		try
		{
			Class lnfClass = Class.forName(laf);
			LookAndFeel newLAF = (LookAndFeel) (lnfClass.newInstance());
			return newLAF.isSupportedLookAndFeel();
		}
		catch (Exception e)
		{
			return false;
		}
	}

	private void updateTheme_actionPerformed(DefaultMetalTheme theme)
	{
		Functions.getMICSMain().currentTheme = theme.getName();
		MetalLookAndFeel.setCurrentTheme(theme);
		Functions.getMICSMain().updateLookAndFeel(Functions.getMICSMain().currentLAF);
	}

	private void updateAudio_actionPerformed(boolean audio)
	{
		Functions.getMICSMain().currentAudio = audio;
		if (audio)
			UIManager.put("AuditoryCues.playList", UIManager.get("AuditoryCues.allAuditoryCues"));
		else
			UIManager.put("AuditoryCues.playList", UIManager.get("AuditoryCues.noAuditoryCues")) ;

		Functions.getMICSMain().updateLookAndFeel(Functions.getMICSMain().currentLAF);
	}

	private void updateToolTip_actionPerformed(boolean tip)
	{
		Functions.getMICSMain().currentTip = tip;
		ToolTipManager.sharedInstance().setEnabled(tip);
	}

	private void updateLookAndFeel(String laf)
	{
		Functions.getMICSMain().updateLookAndFeel(laf);
	}
//==============================================================================
// Actions
//==============================================================================
	private class LAFbuttonGroupAction extends AbstractAction
	{
		LookNFeel adaptee;
		String laf;
		LAFbuttonGroupAction(LookNFeel adaptee, String laf)
		{
			this.adaptee = adaptee;
			this.laf = laf;
		}

		public void actionPerformed(ActionEvent e)
		{
			for (Enumeration eNum = adaptee.ThemesbuttonGroup.getElements(); eNum.hasMoreElements(); )
			{
				JRadioButton btn = (JRadioButton) eNum.nextElement();
				btn.setEnabled(adaptee.rbJava.isSelected());
			}
			if (Functions.getMICSMain().currentLAF != laf)
				adaptee.updateLookAndFeel(laf);
		}
	}

	private class ThemeAction extends AbstractAction
	{
		LookNFeel adaptee;
		DefaultMetalTheme theme;
		protected ThemeAction(LookNFeel adaptee, DefaultMetalTheme theme)
		{
			this.adaptee = adaptee;
			this.theme = theme;
		}

		public void actionPerformed(ActionEvent e)
		{
			adaptee.updateTheme_actionPerformed(theme);
		}
	}

	private class AudioAction extends AbstractAction
	{
		LookNFeel adaptee;
		boolean audio;
		protected AudioAction(LookNFeel adaptee, boolean audio)
		{
			this.adaptee = adaptee;
			this.audio = audio;
		}

		public void actionPerformed(ActionEvent e)
		{
			adaptee.updateAudio_actionPerformed(audio);
		}
	}

	private class ToolTipAction extends AbstractAction
	{
		LookNFeel adaptee;
		boolean tip;
		protected ToolTipAction(LookNFeel adaptee, boolean tip)
		{
			this.adaptee = adaptee;
			this.tip = tip;
		}

		public void actionPerformed(ActionEvent e)
		{
			adaptee.updateToolTip_actionPerformed(tip);
		}
	}

//==============================================================================
// Look and Feel
//==============================================================================
	private class AquaTheme extends DefaultMetalTheme
	{
		public String getName()
		{
			return "Aqua";
		}

		private final ColorUIResource primary1 = new ColorUIResource(102, 153, 153);
		private final ColorUIResource primary2 = new ColorUIResource(128, 192, 192);
		private final ColorUIResource primary3 = new ColorUIResource(159, 235, 235);

		protected ColorUIResource getPrimary1()
		{
			return primary1;
		}

		protected ColorUIResource getPrimary2()
		{
			return primary2;
		}

		protected ColorUIResource getPrimary3()
		{
			return primary3;
		}
	}

	private class CharcoalTheme extends DefaultMetalTheme
	{
		public String getName()
		{
			return "Charcoal";
		}

		private final ColorUIResource primary1 = new ColorUIResource(66, 33, 66);
		private final ColorUIResource primary2 = new ColorUIResource(90, 86, 99);
		private final ColorUIResource primary3 = new ColorUIResource(99, 99, 99);

		private final ColorUIResource secondary1 = new ColorUIResource(0, 0, 0);
		private final ColorUIResource secondary2 = new ColorUIResource(51, 51, 51);
		private final ColorUIResource secondary3 = new ColorUIResource(102, 102, 102);

		private final ColorUIResource black = new ColorUIResource(222, 222, 222);
		private final ColorUIResource white = new ColorUIResource(0, 0, 0);

		protected ColorUIResource getPrimary1()
		{
			return primary1;
		}

		protected ColorUIResource getPrimary2()
		{
			return primary2;
		}

		protected ColorUIResource getPrimary3()
		{
			return primary3;
		}

		protected ColorUIResource getSecondary1()
		{
			return secondary1;
		}

		protected ColorUIResource getSecondary2()
		{
			return secondary2;
		}

		protected ColorUIResource getSecondary3()
		{
			return secondary3;
		}

		protected ColorUIResource getBlack()
		{
			return black;
		}

		protected ColorUIResource getWhite()
		{
			return white;
		}
	}

	private class ContrastTheme extends DefaultMetalTheme
	{
		public String getName()
		{
			return "Contrast";
		}

		private final ColorUIResource primary1 = new ColorUIResource(0, 0, 0);
		private final ColorUIResource primary2 = new ColorUIResource(204, 204, 204);
		private final ColorUIResource primary3 = new ColorUIResource(255, 255, 255);
		private final ColorUIResource primaryHighlight = new ColorUIResource(102, 102, 102);
		private final ColorUIResource secondary2 = new ColorUIResource(204, 204, 204);
		private final ColorUIResource secondary3 = new ColorUIResource(255, 255, 255);
		private final ColorUIResource controlHighlight = new ColorUIResource(102, 102, 102);

		protected ColorUIResource getPrimary1()
		{
			return primary1;
		}

		protected ColorUIResource getPrimary2()
		{
			return primary2;
		}

		protected ColorUIResource getPrimary3()
		{
			return primary3;
		}

		public ColorUIResource getPrimaryControlHighlight()
		{
			return primaryHighlight;
		}

		protected ColorUIResource getSecondary2()
		{
			return secondary2;
		}

		protected ColorUIResource getSecondary3()
		{
			return secondary3;
		}

		public ColorUIResource getControlHighlight()
		{
			return super.getSecondary3();
		}

		public ColorUIResource getFocusColor()
		{
			return getBlack();
		}

		public ColorUIResource getTextHighlightColor()
		{
			return getBlack();
		}

		public ColorUIResource getHighlightedTextColor()
		{
			return getWhite();
		}

		public ColorUIResource getMenuSelectedBackground()
		{
			return getBlack();
		}

		public ColorUIResource getMenuSelectedForeground()
		{
			return getWhite();
		}

		public ColorUIResource getAcceleratorForeground()
		{
			return getBlack();
		}

		public ColorUIResource getAcceleratorSelectedForeground()
		{
			return getWhite();
		}

		public void addCustomEntriesToTable(UIDefaults table)
		{
			Border blackLineBorder = new BorderUIResource(new LineBorder(getBlack()));

			Object textBorder = new BorderUIResource(new CompoundBorder(blackLineBorder, new BasicBorders.MarginBorder()));

			table.put("ToolTip.border", blackLineBorder);
			table.put("TitledBorder.border", blackLineBorder);
			table.put("TextField.border", textBorder);
			table.put("PasswordField.border", textBorder);
			table.put("TextArea.border", textBorder);
			table.put("TextPane.border", textBorder);
			table.put("EditorPane.border", textBorder);
		}
	}

	private class EmeraldTheme extends DefaultMetalTheme
	{
		public String getName()
		{
			return "Emerald";
		}

		private final ColorUIResource primary1 = new ColorUIResource(51, 142, 71);
		private final ColorUIResource primary2 = new ColorUIResource(102, 193, 122);
		private final ColorUIResource primary3 = new ColorUIResource(153, 244, 173);

		protected ColorUIResource getPrimary1()
		{
			return primary1;
		}

		protected ColorUIResource getPrimary2()
		{
			return primary2;
		}

		protected ColorUIResource getPrimary3()
		{
			return primary3;
		}
	}

	private class RubyTheme extends DefaultMetalTheme
	{
		public String getName()
		{
			return "Ruby";
		}

		private final ColorUIResource primary1 = new ColorUIResource(80, 10, 22);
		private final ColorUIResource primary2 = new ColorUIResource(193, 10, 44);
		private final ColorUIResource primary3 = new ColorUIResource(244, 10, 66);

		protected ColorUIResource getPrimary1()
		{
			return primary1;
		}

		protected ColorUIResource getPrimary2()
		{
			return primary2;
		}

		protected ColorUIResource getPrimary3()
		{
			return primary3;
		}
	}
}
