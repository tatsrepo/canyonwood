package micsServer;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.InetAddress;
import java.rmi.AlreadyBoundException;
import java.rmi.ConnectException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Calendar;
import java.util.TooManyListenersException;

import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JOptionPane;

import com.borland.dx.dataset.Column;
import com.borland.dx.dataset.DataSet;
import com.borland.dx.dataset.DataSetData;
import com.borland.dx.dataset.DataSetException;
import com.borland.dx.dataset.MetaDataUpdate;
import com.borland.dx.dataset.ParameterRow;
import com.borland.dx.dataset.ReadRow;
import com.borland.dx.dataset.ReadWriteRow;
import com.borland.dx.dataset.ResolverAdapter;
import com.borland.dx.dataset.TableDataSet;
import com.borland.dx.dataset.UpdateMode;
import com.borland.dx.dataset.Variant;
import com.borland.dx.sql.dataset.ConnectionDescriptor;
import com.borland.dx.sql.dataset.Database;
import com.borland.dx.sql.dataset.Load;
import com.borland.dx.sql.dataset.QueryDataSet;
import com.borland.dx.sql.dataset.QueryDescriptor;
import com.borland.dx.sql.dataset.QueryResolver;
import com.borland.jb.util.ErrorResponse;

public class micsServerApp extends UnicastRemoteObject implements micsServerAPI
{
	private String				serviceURL;
	private	micsServerFrame		frame;
	private static File			tempfile;

	String	url;
	String	driver;
	String	jndi;
	String	username;
	String	password;
	String	localHost;

	public static void main(String[] args)
	{
		if (args.length != 3)
		{
			System.out.println("Usage: micsServer url driver");
			System.out.println("   ex: micsServer jdbc:odbc:<ODBCName> sun.jdbc.odbc.JdbcOdbcDriver <jndiName>");
			System.exit(1);
		}

		micsServerApp micsServerApp = null;
		try
		{
			tempfile = createTempFile("micsServer", "log");
			writeLog("[Start Log Entry]\n");
			micsServerApp = new micsServerApp(args);
			micsServerApp.bindToNamingService();
		}
		catch (Exception ex)
		{
			writeLog(ex.getMessage() + "\n");
			ex.printStackTrace();
			System.exit(1);
		}
	}

	public micsServerApp(String[] args) throws RemoteException
	{
//		ODBC url	= "jdbc:odbc:MICS3Java";
//		driver		= "sun.jdbc.odbc.JdbcOdbcDriver";

//		mySQL url	= "jdbc:mysql://localhost/myMICS";
//		driver		= "com.mysql.jdbc.Driver";

		url			= args[0];
		driver		= args[1];
		jndi		= args[2];
		username	= "";
		password	= "";

		try
		{
			Class.forName(driver).newInstance();
		}
		catch (Exception e)
		{
			e.printStackTrace();
			writeLog(e.getMessage() + "\n[End - Log Entry]");
			System.exit(1);
		}
		frame = new micsServerFrame(this);
		frame.pack();

		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		Dimension frameSize = frame.getSize();

		if (frameSize.height > screenSize.height)
			frameSize.height = screenSize.height;

		if (frameSize.width > screenSize.width)
			frameSize.width = screenSize.width;

		frame.setLocation((screenSize.width - frameSize.width) / 2, (screenSize.height - frameSize.height) / 2);
		frame.setVisible(true);
	}

