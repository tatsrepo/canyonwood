package graphics;

import java.util.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class DrawPanel extends JPanel implements MouseListener, MouseMotionListener
{
	public static final int LINES		= 0;
	public static final int POINTS		= 1;

	int			mode					= LINES;
	Vector		lines					= new Vector();
	Vector		colors					= new Vector();
	int			x1, y1;
	int			x2, y2;

	public DrawPanel()
	{
		setBackground(Color.white);
		addMouseMotionListener(this);
		addMouseListener(this);
	}

	public void setDrawMode(int mode)
	{
		switch (mode)
		{
			case LINES:
			case POINTS:
				this.mode = mode;
				break;
			default:
				throw new IllegalArgumentException();
		}
	}

	public void mouseDragged(MouseEvent e)
	{
		e.consume();
		switch (mode)
		{
			case LINES:
				x2 = e.getX();
				y2 = e.getY();
				break;
			case POINTS:
			default:
				colors.addElement(getForeground());
				lines.addElement(new Rectangle(x1, y1, e.getX(), e.getY()));
				x1 = e.getX();
				y1 = e.getY();
				break;
		}
		repaint();
	}

	public void mouseMoved(MouseEvent e)
	{}

	public void mousePressed(MouseEvent e)
	{
		e.consume();
		switch (mode)
		{
			case LINES:
				x1 = e.getX();
				y1 = e.getY();
				x2 = -1;
				break;
			case POINTS:
			default:
				colors.addElement(getForeground());
				lines.addElement(new Rectangle(e.getX(), e.getY(), -1, -1));
				x1 = e.getX();
				y1 = e.getY();
				repaint();
				break;
		}
	}

	public void mouseReleased(MouseEvent e)
	{
		e.consume();
		switch (mode)
		{
			case LINES:
				colors.addElement(getForeground());
				lines.addElement(new Rectangle(x1, y1, e.getX(), e.getY()));
				x2 = -1;
				break;
			case POINTS:
			default:
				break;
		}
		repaint();
	}

	public void mouseEntered(MouseEvent e)
	{}

	public void mouseExited(MouseEvent e)
	{}

	public void mouseClicked(MouseEvent e)
	{}

	public void paint(Graphics g)
	{
		super.paint(g);

		int np = lines.size();

		g.setColor(getForeground());
		for (int i = 0; i < np; i++)
		{
			Rectangle p = (Rectangle) lines.elementAt(i);
			g.setColor( (Color) colors.elementAt(i));
			if (p.width != -1)
			{
				g.drawLine(p.x, p.y, p.width, p.height);
			}
			else
			{
				g.drawLine(p.x, p.y, p.x, p.y);
			}
		}
		if (mode == LINES)
		{
			g.setColor(getForeground());
			if (x2 != -1)
			{
				g.drawLine(x1, y1, x2, y2);
			}
		}
	}
}
