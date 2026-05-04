//-- Ok --//
package mics;

import java.awt.*;
import java.awt.event.*;
import java.util.*;

import javax.swing.*;

import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jbcl.layout.*;
import micsClient.*;
import tools.*;
import java.awt.Dimension;

public class Login extends JInternalFrame
{
	static ResourceBundle		res					= Res.getBundle("mics.Res");
	static Font					Tahoma11			= new Font("Tahoma", Font.PLAIN, 11);

	private DBDisposeMonitor	dBDisposeMonitor	= new DBDisposeMonitor();

	private TableDataSet		UserProfile			= new TableDataSet();
	private ClientProvider		UserProfile_Provider;
	private ClientResolver		UserProfile_Resolver;

	private TableDataSet		CompanyProfile		= new TableDataSet();
	private ClientProvider		CompanyProfile_Provider;

	private JPanel				jPanel_Head			= new JPanel();
	private VerticalFlowLayout	vFlowL				= new VerticalFlowLayout();
	private JLabel				jL_Title			= new JLabel();
	private JLabel				jL_Logo				= new JLabel();

	private BorderLayout		bdrL_this			= new BorderLayout();
	private GridBagLayout		gBagL_Body			= new GridBagLayout();
	private JPanel				jPanel_Body			= new JPanel();
	private JLabel				jL_User				= new JLabel();
	private JTextField			jUSER				= new UCTextField();
	private JLabel				jL_Pswd				= new JLabel();
	private JPasswordField		jPSWD				= new JPasswordField();

	private JPanel				jPanel_Foot			= new JPanel();
	private FlowLayout			flowLayout_Foot		= new FlowLayout();
	private JButton				btn_OK				= new JButton();
	private JButton				btn_CANCEL			= new JButton();

	private Column				param_Login			= new Column();
	private Column				param_Company		= new Column();

	public Login()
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

	private void jbInit() throws Exception
	{
		dBDisposeMonitor.setDataAwareComponentContainer(this);
		setBounds(0, 0, 357, 256);
		setFrameIcon(new ImageIcon(getClass().getResource("resources/icons/users.png")));
		setTitle("Login");
		getContentPane().setBackground(Color.white);

// Parameter Row
		param_Login.setColumnName("user");
		param_Login.setDataType(Variant.STRING);

		param_Company.setColumnName("comp");
		param_Company.setDataType(Variant.STRING);

// User Profile
		UserProfile_Provider = new ClientProvider("select USER_ID, USER_PASS, USER_LEVEL, USER_NAME, USER_DEPT, USER_COMP from UserProfile where USER_ID = :user", new Column[] {param_Login});
		UserProfile.setProvider(UserProfile_Provider);

		UserProfile_Resolver = new ClientResolver(UserProfile_Provider.getSQLQuery(), new Column[] {param_Login}, new String[] {"USER_ID"});
		UserProfile.setResolver(UserProfile_Resolver);

// Company Profile
		CompanyProfile_Provider = new ClientProvider("select COMP_CODE, COMP_NAME from CompanyProfile where COMP_CODE = :comp",  new Column[] {param_Company});
		CompanyProfile.setProvider(CompanyProfile_Provider);

// Components
		jPanel_Body.setLayout(gBagL_Body);

		jL_User.setFont(Tahoma11);
		jL_User.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_User.setText("User ID : ");

		jUSER.setBackground(Color.white);
		jUSER.setBorder(BorderFactory.createEtchedBorder());
		jUSER.setMinimumSize(new Dimension(109, 21));
		jUSER.setPreferredSize(new Dimension(109, 21));

		jL_Pswd.setFont(Tahoma11);
		jL_Pswd.setHorizontalAlignment(SwingConstants.RIGHT);
		jL_Pswd.setText("Password : ");

		jPSWD.setBorder(BorderFactory.createEtchedBorder());
		jPSWD.setMinimumSize(new Dimension(109, 21));
		jPSWD.setPreferredSize(new Dimension(109, 21));

		jPanel_Head.setBackground(Color.white);
		jPanel_Head.setLayout(vFlowL);
		jPanel_Body.setBackground(Color.white);
		jPanel_Foot.setBackground(Color.white);

		jL_Title.setFont(new Font("Tahoma", 1, 14));
		jL_Title.setBackground(Color.white);
		jL_Title.setForeground(new Color(0, 0, 157));
		jL_Title.setHorizontalAlignment(SwingConstants.CENTER);
		jL_Title.setText(res.getString("MICS_Title"));

		bdrL_this.setVgap(5);
		flowLayout_Foot.setVgap(10);
		jL_Logo.setHorizontalAlignment(SwingConstants.CENTER);
		jL_Logo.setIcon(new ImageIcon(this.getClass().getResource("resources/images/logo.png")));
		jL_Logo.setText("");
		jPanel_Body.add(jUSER,	new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
		jPanel_Body.add(jPSWD,	new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 0, 0, 0), 0, 0));
		jPanel_Body.add(jL_User,new GridBagConstraints(0, 0, 1, 1, 0.0, 1.0, GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(6, 0, 4, 0), 27, 0));
		jPanel_Body.add(jL_Pswd,new GridBagConstraints(0, 1, 1, 1, 0.0, 1.0, GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(6, 2, 8, 1), 0, 0));
		jPanel_Head.add(jL_Title);
		jPanel_Head.add(jL_Logo);

