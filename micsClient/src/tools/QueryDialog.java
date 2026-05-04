package tools;

import java.awt.*;
import java.awt.event.*;
import java.math.*;
import java.util.*;
import javax.swing.*;
import javax.swing.event.*;
import com.borland.dbswing.*;
import com.borland.dx.dataset.*;
import com.borland.jbcl.layout.*;
import mics.*;
import micsClient.*;
import tools.*;

public class QueryDialog extends JDialog
{
	static Font				Sans11				= new Font("Tahoma", 0, 11);
	public boolean			modalResult			= false;

	private TableDataSet	QuerySet			= new TableDataSet();
	private ClientProvider	QuerySet_Provider;

	private String			queryFile			= new String();
	private String			retField			= new String();
	private String			retValue			= new String();
	private String			qFilter				= new String();

	private Vector			V_ORDER				= new Vector(1);
	private Vector			V_KEYS				= new Vector(1);
	private Vector			V_CAPTION			= new Vector(1);
	private Vector			V_WIDTH				= new Vector(1);

	private JPanel			jPanel_Head			= new JPanel();
	private JPanel			jPanel_H1			= new JPanel();
	private BorderLayout	bdrLayout_Head		= new BorderLayout();
	private JLabel			jL_Search			= new JLabel();
	private XYLayout		xYLayout1			= new XYLayout();
	private JPanel			jPanel_Base			= new JPanel();
	private BorderLayout	borderLayout2		= new BorderLayout();
	private JTextField		jTF_Search			= new JTextField();
	private JLabel			jL_Key				= new JLabel();
	private JComboBox		jCB_Key				= new JComboBox();
	private JPanel			jPanel_H2			= new JPanel();
	private JdbNavToolBar	jdbNavBar			= new JdbNavToolBar();
	private TableScrollPane	tSP_Query			= new TableScrollPane();
	private JdbTable		jdbQuery			= new JdbTable();
	private FlowLayout		flowLayout_Base		= new FlowLayout();
	private FlowLayout		flowLayout_H2		= new FlowLayout();
	private JButton			jBtn_Ok				= new JButton();
	private JButton			jBtn_Cancel			= new JButton();

	public QueryDialog(Frame frame, String title, boolean modal)
	{
		super(frame, title, modal);
		try
		{
			jbInit();
			pack();
		}
		catch(Exception ex)
		{
			JOptionPane.showConfirmDialog(this, ex.getMessage(), "Error", JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE) ;
		}
	}

