package datafiles;

import com.borland.dx.dataset.*;

public class AgentFile extends TableDataSet
{
	public Column			AG_CODE			= new Column();
	public Column			AG_GROUP		= new Column();
	public Column			AG_NAME			= new Column();
	public Column			AG_ADDR			= new Column();
	public Column			AG_TIN			= new Column();
	public Column			AG_LEVEL		= new Column();
	public Column			AG_PARENT		= new Column();
	public Column			AG_STATUS		= new Column();
	public Column			AG_DSTAT		= new Column();
	public Column			AG_COMMENTS		= new Column();

	public AgentFile()
	{
		super();

		AG_CODE.setColumnName("AG_CODE");
		AG_CODE.setDataType(Variant.STRING);
		AG_CODE.setPreferredOrdinal(0);
		AG_CODE.setServerColumnName("AG_CODE");
		AG_CODE.setSqlType(0);

		AG_GROUP.setColumnName("AG_GROUP");
		AG_GROUP.setDataType(Variant.STRING);
		AG_GROUP.setPreferredOrdinal(1);
		AG_GROUP.setServerColumnName("AG_GROUP");
		AG_GROUP.setSqlType(0);

		AG_NAME.setColumnName("AG_NAME");
		AG_NAME.setDataType(Variant.STRING);
		AG_NAME.setPreferredOrdinal(2);
		AG_NAME.setServerColumnName("AG_NAME");
		AG_NAME.setSqlType(0);

		AG_ADDR.setColumnName("AG_ADDR");
		AG_ADDR.setDataType(Variant.STRING);
		AG_ADDR.setPreferredOrdinal(3);
		AG_ADDR.setServerColumnName("AG_ADDR");
		AG_ADDR.setSqlType(0);

		AG_TIN.setColumnName("AG_TIN");
		AG_TIN.setDataType(Variant.STRING);
		AG_TIN.setPreferredOrdinal(4);
		AG_TIN.setServerColumnName("AG_TIN");
		AG_TIN.setSqlType(0);

		AG_LEVEL.setColumnName("AG_LEVEL");
		AG_LEVEL.setDataType(Variant.SHORT);
		AG_LEVEL.setPreferredOrdinal(5);
		AG_LEVEL.setServerColumnName("AG_LEVEL");
		AG_LEVEL.setSqlType(0);

		AG_PARENT.setColumnName("AG_PARENT");
		AG_PARENT.setDataType(Variant.STRING);
		AG_PARENT.setPreferredOrdinal(6);
		AG_PARENT.setServerColumnName("AG_PARENT");
		AG_PARENT.setSqlType(0);

		AG_STATUS.setColumnName("AG_STATUS");
		AG_STATUS.setDataType(Variant.SHORT);
		AG_STATUS.setPreferredOrdinal(7);
		AG_STATUS.setServerColumnName("AG_STATUS");
		AG_STATUS.setSqlType(0);

		AG_DSTAT.setColumnName("AG_DSTAT");
		AG_DSTAT.setDataType(Variant.TIMESTAMP);
		AG_DSTAT.setDisplayMask("MM/dd/yyyy");
		AG_DSTAT.setEditMask("MM/dd/yyyy");
		AG_DSTAT.setPreferredOrdinal(8);
		AG_DSTAT.setServerColumnName("AG_DSTAT");
		AG_DSTAT.setSqlType(0);

		AG_COMMENTS.setColumnName("AG_COMMENTS");
		AG_COMMENTS.setDataType(Variant.STRING);
		AG_COMMENTS.setPreferredOrdinal(9);
		AG_COMMENTS.setServerColumnName("AG_COMMENTS");
		AG_COMMENTS.setSqlType(0);
	}
}
