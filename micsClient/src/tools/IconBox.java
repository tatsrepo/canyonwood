package tools;

import java.awt.event.*;
import javax.swing.*;

public class IconBox extends MouseAdapter
{
	public IconBox()
	{
		super();
	}

	public void mouseEntered(MouseEvent e)
	{
		if (((TBLabel) e.getComponent()).isEnabled())
			((TBLabel) e.getComponent()).setBorder(BorderFactory.createEtchedBorder());
	}

	public void mouseExited(MouseEvent e)
	{
		((TBLabel) e.getComponent()).setBorder(null);
	}

	public void mouseClicked(MouseEvent e)
	{
		if (((TBLabel) e.getComponent()).isEnabled() && ((TBLabel) e.getComponent()).getAction() != null)
			((TBLabel) e.getComponent()).getAction().doClick();

		((TBLabel) e.getComponent()).setBorder(null);
	}
}
