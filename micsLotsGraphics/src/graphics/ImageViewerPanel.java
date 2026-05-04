package graphics;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.Font;
import javax.swing.BorderFactory;
import java.awt.Dimension;

public class ImageViewerPanel extends JPanel
{
	Image image;
	float zoom = 1.0f;
	JSlider scale = new JSlider(JSlider.HORIZONTAL, 10, 500, 100);
	JLabel jL_Scale = new JLabel();
	JLabel scaleLabel = new JLabel("100%");
	JLabel imageLabel = new JLabel("xxxxxxxxxxxxxxxxxxxxxxxxxxx");
	JButton reset = new JButton();

	JPanel jp = new JPanel(new GridBagLayout());
	JLabel mapSite = new JLabel();;
	JScrollPane jImagePane = new JScrollPane();

	JPanel imagePanel = new JPanel()
	{
		{
			setBackground(Color.white);
			setOpaque(true);
		}

		boolean calculatedSize = false;
		public void paintComponent(Graphics g)
		{
			super.paintComponent(g);
			if (image != null)
			{
				int iw = image.getWidth(this);
				int ih = image.getHeight(this);
				if (!calculatedSize && iw > -1 && ih > -1)
					calculatedSize = true;

				int siw = (int) Math.ceil( (float) iw * zoom);
				int sih = (int) Math.ceil( (float) ih * zoom);
				Dimension sz = getSize();
				int ofx = (sz.width - siw) / 2;
				int ofy = (sz.height - sih) / 2;
				g.drawImage(image, ofx, ofy, ofx + siw, ofy + sih, 0, 0, iw, ih, this);
			}
		}

		public Dimension getPreferredSize()
		{
			if (image != null)
			{
				int iw = image.getWidth(this);
				int ih = image.getHeight(this);
				int siw = (int) Math.ceil( (float) iw * zoom);
				int sih = (int) Math.ceil( (float) ih * zoom);
				return new Dimension(siw + 10, sih + 10);
			}
			return new Dimension(1, 1);
		}
	};
	FlowLayout flowLayout1 = new FlowLayout();
	public ImageViewerPanel(Image image)
	{
		this.image = image;
		try
		{
			jbInit();
		}
		catch (Exception ex)
		{}
	}

	private void jbInit() throws Exception
	{
		image.getWidth(imagePanel);
		scale.setSnapToTicks(true);
		scale.setPaintTicks(true);
		scale.getModel().addChangeListener(new ChangeListener()
		{
			public void stateChanged(ChangeEvent e)
			{
				zoom = (float) scale.getValue() / 100.0f;
				scaleLabel.setText("{" + String.valueOf(scale.getValue()) + "}%");
				imagePanel.invalidate();
				validate();
				repaint();
			}
		});
		reset.setText("Reset to 100%");
		reset.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				scale.setValue(100);
			}
		});
		imageLabel.setFont(new java.awt.Font("Tahoma", Font.PLAIN, 11));
		scaleLabel.setFont(new java.awt.Font("Tahoma", Font.PLAIN, 11));
		reset.setFont(new java.awt.Font("Tahoma", Font.PLAIN, 11));
		reset.setBorder(BorderFactory.createRaisedBevelBorder());
		reset.setPreferredSize(new Dimension(105, 25));
		jp.setLayout(flowLayout1);
		flowLayout1.setAlignment(FlowLayout.LEFT);

		setLayout(new BorderLayout());
		jL_Scale.setText("Scale:");
		mapSite.setText("CanyonWoods Residential Resort");
		jImagePane.getViewport().add(imagePanel);
		imagePanel.addMouseMotionListener(new MouseMotionAdapter()
		{
			public void mouseMoved(MouseEvent e)
			{
				imagePanel_mouseMoved(e);
			}
		});
		imagePanel.addMouseListener(new MouseAdapter()
		{
			public void mousePressed(MouseEvent e)
			{
				imagePanel_mousePressed(e);
			}
		});

		jp.add(imageLabel);
		jp.add(jL_Scale);
		jp.add(scale);
		jp.add(scaleLabel);
		jp.add(reset);

		add(mapSite, BorderLayout.NORTH);
		add(jImagePane, BorderLayout.CENTER);
		add(jp, BorderLayout.SOUTH);
	}

	public void imagePanel_mousePressed(MouseEvent e)
	{
		imageLabel.setText("Mouse Pressed : x(" + e.getX() + ") y(" + e.getY() + ")");
	}

	public void imagePanel_mouseReleased(MouseEvent e)
	{
		imageLabel.setText("Mouse Release : x(" + e.getX() + ") y(" + e.getY() + ")");
	}

	public void imagePanel_mouseMoved(MouseEvent e)
	{
		imageLabel.setText("Mouse Moved : x(" + e.getX() + ") y(" + e.getY() + ")");
	}
}
