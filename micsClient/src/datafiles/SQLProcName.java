package datafiles;

import com.borland.dx.dataset.TableDataSet;
import com.borland.dx.dataset.Column;
import com.borland.dx.dataset.Variant;

public class SQLProcName extends TableDataSet
{
	public Column	ProcSQL_NAME = new Column();
	
	public SQLProcName()
	{
		super();

		ProcSQL_NAME.setCaption("Process Name");
		ProcSQL_NAME.setColumnName("SQL_NAME");
		ProcSQL_NAME.setDataType(Variant.STRING);
		ProcSQL_NAME.setPreferredOrdinal(0);
		ProcSQL_NAME.setServerColumnName("SQL_NAME");
		ProcSQL_NAME.setSqlType(0);
	}
}
