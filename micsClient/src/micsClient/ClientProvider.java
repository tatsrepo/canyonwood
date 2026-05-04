//-- Ok --//
package micsClient;

import java.rmi.*;

import com.borland.dx.dataset.*;
import micsServer.*;
import tools.*;

public class ClientProvider extends Provider
{
	private static	String		hostName = Functions.getURL();
	private			String		SQLQuery;
	private			Column[]	paramRow;

	public ClientProvider(String sqlquery)
	{
		super();
		SQLQuery = sqlquery;
		paramRow = null;
	}

	public ClientProvider(String sqlquery, Column[] paramrow)
	{
		super();
		SQLQuery = sqlquery;
		paramRow = paramrow;
	}

	public void provideData(StorageDataSet dataSet, boolean toOpen) throws DataSetException
	{
		String serverName = "//" + hostName;
		try
		{
			micsServerAPI server = (micsServerAPI) Naming.lookup(serverName);
			DataSetData data = server.provideMICSData(SQLQuery, paramRow);
			dataSet.empty();
			data.loadDataSet(dataSet);
		}
		catch (NotBoundException ex)
		{
			throw new DataSetException("MICS Data Server " + hostName + " not avaliable");
		}
		catch (DataSetException ex)
		{
			throw ex;
		}
		catch (Exception ex)
		{
			String error = ex.getMessage();
			if (error == null)
				error = "Couldn't connect to RMI Server (" + hostName + ")";

			throw new DataSetException(error + " : Query = " + SQLQuery);
		}
	}

	public String getSQLQuery()
	{
		return SQLQuery;
	}

	public void setProvideParams(int idx, String sValue)
	{
		paramRow[idx].setDefault(sValue);
	}
}
