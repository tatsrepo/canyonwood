//-- Ok --//
package mics.Options;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import mics.*;
import micsClient.*;
import tools.*;

public class ChangePassword extends TaskInFrame
{
	private static Font		Tahoma11			= new Font("Tahoma", 0, 11);
	DBDisposeMonitor		dBDisposeMonitor	= new DBDisposeMonitor();

// User Profile
	TableDataSet			UserProfile			= new TableDataSet();
	ClientProvider			UserProfile_Provider;
	ClientResolver			UserProfile_Resolver;

// Components
	private JPanel			jPanel_Head			= new JPanel();
	private GridBagLayout	gridBagLayout_Head	= new GridBagLayout();

	private JLabel			jL_OldPswd			= new JLabel();
	private JPasswordField	jTF_OldPswd			= new JPasswordField();

	private JLabel			jL_NewPswd			= new JLabel();
	private JPasswordField	jTF_NewPswd			= new JPasswordField();

	private JLabel			jL_ConPswd			= new JLabel();
	private JPasswordField	jTF_ConPswd			= new JPasswordField();

	private JPanel			jPanel_Foot			= new JPanel();
	private FlowLayout		flowLayout_Foot		= new FlowLayout();

	private JButton			btn_OK				= new JButton();
	private JButton			btn_CANCEL			= new JButton();

	public ChangePassword()
	{
		try
		{
			jbInit();
			ClientProvider UserProfile_Provider	= new ClientProvider("select USER_ID, USER_PASS from UserProfile where USER_ID = '" + Functions.getUSER_ID().trim() + "'");
			UserProfile.setProvider(UserProfile_Provider);
			ClientResolver UserProfile_Resolver	= new ClientResolver(UserProfile_Provider.getSQLQuery(), new String[] {"USER_ID"});
			UserProfile.setResolver(UserProfile_Resolver);
			UserProfile.open();
		}
		catch(Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void jbInit() throws Exception
	{
		dBDisposeMonitor.setDataAwareComponentContainer(this);
		setTitle("Change Password");
		setBounds(0, 0, 287, 150);
		setIconifiable(true);
		setClosable(true);

//Head
		jPanel_Head.setLayout(gridBagLayout_Head);

		jL_OldPswd.setFont(Tahoma11);
		jL_OldPswd.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_OldPswd.setText("Old Password : ");

		jTF_OldPswd.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_OldPswd.setMinimumSize(new Dimension(109, 21));
		jTF_OldPswd.setPreferredSize(new Dimension(109, 21));

		jL_NewPswd.setFont(Tahoma11);
		jL_NewPswd.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_NewPswd.setText("New Password : ");

		jTF_NewPswd.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_NewPswd.setMinimumSize(new Dimension(109, 21));
		jTF_NewPswd.setPreferredSize(new Dimension(109, 21));

		jL_ConPswd.setFont(Tahoma11);
		jL_ConPswd.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_ConPswd.setText("Confirm Password : ");

		jTF_ConPswd.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_ConPswd.setMinimumSize(new Dimension(109, 21));
		jTF_ConPswd.setPreferredSize(new Dimension(109, 21));

		jPanel_Foot.setLayout(flowLayout_Foot);
		flowLayout_Foot.setHgap(30);
		flowLayout_Foot.setVgap(5);

		jPanel_Head.add(jTF_OldPswd,	new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
		jPanel_Head.add(jTF_NewPswd,	new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
		jPanel_Head.add(jTF_ConPswd,	new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
		jPanel_Head.add(jL_OldPswd,		new GridBagConstraints(0, 0, 1, 1, 0.0, 1.0, GridBagConstraints.SOUTHEAST, GridBagConstraints.NONE, new Insets(6, 0, 4, 0), 27, 0));
		jPanel_Head.add(jL_NewPswd,		new GridBagConstraints(0, 1, 1, 1, 0.0, 1.0, GridBagConstraints.SOUTHEAST, GridBagConstraints.NONE, new Insets(6, 2, 8, 1), 0, 0));
		jPanel_Head.add(jL_ConPswd,		new GridBagConstraints(0, 2, 1, 1, 0.0, 1.0, GridBagConstraints.SOUTHEAST, GridBagConstraints.NONE, new Insets(4, 0, 4, 0), 0, 0));

//Foot
		btn_OK.setFont(Tahoma11);
		btn_OK.setBorder(BorderFactory.createRaisedBevelBorder());
		btn_OK.setPreferredSize(new Dimension(73, 25));
		btn_OK.setText("OK");
		btn_OK.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				btn_OK_actionPerformed(ae);
			}
		});

		btn_CANCEL.setFont(Tahoma11);
		btn_CANCEL.setBorder(BorderFactory.createRaisedBevelBorder());
		btn_CANCEL.setPreferredSize(new Dimension(73, 25));
		btn_CANCEL.setText("Cancel");
		btn_CANCEL.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				doDefaultCloseAction();
			}
		});

		jPanel_Foot.add(btn_OK, null);
		jPanel_Foot.add(btn_CANCEL, null);

		getContentPane().add(jPanel_Head, BorderLayout.CENTER);
		getContentPane().add(jPanel_Foot, BorderLayout.SOUTH);
	}

	private void btn_OK_actionPerformed(ActionEvent e)
	{
		boolean loginOK = false;

		if (UserProfile.inBounds())
		{
			if (Functions.checkPassword(UserProfile.getString("USER_PASS").toCharArray(), jTF_OldPswd.getPassword()))
			{
				if (new String(jTF_NewPswd.getPassword()).equals(new String(jTF_ConPswd.getPassword())))
				{
					String chrPSWD = new String(jTF_NewPswd.getPassword()).toUpperCase();
					UserProfile.setString("USER_PASS", Functions.CodePswd(chrPSWD));
					UserProfile.post();
					UserProfile.saveChanges();
					UserProfile.resetPendingStatus(true);
					loginOK = true;
				}
				else
				{
					Functions.ErrorMessage("New Password not Confirmed");
					emptyPswd();
				}
			}
			else
			{
				Functions.ErrorMessage("Old Password not accepted");
				emptyPswd();
			}
		}

		if (loginOK)
			doDefaultCloseAction();
		else
			jTF_OldPswd.requestFocus();
	}

	private void emptyPswd()
	{
		jTF_OldPswd.setText(null);
		jTF_NewPswd.setText(null);
		jTF_ConPswd.setText(null);
	}
}
