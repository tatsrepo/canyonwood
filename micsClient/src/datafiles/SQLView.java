package datafiles;

import com.borland.dx.dataset.*;

public class SQLView extends TableDataSet
{
	public Column	SQL_NAME	= new Column();
	public Column	SQL_COMMAND	= new Column();
	
	public SQLView()
	{
		super();

		SQL_NAME.setCaption("N a m e");
		SQL_NAME.setColumnName("SQL_NAME");
		SQL_NAME.setDataType(Variant.STRING);
		SQL_NAME.setPreferredOrdinal(0);
		SQL_NAME.setServerColumnName("SQL_NAME");
		SQL_NAME.setSqlType(0);

		SQL_COMMAND.setCaption("Command");
		SQL_COMMAND.setColumnName("SQL_COMMAND");
		SQL_COMMAND.setDataType(Variant.STRING);
		SQL_COMMAND.setPreferredOrdinal(1);
		SQL_COMMAND.setServerColumnName("SQL_COMMAND");
		SQL_COMMAND.setSqlType(0);
	}
}
