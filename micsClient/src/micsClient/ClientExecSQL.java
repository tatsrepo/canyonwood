//-- Ok --//
package micsClient;

import java.rmi.*;

import com.borland.dx.dataset.*;
import com.borland.dx.sql.dataset.*;
import micsServer.*;
import tools.*;

public class ClientExecSQL extends Database
{
	private String hostName;
	private String SQLQuery;

	public ClientExecSQL()
	{
		super();
		hostName = Functions.getURL();
	}
	
	public void execSQL(String sqlquery)
	{
		SQLQuery = sqlquery;
		execSQL();
	}

	public void execSQL() throws DataSetException
	{
		String serverName = "//" + hostName;
		try
		{
			micsServerAPI server = (micsServerAPI) Naming.lookup(serverName);
			server.execMICSSQL(SQLQuery);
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

			throw new DataSetException(error);
		}
	}
}