	void bindToNamingService() throws Exception
	{
		InetAddress addr = InetAddress.getLocalHost();

		localHost	= addr.getHostName();
		serviceURL	= "//" + localHost + "/" + jndi;
		try
		{
			Naming.bind(serviceURL, this);
			updateFrame();
		}
		catch (AlreadyBoundException ex)
		{
			if (JOptionPane.showConfirmDialog(frame, ex.getMessage()
				+ "\nAnother server is already registered, do you want to override that server?", "MICS Server",
				JOptionPane.YES_NO_OPTION, 	JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION)
			{
				writeLog(ex.getMessage());
				Naming.rebind(serviceURL, this);
				updateFrame();
			}
			else
				writeLog(ex.getMessage() + "\n[End - Log Entry]");
				System.exit(1);
		}
		catch (ConnectException ex)
		{
			JOptionPane.showConfirmDialog(frame, ex.getMessage()
				+ "\nConnection was refused. Make sure RMIRegistry is running.", "MICS Server",
				JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE);
			writeLog(ex.getMessage() + "\n[End - Log Entry]");
			System.exit(1);
		}
		catch (Exception ex)
		{
			writeLog(ex.getMessage());
		}
	}

	void updateFrame()
	{
		frame.urlField.setText(url);
		frame.driverField.setText(driver);
		frame.hostnameField.setText(localHost);
	}

	void closing()
	{
		try
		{
			Naming.unbind(serviceURL);
			writeLog("\n[Normal End - Log Entry]");
		}
		catch (Exception e)
		{
			writeLog(e.getMessage());
		}
	}

	public int execMICSSQL(String SQLExec) throws RemoteException, DataSetException
	{
		int			res	= 0;
		Database    db	= new Database();

		try
		{
			frame.incrementExec();
			db.setConnection(new ConnectionDescriptor(url, username, password, false, driver));
			res = db.executeStatement(SQLExec);
			db.commit();
		}
		catch(DataSetException ex)
		{
			writeLog(" SQL: " + SQLExec);
			throw ex;
		}
		catch(Exception ex)
		{
			writeLog(ex.getMessage());
		}
		finally
		{
			db.closeConnection();
		}
		return res;
	}

	public DataSetData provideMICSData(String SQLQuery, Column[] col4Row) throws RemoteException, DataSetException
	{
		Database		db			= new Database();
		QueryDataSet	qds			= new QueryDataSet();
		ParameterRow	paramRow	= new ParameterRow();

		frame.incrementProvide();
		try
		{
			if (col4Row != null)
				setParams(paramRow, col4Row);

			qds.setQuery(new QueryDescriptor(db, SQLQuery, col4Row == null ? null:paramRow, true, Load.ALL));
			db.setConnection(new ConnectionDescriptor(url, username, password, false, driver));
			qds.open();
			DataSetData data = DataSetData.extractDataSet(qds);
			return data;
		}
		catch(DataSetException ex)
		{
			writeLog(" SQL: " + SQLQuery);
			throw ex;
		}
		finally
		{
			qds.close();
			db.closeConnection();
		}
	}

	public DataSetData resolveMICSChanges(DataSetData changes, String SQLQuery, Column[] col4Row, String[] keyColumns) throws RemoteException, DataSetException
	{
		Database		db			= new Database();
		QueryDataSet	qds			= new QueryDataSet();
		QueryResolver	qr			= new QueryResolver();
		ResolverHelp	rh			= new ResolverHelp();
		ParameterRow	paramRow	= new ParameterRow();

		frame.incrementResolve();
		try
		{
			if (col4Row != null)
				setParams(paramRow, col4Row);

			qds.setQuery(new QueryDescriptor(db, SQLQuery, col4Row == null ? null:paramRow, true, Load.ALL));
			db.setConnection(new ConnectionDescriptor(url, username, password, false, driver));
			qr.setDatabase(db);
			qr.addResolverListener(rh);
			qr.setUpdateMode(UpdateMode.KEY_COLUMNS);
			qds.setResolver(qr);
			qds.setMaxRows(0);

			qds.open();
			changes.loadDataSet(qds);

			qds.close();
			qds.setMetaDataUpdate(MetaDataUpdate.TABLENAME + MetaDataUpdate.PRECISION + MetaDataUpdate.SCALE);
			qds.open();

			for (int i = 0; i < keyColumns.length; i++)
				qds.setRowId(keyColumns[i], true);

			qds.saveChanges();
			return rh.getErrors();
		}
		catch(DataSetException ex)
		{
			writeLog(ex.getMessage() + "\nSQL: " + qds.getQuery().toString());
			throw ex;
		}
		catch (TooManyListenersException ex)
		{
			writeLog(ex.getMessage());
			throw new DataSetException(ex.getMessage());
		}
		finally
		{
			qds.close();
			db.closeConnection();
		}
	}
	//-------------------------------------------------------------------------
	private class ResolverHelp extends ResolverAdapter
	{
		TableDataSet errorDataSet;

		static final String internalRow	= "INTERNALROW";
		static final String exception	= "EXCEPTION";

		public void insertError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response) throws DataSetException
		{
			handleError(dataSet, ex, response);
		}

		public void deleteError(DataSet dataSet, ReadWriteRow row, DataSetException ex, ErrorResponse response) throws DataSetException
		{
			handleError(dataSet, ex, response);
		}

		public void updateError(DataSet dataSet, ReadWriteRow row, ReadRow oldRow, ReadWriteRow updRow, DataSetException ex, ErrorResponse response) throws DataSetException
		{
			handleError(dataSet, ex, response);
		}

		DataSetData getErrors() throws DataSetException
		{
			return errorDataSet == null ? null : DataSetData.extractDataSet(errorDataSet);
		}

		private void handleError(DataSet dataSet, DataSetException ex, ErrorResponse response) throws DataSetException
		{
			createErrorDataSet();
			errorDataSet.insertRow(false);
			errorDataSet.setLong(internalRow, dataSet.getLong(internalRow));
			errorDataSet.setObject(exception, ex);
			errorDataSet.post();
			response.ignore();
		}

		private void createErrorDataSet() throws DataSetException
		{
			if (errorDataSet != null)
				return;

			errorDataSet = new TableDataSet();
			errorDataSet.setColumns(new Column[] {new Column(internalRow, internalRow, Variant.LONG), new Column(exception, exception, Variant.OBJECT), });
			errorDataSet.open();
		}
	}

