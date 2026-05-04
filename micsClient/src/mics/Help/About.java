//-- Ok --//
package mics.Help;

import java.awt.*;
import java.awt.event.*;
import java.net.*;
import java.util.*;

import javax.swing.*;

import com.borland.jbcl.layout.*;
import tools.*;
import mics.*;

public class About extends TaskInFrame
{
	static ResourceBundle		res					= Res.getBundle("mics.Res");

	private JPanel				jPanel_Body			= new JPanel();
	private JPanel				jPanelFoot			= new JPanel();
	private JButton				btn_Ok				= new JButton();
	private FlowLayout			flowLayout_Foot		= new FlowLayout();
	private JLabel				jL_MICS				= new JLabel();
	private FlowLayout			flowLayout_Body		= new FlowLayout();
	private JPanel				jPanel_Inner		= new JPanel();
	private JLabel				jL_PS				= new JLabel();
	private JLabel				jL_HR				= new JLabel();
	private JLabel				jL_and				= new JLabel();
	private VerticalFlowLayout	vFlowLayout_Inner	= new VerticalFlowLayout();
	private JLabel				jL_Logo				= new JLabel();
	private JLabel				jLabel2				= new JLabel();
	private JLabel				jL_for				= new JLabel();

	private JPanel				jPanel_Cycle		= new JPanel();
	private XYLayout			xYLayout1			= new XYLayout();
	private JLabel				jL_Cycle			= new JLabel();
	private JTextField			jTF_Cycle			= new JTextField();
	private JLabel				jL_Remote			= new JLabel();
	private JTextField			jTF_Remote			= new JTextField();
	private JLabel				jL_Local			= new JLabel();
	private JTextField			jTF_Local			= new JTextField();

	public About()
	{
		try
		{
			jbInit();
			jTF_Cycle.setText(Functions.getParamValue("CycleDate"));
			jTF_Remote.setText(Functions.getURL());
			jTF_Local.setText(InetAddress.getLocalHost().toString());
		}
		catch(Exception ex)
		{
			Functions.ErrorMessage(ex.getMessage());
		}
	}

	private void jbInit() throws Exception
	{
		setTitle("About MICS");
		setBounds(0, 0, 400, 442);

		btn_Ok.setBorder(BorderFactory.createRaisedBevelBorder());
		btn_Ok.setPreferredSize(new Dimension(70, 25));
		btn_Ok.setText("Ok");
		btn_Ok.setFont(new Font("Tahoma", 0, 11));
		btn_Ok.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				doDefaultCloseAction();
			}
		});

		jPanelFoot.setLayout(flowLayout_Foot);
		flowLayout_Foot.setVgap(10);
		jPanel_Body.setLayout(flowLayout_Body);

		jL_MICS.setFont(new Font("Tahoma", 1, 18));
		jL_MICS.setForeground(new Color(0, 0, 157));
		jL_MICS.setIconTextGap(4);
		jL_MICS.setText("MindBridge Technologies, Inc.");

		jL_PS.setFont(new Font("Tahoma", 1, 16));
		jL_PS.setForeground(new Color(0, 0, 157));
		jL_PS.setText("W.D.Valeña");

		jL_HR.setFont(new Font("Tahoma", 1, 16));
		jL_HR.setForeground(new Color(0, 0, 157));
		jL_HR.setText(res.getString("MICS_Title"));

		jL_and.setForeground(new Color(0, 0, 157));
		jL_and.setText("designed and developed by :");

		jPanel_Inner.setLayout(vFlowLayout_Inner);
		vFlowLayout_Inner.setVgap(5);
		vFlowLayout_Inner.setHorizontalFill(false);


		jL_Cycle.setFont(new Font("Tahoma", 0, 11));
		jL_Cycle.setText("Current Cycle Date :");
		jPanel_Cycle.setLayout(xYLayout1);

		jTF_Cycle.setBackground(Color.white);
		jTF_Cycle.setBorder(BorderFactory.createEtchedBorder());
		jTF_Cycle.setEditable(false);

		jPanel_Body.setBackground(Color.white);
		jPanel_Inner.setBackground(Color.white);
		jPanel_Cycle.setBackground(Color.white);
		jPanel_Cycle.setBorder(BorderFactory.createEtchedBorder());
		jPanelFoot.setBackground(Color.white);
		jL_Logo.setIcon(new ImageIcon(getClass().getResource("/mics/resources/images/logo.png")));
		jLabel2.setIcon(new ImageIcon(getClass().getResource("/mics/resources/images/cwrr.png")));

		jL_for.setForeground(new Color(0, 0, 157));
		jL_for.setText("for");

		jL_Remote.setFont(new Font("Tahoma", 0, 11));
		jL_Remote.setText("Local Host :");
		jTF_Remote.setBackground(Color.white);
		jTF_Remote.setBorder(BorderFactory.createEtchedBorder());
		jTF_Remote.setEditable(false);

		jL_Local.setFont(new Font("Tahoma", 0, 11));
		jL_Local.setText("Remote Name :");
		jTF_Local.setEditable(false);
		jTF_Local.setBorder(BorderFactory.createEtchedBorder());
		jTF_Local.setBackground(Color.white);

		jPanelFoot.add(btn_Ok);
		jPanel_Body.add(jL_MICS);
		jPanel_Body.add(jPanel_Inner);
		jPanel_Inner.add(jL_Logo);
		jPanel_Inner.add(jL_HR);
		jPanel_Inner.add(jL_and);
		jPanel_Inner.add(jL_PS);
		jPanel_Inner.add(jL_for);
		jPanel_Inner.add(jLabel2);
		jPanel_Inner.add(jPanel_Cycle);
		jPanel_Cycle.add(jL_Cycle,	new XYConstraints(8, 8, -1, -1));
		jPanel_Cycle.add(jTF_Cycle,	new XYConstraints(112, 5, 68, -1));
		jPanel_Cycle.add(jL_Local,	new XYConstraints(33, 32, -1, -1));
		jPanel_Cycle.add(jL_Remote,	new XYConstraints(48, 55, -1, -1));
		jPanel_Cycle.add(jTF_Remote,new XYConstraints(112, 29, 214, -1));
		jPanel_Cycle.add(jTF_Local,	new XYConstraints(112, 52, 214, -1));

		getContentPane().add(jPanel_Body, BorderLayout.CENTER);
		getContentPane().add(jPanelFoot,  BorderLayout.SOUTH);
	}
}
