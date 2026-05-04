package datafiles;

import com.borland.dx.dataset.*;

public class SQLProcChild extends TableDataSet
{
	public Column			ChildSQL_NAME			= new Column();
	public Column			ChildSQL_SEQ			= new Column();
	public Column			ChildSQL_PROCESS		= new Column();
	public Column			ChildSQL_COMMAND		= new Column();

	public SQLProcChild()
	{
		super();

		ChildSQL_NAME.setCaption("Process Name");
		ChildSQL_NAME.setColumnName("SQL_NAME");
		ChildSQL_NAME.setDataType(Variant.STRING);
		ChildSQL_NAME.setPreferredOrdinal(0);
		ChildSQL_NAME.setServerColumnName("SQL_NAME");
		ChildSQL_NAME.setSqlType(0);

		ChildSQL_SEQ.setCaption("Seq");
		ChildSQL_SEQ.setColumnName("SQL_SEQ");
		ChildSQL_SEQ.setDataType(Variant.INT);
		ChildSQL_SEQ.setPreferredOrdinal(1);
		ChildSQL_SEQ.setServerColumnName("SQL_SEQ");
		ChildSQL_SEQ.setSqlType(0);

		ChildSQL_PROCESS.setCaption("Process");
		ChildSQL_PROCESS.setColumnName("SQL_PROCESS");
		ChildSQL_PROCESS.setDataType(Variant.STRING);
		ChildSQL_PROCESS.setPreferredOrdinal(2);
		ChildSQL_PROCESS.setServerColumnName("SQL_PROCESS");
		ChildSQL_PROCESS.setSqlType(0);

		ChildSQL_COMMAND.setCaption("Command");
		ChildSQL_COMMAND.setColumnName("SQL_COMMAND");
		ChildSQL_COMMAND.setDataType(Variant.STRING);
		ChildSQL_COMMAND.setPreferredOrdinal(3);
		ChildSQL_COMMAND.setServerColumnName("SQL_COMMAND");
		ChildSQL_COMMAND.setSqlType(0);
	}
}