	private static File createTempFile(String fname, String ext) throws IOException
	{
		File file;

		String path = System.getProperty("java.io.tmpdir");
		int count = 0;

		for (file = new File(path + fname + count++ +"." + ext); file.exists(); file = new File(path + fname + count++ +"." + ext));
		(new FileOutputStream(file)).close();
		return file;
	}

	private static void writeLog(String msg)
	{
		try
		{
			FileWriter filewriter = new FileWriter(tempfile, true);
			filewriter.write(msg, 0, msg.length());
			filewriter.flush();
			filewriter.close();
		}
		catch (IOException ex)
		{
			JOptionPane.showConfirmDialog(null, ex.getMessage()
				+ "Cannot write to log file",
				"MICS Server",
				JOptionPane.DEFAULT_OPTION,
				JOptionPane.ERROR_MESSAGE);
		}
	}

	private void setParams(ParameterRow paramRow, Column[] col4Row)
	{
		paramRow.setColumns(col4Row);
		for (int i = 0; i < col4Row.length; i++)
		{
			if (col4Row[i].getDefault() != null)
			{
				switch (col4Row[i].getDataType())
				{
					case Variant.BIGDECIMAL:
						paramRow.setBigDecimal(col4Row[i].getColumnName(), new BigDecimal(col4Row[i].getDefault()));
						break;
					case Variant.DATE:
						Calendar calendar = Calendar.getInstance();
						calendar.clear();
						calendar.set
							(
							new Integer(col4Row[i].getDefault().substring(6, 10)).intValue(),
							new Integer(col4Row[i].getDefault().substring(3, 5)).intValue(),
							new Integer(col4Row[i].getDefault().substring(0, 2)).intValue()
							);
						paramRow.setDate(col4Row[i].getColumnName(), new java.sql.Date(calendar.getTimeInMillis()));
						break;
					default:
						paramRow.setString(col4Row[i].getColumnName(), col4Row[i].getDefault());
				}
			}
		}
	}
}
