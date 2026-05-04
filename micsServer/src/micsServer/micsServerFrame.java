package micsServer;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class micsServerFrame extends JFrame
{
	static Font		Tahoma11			= new Font("Tahoma", Font.PLAIN, 11);
	static Font		Tahoma11Bold		= new Font("Tahoma", Font.BOLD, 11);

	micsServerApp	micsApp;
	int				provide_usage		= 0;
	int				resolve_usage		= 0;
	int				exec_usage			= 0;

	JPanel			jPanel_Main;

	BorderLayout	brdL_Main			= new BorderLayout();

	JButton			jbtn_close			= new JButton();
	JPanel			jBottom				= new JPanel();
	FlowLayout		fL_Bottom			= new FlowLayout();
	JPanel			statusPanel			= new JPanel();
	GridBagLayout	gbL_Status			= new GridBagLayout();

	JLabel			urlLabel			= new JLabel();
	JTextField		urlField			= new JTextField();

	JLabel			driverLabel			= new JLabel();
	JTextField		driverField			= new JTextField();

	JLabel			hostnameLabel		= new JLabel();
	JTextField		hostnameField		= new JTextField();

	JLabel			provideLabel		= new JLabel();
	JTextField		provideField		= new JTextField();
	JLabel			resolveLabel		= new JLabel();
	JTextField		resolveField		= new JTextField();
	JLabel			execLabel			= new JLabel();
	JTextField		execField			= new JTextField();

	public micsServerFrame(micsServerApp app)
	{
		micsApp = app;
		try
		{
			jbInit();
			setTitle("MICS Data Server (" + micsApp.jndi + ")");
		}
		catch (Exception e)
		{
			JOptionPane.showConfirmDialog(this, e.getMessage(), "MICS Server Error", JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE);
		}
	}

	private void jbInit() throws Exception
	{
		jPanel_Main = (JPanel) getContentPane();
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setResizable(false);
		setState(Frame.ICONIFIED);
		addWindowListener(new WindowAdapter()
		{
			public void windowClosed(WindowEvent we)
			{
				System.gc();
			}

			public void windowClosing(WindowEvent we)
			{
				micsApp.closing();
				System.exit(0);
			}
		} );
		jPanel_Main.setLayout(brdL_Main);
		statusPanel.setLayout(gbL_Status);

		jbtn_close.setFont(Tahoma11);
		jbtn_close.setBorder(BorderFactory.createRaisedBevelBorder());
		jbtn_close.setPreferredSize(new Dimension(100, 28));
		jbtn_close.setText("Shutdown");
		jbtn_close.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				micsApp.closing();
				System.exit(0);
			}
		});

		urlLabel.setFont(Tahoma11);
		urlLabel.setForeground(Color.black);
		urlLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		urlLabel.setText("Database Server URL : ");

		urlField.setBackground(Color.white);
		urlField.setFont(Tahoma11Bold);
		urlField.setBorder(BorderFactory.createLoweredBevelBorder());
		urlField.setEditable(false);

		driverLabel.setFont(Tahoma11);
		driverLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		driverLabel.setText("JBDC driver : ");

		driverField.setBackground(Color.white);
		driverField.setFont(Tahoma11Bold);
		driverField.setBorder(BorderFactory.createLoweredBevelBorder());
		driverField.setEditable(false);

		hostnameLabel.setFont(Tahoma11);
		hostnameLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		hostnameLabel.setText("Middle-tier machine name : ");

		hostnameField.setBackground(Color.white);
		hostnameField.setFont(Tahoma11Bold);
		hostnameField.setBorder(BorderFactory.createLoweredBevelBorder());
		hostnameField.setEditable(false);

		provideLabel.setFont(Tahoma11);
		provideLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		provideLabel.setText("Provider Requests : ");

		provideField.setBackground(Color.white);
		provideField.setFont(Tahoma11Bold);
		provideField.setBorder(BorderFactory.createLoweredBevelBorder());
		provideField.setEditable(false);
		provideField.setHorizontalAlignment(SwingConstants.RIGHT);

		brdL_Main.setHgap(2);
		brdL_Main.setVgap(5);

		jBottom.setMinimumSize(new Dimension(210, 45));
		jBottom.setPreferredSize(new Dimension(210, 45));
		jBottom.setLayout(fL_Bottom);

		resolveLabel.setFont(Tahoma11);
		resolveLabel.setText("Resolver Requests : ");

		resolveField.setFont(Tahoma11Bold);
		resolveField.setHorizontalAlignment(SwingConstants.RIGHT);
		resolveField.setBorder(BorderFactory.createLoweredBevelBorder());
		resolveField.setPreferredSize(new Dimension(4, 20));
		resolveField.setEditable(false);
		resolveField.setBackground(Color.white);

		execLabel.setFont(Tahoma11);
		execLabel.setText("Execute SQL Requests : ");

		execField.setFont(Tahoma11Bold);
		execField.setBackground(Color.white);
		execField.setBorder(BorderFactory.createLoweredBevelBorder());
		execField.setEditable(false);
		execField.setHorizontalAlignment(SwingConstants.RIGHT);
		fL_Bottom.setHgap(40);
		jPanel_Main.add(statusPanel, BorderLayout.CENTER);
		jPanel_Main.add(jBottom, BorderLayout.SOUTH);

		jBottom.add(jbtn_close, null);

		statusPanel.add(execField, new GridBagConstraints(1, 5, 1, 1, 1.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(0, 0, 24, 162), 77, 3));
		statusPanel.add(execLabel, new GridBagConstraints(0, 5, 1, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 38, 24, 0), 0, 7));
		statusPanel.add(resolveField, new GridBagConstraints(1, 4, 1, 1, 1.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(0, 0, 0, 162), 77, 3));
		statusPanel.add(resolveLabel, new GridBagConstraints(0, 4, 1, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 57, 0, 0), 0, 7));
		statusPanel.add(provideField, new GridBagConstraints(1, 3, 1, 1, 1.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(0, 0, 0, 162), 77, 3));
		statusPanel.add(provideLabel, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 13, 0, 0), 46, 7));
		statusPanel.add(driverField, new GridBagConstraints(1, 2, 1, 1, 1.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(0, 0, 0, 16), 223, 3));
		statusPanel.add(driverLabel, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 59, 0, 0), 32, 7));
		statusPanel.add(hostnameField, new GridBagConstraints(1, 1, 1, 1, 1.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(0, 0, 0, 16), 223, 3));
		statusPanel.add(hostnameLabel, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 7, 0, 0), 19, 7));
		statusPanel.add(urlField, new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(26, 0, 0, 16), 223, 3));
		statusPanel.add(urlLabel, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(26, 44, 0, 0), 0, 7));
	}

	void incrementProvide()
	{
		provideField.setText(Integer.toString(++provide_usage));
	}

	void incrementResolve()
	{
		resolveField.setText(Integer.toString(++resolve_usage));
	}

	void incrementExec()
	{
		execField.setText(Integer.toString(++exec_usage));
	}
}
