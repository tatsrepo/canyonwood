//-- Ok --//
package mics;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

import com.borland.jbcl.layout.*;

public class ExitDialog extends JDialog
{
	static Font				Tahoma11		= new Font("Tahoma", Font.PLAIN, 11);
	static Font				Tahoma12B		= new Font("Tahoma", Font.BOLD, 12);

	private JLabel			jLabel1			= new JLabel();
	private JButton			btnNo			= new JButton();
	private JButton			btnYes			= new JButton();
	private JPanel			jPanel1			= new JPanel();

	public boolean			modalResult		= false;
	private JPanel			jPanel2			= new JPanel();
	private JPanel			jPanel3			= new JPanel();
	private FlowLayout		flowLayout1		= new FlowLayout();
	private BorderLayout 	borderLayout1	= new BorderLayout();
	private PaneLayout		paneLayout1		= new PaneLayout();

	public ExitDialog()
	{
		try
		{
			jbInit();
			Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
			Dimension frameSize = this.getSize();

			if (frameSize.height > screenSize.height)
				frameSize.height = screenSize.height;

			if (frameSize.width > screenSize.width)
				frameSize.width = screenSize.width;

			setLocation((screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);
		}
		catch(Exception ex)
		{}
	}

	private void jbInit() throws Exception
	{
		setBounds(0, 0, 300, 158);
		setModal(true);
		setResizable(false);
		setTitle("End MICS Session");

		jLabel1.setFont(Tahoma12B);
		jLabel1.setHorizontalAlignment(SwingConstants.CENTER);
		jLabel1.setHorizontalTextPosition(SwingConstants.CENTER);
		jLabel1.setText("Are you sure you want to quit?");

		btnNo.setText("No");
		btnNo.setFont(Tahoma11);
		btnNo.setBorder(BorderFactory.createRaisedBevelBorder());
		btnNo.setPreferredSize(new Dimension(65, 25));
		btnNo.setMnemonic('N');
		btnNo.setSelected(true);
		btnNo.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				btnNo_actionPerformed(ae);
			}
		});

		btnYes.setText("Yes");
		btnYes.setFont(Tahoma11);
		btnYes.setBorder(BorderFactory.createRaisedBevelBorder());
		btnYes.setPreferredSize(new Dimension(65, 25));
		btnYes.setMargin(new Insets(2, 14, 2, 14));
		btnYes.setMnemonic('Y');
		btnYes.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				btnYes_actionPerformed(ae);
			}
		});

		jPanel1.setLayout(borderLayout1);
		jPanel3.setLayout(flowLayout1);
		jPanel2.setLayout(paneLayout1);
		flowLayout1.setHgap(10);
		flowLayout1.setVgap(20);
		jPanel1.add(jPanel2, BorderLayout.CENTER);
		jPanel1.add(jPanel3, BorderLayout.SOUTH);
		jPanel3.add(btnYes, null);
		jPanel3.add(btnNo, null);

		getContentPane().add(jPanel1, BorderLayout.CENTER);
		jPanel2.add(jLabel1, new PaneConstraints("jLabel1", "jLabel1", PaneConstraints.ROOT, 0.5f));
	}

	private void btnYes_actionPerformed(ActionEvent ae)
	{
		modalResult = true;
		setVisible(false);
	}

	private void btnNo_actionPerformed(ActionEvent ae)
	{
		modalResult = false;
		setVisible(false);
	}
}
