package micsServer;

import java.rmi.Remote;
import java.rmi.RemoteException;

import com.borland.dx.dataset.Column;
import com.borland.dx.dataset.DataSetData;
import com.borland.dx.dataset.DataSetException;

public interface micsServerAPI extends Remote
{
	int execMICSSQL(String SQLExec) throws RemoteException, DataSetException;
	DataSetData provideMICSData(String sqlQuery, Column[] col4Row) throws RemoteException, DataSetException;
	DataSetData resolveMICSChanges(DataSetData changes, String sqlQuery, Column[] col4Row, String[] keyColumns) throws RemoteException, DataSetException;
}
