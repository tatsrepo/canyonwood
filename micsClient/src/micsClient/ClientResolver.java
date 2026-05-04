//-- Ok --//
package micsClient;

import java.rmi.*;

import com.borland.dx.dataset.*;
import micsServer.*;
import tools.*;

public class ClientResolver extends Resolver
{
	private static	String		hostName = Functions.getURL();
	private			String		SQLQuery;
	private			Column[]	paramRow;
	private			String[]	keyColumns;

	public ClientResolver(String sqlquery, String[] keycolumns)
	{
		super();
		SQLQuery	= sqlquery;
		keyColumns	= keycolumns;
		paramRow	= null;
	}
	public ClientResolver(String sqlquery, Column[] paramrow, String[] keycolumns)
	{
		super();
		SQLQuery	= sqlquery;
		paramRow	= paramrow;
		keyColumns	= keycolumns;
	}

	public void resolveData(DataSet dataSet) throws DataSetException
	{
		try
		{
			micsServerAPI server = (micsServerAPI) Naming.lookup("//" + hostName);

			ProviderHelp.startResolution(dataSet.getStorageDataSet(), true);
			DataSetData changes = DataSetData.extractDataSetChanges(dataSet);
			DataSetData errors  = server.resolveMICSChanges(changes, SQLQuery, paramRow, keyColumns);
			if (errors != null)
				handleErrors(dataSet,errors);

			dataSet.resetPendingStatus(true);
		}
		catch (DataSetException ex)
		{
			dataSet.resetPendingStatus(false);
			throw ex;
		}
		catch (NotBoundException ex)
		{
			dataSet.resetPendingStatus(false);
			throw new DataSetException("No Data server avaliable.");
		}
		catch (Exception ex)
		{
			dataSet.resetPendingStatus(false);
			String error = ex.getMessage();
			if (error == null)
				error = "Couldn't connect to RMI Server on host: " + hostName;

			throw new DataSetException(error);
		}
		finally
		{
			ProviderHelp.endResolution(dataSet.getStorageDataSet());
		}
	}

	private void handleErrors(DataSet dataSet, DataSetData errors) throws DataSetException
	{
		TableDataSet errorDataSet = new TableDataSet();
		errors.loadDataSet(errorDataSet);
		long internalRow;
		errorDataSet.first();
		do
		{
			internalRow = errorDataSet.getLong(0);
			dataSet.resetPendingStatus(internalRow,false);
		} while (errorDataSet.next());

		dataSet.resetPendingStatus(true);

		errorDataSet.first();
		internalRow = errorDataSet.getLong(0);
		dataSet.goToInternalRow(internalRow);
		DataSetException ex = (DataSetException)errorDataSet.getObject(1);
		throw ex;
	}

	public void setResolveParams(int idx, String sValue)
	{
		paramRow[idx].setDefault(sValue);
	}
}