	public QueryDialog()
	{
		this(null, "", true);

		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		Dimension frameSize = this.getSize();

		if (frameSize.height > screenSize.height)
			frameSize.height = screenSize.height;

		if (frameSize.width > screenSize.width)
			frameSize.width = screenSize.width;

		setLocation((screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);
		jdbQuery.requestFocus();
	}

	private void jbInit() throws Exception
	{
		getContentPane().setLayout(borderLayout2);
		setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		addWindowListener(new WindowAdapter()
		{
			public void windowClosing(WindowEvent e)
			{
				this_windowClosing(e);
			}
		});

		jPanel_Head.setLayout(bdrLayout_Head);
		jPanel_H1.setLayout(xYLayout1);
		jL_Search.setFont(Sans11);
		jL_Search.setText("Search :");

		jTF_Search.setBorder(BorderFactory.createLoweredBevelBorder());
		jTF_Search.addKeyListener(new KeyAdapter()
		{
			public void keyPressed(KeyEvent e)
			{
				jTF_Search_keyPressed(e);
			}
		});

		jL_Key.setFont(Sans11);
		jL_Key.setText("Search Field :");

		jdbNavBar.setFloatable(false);
		jdbNavBar.setButtonStateInsert(JdbNavToolBar.HIDDEN);
		jdbNavBar.setButtonStateDelete(JdbNavToolBar.HIDDEN);
		jdbNavBar.setButtonStatePost(JdbNavToolBar.HIDDEN);
		jdbNavBar.setButtonStateCancel(JdbNavToolBar.HIDDEN);
		jdbNavBar.setButtonStateDitto(JdbNavToolBar.HIDDEN);
		jdbNavBar.setButtonStateSave(JdbNavToolBar.HIDDEN);
		jdbNavBar.setButtonStateRefresh(JdbNavToolBar.HIDDEN);
		jdbNavBar.setDataSet(QuerySet);

		jCB_Key.setBorder(null);
		jCB_Key.setFont(Sans11);
		jCB_Key.setSelectedItem(null);
		jCB_Key.addPopupMenuListener(new PopupMenuListener()
		{
			int vType;

			public void popupMenuWillBecomeVisible(PopupMenuEvent e)
			{
				vType = 1;
			}

			public void popupMenuWillBecomeInvisible(PopupMenuEvent e)
			{
				if (vType <= 1)
					jCB_Key_SetSort(e);

				vType = 0;
			}

			public void popupMenuCanceled(PopupMenuEvent e)
			{
				vType = 2;
			}
		});

		flowLayout_H2.setHgap(0);
		flowLayout_H2.setVgap(0);
		jPanel_Head.add(jPanel_H1,	BorderLayout.CENTER);
		jPanel_H1.add(jL_Search,	 new XYConstraints(5, 11, -1, -1));
		jPanel_H1.add(jTF_Search,    new XYConstraints(48, 8, 117, 21));
		jPanel_H1.add(jL_Key,		 new XYConstraints(219, 11, -1, -1));
		jPanel_H1.add(jCB_Key,		 new XYConstraints(289, 6, 141, -1));

		jPanel_Head.add(jPanel_H2,	BorderLayout.EAST);
		jPanel_H2.add(jdbNavBar);

		jPanel_Base.setLayout(flowLayout_Base);
		flowLayout_Base.setAlignment(FlowLayout.CENTER);
		flowLayout_Base.setHgap(50);
		flowLayout_Base.setVgap(5);

		jBtn_Ok.setFont(Sans11);
		jBtn_Ok.setBorder(BorderFactory.createRaisedBevelBorder());
		jBtn_Ok.setPreferredSize(new Dimension(72, 26));
		jBtn_Ok.setSelected(true);
		jBtn_Ok.setText("Ok");
		jBtn_Ok.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jBtn_Ok_actionPerformed(e);
			}
		});

		jBtn_Cancel.setFont(Sans11);
		jBtn_Cancel.setBorder(BorderFactory.createRaisedBevelBorder());
		jBtn_Cancel.setPreferredSize(new Dimension(72, 26));
		jBtn_Cancel.setBorderPainted(true);
		jBtn_Cancel.setText("Cancel");
		jBtn_Cancel.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				jBtn_Cancel_actionPerformed(e);
			}
		});

		jPanel_Base.add(jBtn_Ok);
		jPanel_Base.add(jBtn_Cancel);

		jPanel_H2.setLayout(flowLayout_H2);

		jdbQuery.setDataSet(QuerySet);
		QuerySet.setEditable(false);
		QuerySet.setEnableInsert(false);
		QuerySet.setEnableUpdate(false);
		QuerySet.setEnableDelete(false);

		tSP_Query.setAutoscrolls(true);
		tSP_Query.getViewport().add(jdbQuery);

		getContentPane().add(jPanel_Head,	BorderLayout.NORTH);
		getContentPane().add(tSP_Query,		BorderLayout.CENTER);
		getContentPane().add(jPanel_Base,	BorderLayout.SOUTH);
	}

	public void setCaption(String title)
	{
		setTitle(title);
	}

	public void setQueryFile(String queryfile)
	{
		queryFile = queryfile;
	}

	public void setReturnField(String retfield)
	{
		retField = retfield;
	}

	public String getReturnValue()
	{
		return retValue;
	}

	public void setQFilter(String qfilter)
	{
		qFilter = qfilter;
	}

	public boolean ExecuteQuery()
	{
		TableDataSet	QueryLib = new TableDataSet();
		ClientProvider	QueryLib_Provider;
		String			SQLQuery;

		QueryLib.close();
		QueryLib_Provider = new ClientProvider("select Q_SET, Q_FILE, Q_CAPTION, Q_WIDTH, Q_FIELD, Q_ORDER, Q_KEYS, Q_SQL from QueryLibrary where Q_SET = '" + queryFile + "'", null);
		QueryLib.setProvider(QueryLib_Provider);
		QueryLib.open();
		if (!QueryLib.inBounds())
		{
			JOptionPane.showConfirmDialog(this, "Query Set [" + queryFile + "] not in Library!", "Error",
				JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE) ;
			QueryLib.close();
			hide();
			return false;
		}

		setQ_Vector(QueryLib.getString("Q_ORDER"), V_ORDER);
		setQ_Vector(QueryLib.getString("Q_KEYS"), V_KEYS);
		setQ_Vector(QueryLib.getString("Q_CAPTION"), V_CAPTION);
		setQ_Vector(QueryLib.getString("Q_WIDTH"), V_WIDTH);

		for (int x = 0; x < V_KEYS.size(); x++)
			jCB_Key.addItem(makeObj((String) V_KEYS.elementAt(x)));


		if (qFilter.length() == 0)
			SQLQuery = QueryLib.getString("Q_SQL");
		else
			SQLQuery = QueryLib.getString("Q_SQL") + " where " + qFilter;

		QuerySet.close();
		QuerySet_Provider = new ClientProvider(SQLQuery, null);
		QuerySet.setProvider(QuerySet_Provider);
		try
		{
			QuerySet.open();
			int i = 0;
			for (int x = 0; x < QuerySet.getColumnCount(); x++)
			{
				Column qCol = QuerySet.getColumn(x);
				if (!qCol.isHidden())
				{
					qCol.setCaption((String) V_CAPTION.elementAt(i));
					qCol.setWidth(new Integer((String) V_WIDTH.elementAt(i)).intValue());
					if (qCol.getDataType() == Variant.DATE)
						qCol.setDisplayMask("MM/dd/yyyy");
					else if (qCol.getDataType() == Variant.FLOAT)
						qCol.setDisplayMask("###,###,###.00##");

					i++;
				}
			}
			return true;
		}
		catch (DataSetException ex)
		{
			JOptionPane.showConfirmDialog(this,
				ex.getMessage() + "\n" +
				QueryLib.getString("Q_SQL"), "SQL Command Error",
				JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE) ;
			return false;
		}
		finally
		{
			QueryLib.close();
		}
	}

	private Object makeObj(final String item)
	{
		return new Object()
		{
			public String toString()
			{
				return item;
			}
		};
	}

	private void this_windowClosing(WindowEvent e)
	{
		QuerySet.close();
	}

	private void setQ_Vector(String qField, Vector vField)
	{
		int bchar = 0;
		for (int x = 0; x < qField.length(); x++)
		{
			if (qField.charAt(x) == '\n')
			{
				vField.addElement(qField.substring(bchar, x));
				bchar = x + 1;
			}
		}
		vField.addElement(qField.substring(bchar, qField.length()));
	}

	private void Btn_Go()
	{
		String dField = V_ORDER.elementAt(jCB_Key.getSelectedIndex()).toString();

		DataRow	locateRow	= new DataRow(QuerySet, new String[] {dField});
		Column	qCol		= locateRow.getColumn(0);

		int dType = qCol.getDataType();
		switch (dType)
		{
			case Variant.BIGDECIMAL:
				try
				{
					locateRow.setBigDecimal(dField, new BigDecimal(jTF_Search.getText().trim()));
					QuerySet.locate(locateRow, Locate.FIRST);
				}
				catch (Exception ex)
				{
					JOptionPane.showConfirmDialog(this,
						ex.getMessage(), "Number Format Error",
						JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE) ;
				}
				break;
			case Variant.DATE:
				try
				{
					Calendar calendar = Calendar.getInstance();
					calendar.clear();
					calendar.set
					(
						new Integer(jTF_Search.getText().substring(6, 10)).intValue(),
						new Integer(jTF_Search.getText().substring(3, 5)).intValue(),
						new Integer(jTF_Search.getText().substring(0, 2)).intValue()
					);
					locateRow.setDate(dField, new java.sql.Date(calendar.getTimeInMillis()));
					QuerySet.locate(locateRow, Locate.FIRST);
				}
				catch (Exception ex)
				{
					JOptionPane.showConfirmDialog(this, ex.getMessage() + "\n Date Format is : MM/DD/YYYY", "Date Format Error",
						JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE) ;
				}
				break;
			default:
				locateRow.setString(dField, jTF_Search.getText().trim());
				QuerySet.locate(locateRow, Locate.FIRST | Locate.PARTIAL);
		}
	}

	private void jCB_Key_SetSort(PopupMenuEvent e)
	{
		QuerySet.setSort(new SortDescriptor(new String[] {V_ORDER.elementAt(jCB_Key.getSelectedIndex()).toString()}));
	}

	private void jBtn_Ok_actionPerformed(ActionEvent e)
	{
		Variant var = new Variant();

		QuerySet.getVariant(retField, var);
		retValue = var.toString();
		modalResult = true;
		hide();
	}

	private void jBtn_Cancel_actionPerformed(ActionEvent e)
	{
		modalResult = false;
		retValue = null;
		hide();
	}

	private void jTF_Search_keyPressed(KeyEvent e)
	{
		if (e.getKeyCode() == KeyEvent.VK_ENTER)
			Btn_Go();
	}
}