		jPanel_Foot.setLayout(flowLayout_Foot);
		jPanel_Foot.setBorder(null);
		flowLayout_Foot.setHgap(20);

		btn_OK.setText("OK");
		btn_OK.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				btn_OK_actionPerformed(ae);
			}
		});
		btn_OK.setFont(Tahoma11);
		btn_OK.setBorder(BorderFactory.createRaisedBevelBorder());
		btn_OK.setPreferredSize(new Dimension(73, 25));

		btn_CANCEL.setFont(Tahoma11);
		btn_CANCEL.setText("Cancel");
		btn_CANCEL.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				btn_CANCEL_actionPerformed(ae);
			}
		});
		btn_CANCEL.setBorder(BorderFactory.createRaisedBevelBorder());
		btn_CANCEL.setPreferredSize(new Dimension(73, 25));

		jPanel_Foot.add(btn_OK);
		jPanel_Foot.add(btn_CANCEL);

		getContentPane().setLayout(bdrL_this);
		getContentPane().add(jPanel_Head, BorderLayout.NORTH);
		getContentPane().add(jPanel_Body, BorderLayout.CENTER);
		getContentPane().add(jPanel_Foot, BorderLayout.SOUTH);
	}

	private void btn_OK_actionPerformed(ActionEvent ae)
	{
		boolean loginOK		= false;
		boolean firstLog	= false;

		Functions.setCursorBusy();
		try
		{
			UserProfile_Provider.setProvideParams(0, jUSER.getText().trim());
			UserProfile.refresh();
			if (UserProfile.inBounds())
			{
				if (UserProfile.getString("USER_PASS").trim().length() == 0)
				{
					UserProfile_Resolver.setResolveParams(0, jUSER.getText().trim());
					String chrPSWD = new String(jPSWD.getPassword()).toUpperCase();
					UserProfile.setString("USER_PASS", Functions.CodePswd(chrPSWD));
					UserProfile.post();
					UserProfile.saveChanges();
					UserProfile.resetPendingStatus(true);
					firstLog = true;
				}

				if (Functions.checkPassword(UserProfile.getString("USER_PASS").toCharArray(), jPSWD.getPassword()))
				{
					Functions.setUSER_ID(UserProfile.getString("USER_ID").trim());
					Functions.setUSER_LEVEL(UserProfile.getShort("USER_LEVEL"));
					Functions.setUSER_NAME(UserProfile.getString("USER_NAME").trim());
					Functions.setUSER_DEPT(UserProfile.getString("USER_DEPT").trim());
					Functions.setUSER_COMP(UserProfile.getString("USER_COMP").trim());

					CompanyProfile_Provider.setProvideParams(0, Functions.getUSER_COMP());
					CompanyProfile.refresh();

					Functions.getMICSMain().jL_User.setText("User : " + Functions.getUSER_NAME());
					Functions.getMICSMain().jL_Title.setText(CompanyProfile.getString("COMP_NAME").trim());
					Functions.getMICSMain().jL_Cycle.setText("Cycle : " + Functions.getParamValue("CycleDate"));

					loginOK = true;
				}
				else
				{
					Functions.ErrorMessage("Password not accepted!");
					jPSWD.requestFocus();
				}
			}
			else
			{
				Functions.ErrorMessage("User ID not accepted!");
				jUSER.requestFocus();
			}
			if (loginOK)
			{
				Functions.createMenus();
				Functions.getMICSMain().add(Functions.getMICSMain().menuBar, BorderLayout.NORTH);
				Functions.getMICSMain().add(Functions.getMICSMain().statusPanel, BorderLayout.SOUTH);
				if (firstLog)
					Functions.ConfirmMessage(getTitle(), "Initial Login.\n Password created.", JOptionPane.DEFAULT_OPTION);

				dispose();
			}
		}
		catch (DataSetException ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
		Functions.setCursorNormal();
	}

	private void btn_CANCEL_actionPerformed(ActionEvent e)
	{
		if (!Functions.isApplet())
			System.exit(0);
		else
			dispose();
	}
}
