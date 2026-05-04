package graphics;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.Dimension;

public class Lots extends JFrame
{
	ImageViewerPanel jPanel_Main;
	ImageIcon imageIcon;
	Image image;
	float zoom = 1.0f;
	public static void main(String[] args)
	{
		Lots frame = new Lots();
		frame.pack();

//		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
//		Dimension frameSize = frame.getSize();
//
//		if (frameSize.height > screenSize.height)
//			frameSize.height = screenSize.height;
//
//		if (frameSize.width > screenSize.width)
//			frameSize.width = screenSize.width;
//
//		frame.setLocation((screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);
		frame.setVisible(true);
	}

	public Lots()
	{
		try
		{
			jbInit();
			jPanel_Main = new ImageViewerPanel(image);
		}
		catch (Exception ex)
		{
			ex.printStackTrace();
		}

	}

	private void jbInit() throws Exception
	{
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setTitle("CanyonWoods Residential Resort");
		setResizable(true);
		addWindowListener(new WindowAdapter()
		{
			public void windowClosed(WindowEvent we)
			{
				System.gc();
			}

			public void windowClosing(WindowEvent we)
			{
				System.exit(0);
			}
		} );

		imageIcon = new ImageIcon(getClass().getResource("resource/cwrr.gif"));
		image = imageIcon.getImage();
		jPanel_Main = new ImageViewerPanel(image);
		getContentPane().add(jPanel_Main, BorderLayout.CENTER);
	}

	private class Cow extends JLabel
	{
		Polygon cowgon = new Polygon();

		public Cow()
		{
			setIcon(imageIcon);
			setAlignmentX(CENTER_ALIGNMENT);

			cowgon.addPoint(3, 20);
			cowgon.addPoint(44, 4);
			cowgon.addPoint(79, 15);
			cowgon.addPoint(130, 11);
			cowgon.addPoint(252, 5);
			cowgon.addPoint(181, 17);
			cowgon.addPoint(301, 45);
			cowgon.addPoint(292, 214);
			cowgon.addPoint(269, 209);
			cowgon.addPoint(266, 142);
			cowgon.addPoint(250, 161);
			cowgon.addPoint(235, 218);
			cowgon.addPoint(203, 206);
			cowgon.addPoint(215, 137);
			cowgon.addPoint(195, 142);
			cowgon.addPoint(143, 132);
			cowgon.addPoint(133, 189);
			cowgon.addPoint(160, 200);
			cowgon.addPoint(97, 196);
			cowgon.addPoint(107, 182);
			cowgon.addPoint(118, 185);
			cowgon.addPoint(110, 144);
			cowgon.addPoint(59, 77);
			cowgon.addPoint(30, 82);
			cowgon.addPoint(30, 35);
			cowgon.addPoint(15, 36);
		}

		boolean moo = false;
		boolean milk = false;
		boolean tail = false;

		public boolean contains(int x, int y)
		{
			if (!cowgon.contains(new Point(x, y)))
			{
				return false;
			}

			if ( (x > 30) && (x < 60) && (y > 60) && (y < 85))
			{
				if (!moo)
				{
					setToolTipText("<html><center><font color=blue size=+2>" +
								   "Moo" + "</font></center></html>");
					moo = true;
					milk = false;
					tail = false;
				}
			}
			else if ( (x > 150) && (x < 260) && (y > 90) && (y < 145))
			{
				if (!milk)
				{
					setToolTipText("<html><center><font face=AvantGarde size=+1 color=white>" +
								   "Got Milk!" + "</font></center></html>");
					milk = true;
					moo = false;
					tail = false;
				}
			}
			else if ( (x > 280) && (x < 300) && (y > 20) && (y < 175))
			{
				if (!tail)
				{
					setToolTipText("<html><em><b>" + "Tail" + "</b></em></html>");
					tail = true;
					moo = false;
					milk = false;
				}
			}
			else if (moo || milk || tail)
			{
				setToolTipText("Features");
				moo = false;
				tail = false;
				milk = false;
			}

			return true;
		}
	}
}
