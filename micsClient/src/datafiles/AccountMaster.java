package datafiles;

import com.borland.dx.dataset.*;

public class AccountMaster extends TableDataSet
{
	public Column	AC_CODE		= new Column();
	public Column	AC_NAME		= new Column();
	public Column	AC_LEVEL	= new Column();
	public Column	AC_TYPE		= new Column();
	public Column	AC_GROUP	= new Column();
	public Column	AC_PARENT	= new Column();
	public Column	AC_MERGE	= new Column();
	public Column	AC_RECON	= new Column();
	public Column	AC_GLI		= new Column();
	public Column	AC_NORMAL	= new Column();
	public Column	AC_BEGDR	= new Column();
	public Column	AC_BEGCR	= new Column();
	public Column	AC_LSTYR	= new Column();

	public AccountMaster()
	{
		super();

		AC_CODE.setColumnName("AC_CODE");
		AC_CODE.setDataType(Variant.STRING);
		AC_CODE.setPreferredOrdinal(0);
		AC_CODE.setServerColumnName("AC_CODE");
		AC_CODE.setSqlType(0);

		AC_NAME.setColumnName("AC_NAME");
		AC_NAME.setDataType(Variant.STRING);
		AC_NAME.setPreferredOrdinal(1);
		AC_NAME.setServerColumnName("AC_NAME");
		AC_NAME.setSqlType(0);

		AC_LEVEL.setColumnName("AC_LEVEL");
		AC_LEVEL.setDataType(Variant.SHORT);
		AC_LEVEL.setPreferredOrdinal(2);
		AC_LEVEL.setServerColumnName("AC_LEVEL");
		AC_LEVEL.setSqlType(0);

		AC_TYPE.setColumnName("AC_TYPE");
		AC_TYPE.setDataType(Variant.SHORT);
		AC_TYPE.setPreferredOrdinal(3);
		AC_TYPE.setServerColumnName("AC_TYPE");
		AC_TYPE.setSqlType(0);

		AC_GROUP.setColumnName("AC_GROUP");
		AC_GROUP.setDataType(Variant.SHORT);
		AC_GROUP.setPreferredOrdinal(4);
		AC_GROUP.setServerColumnName("AC_GROUP");
		AC_GROUP.setSqlType(0);

		AC_PARENT.setColumnName("AC_PARENT");
		AC_PARENT.setDataType(Variant.STRING);
		AC_PARENT.setPreferredOrdinal(5);
		AC_PARENT.setServerColumnName("AC_PARENT");
		AC_PARENT.setSqlType(0);

		AC_MERGE.setColumnName("AC_MERGE");
		AC_MERGE.setDataType(Variant.STRING);
		AC_MERGE.setPreferredOrdinal(6);
		AC_MERGE.setServerColumnName("AC_MERGE");
		AC_MERGE.setSqlType(0);

		AC_RECON.setColumnName("AC_RECON");
		AC_RECON.setDataType(Variant.SHORT);
		AC_RECON.setPreferredOrdinal(7);
		AC_RECON.setServerColumnName("AC_RECON");
		AC_RECON.setSqlType(0);

		AC_GLI.setColumnName("AC_GLI");
		AC_GLI.setDataType(Variant.STRING);
		AC_GLI.setPreferredOrdinal(8);
		AC_GLI.setServerColumnName("AC_GLI");
		AC_GLI.setSqlType(0);

		AC_NORMAL.setColumnName("AC_NORMAL");
		AC_NORMAL.setDataType(Variant.SHORT);
		AC_NORMAL.setPreferredOrdinal(9);
		AC_NORMAL.setServerColumnName("AC_NORMAL");
		AC_NORMAL.setSqlType(0);

		AC_BEGDR.setColumnName("AC_BEGDR");
		AC_BEGDR.setDataType(Variant.BIGDECIMAL);
		AC_BEGDR.setPreferredOrdinal(10);
		AC_BEGDR.setServerColumnName("AC_BEGDR");
		AC_BEGDR.setSqlType(0);

		AC_BEGCR.setColumnName("AC_BEGCR");
		AC_BEGCR.setDataType(Variant.BIGDECIMAL);
		AC_BEGCR.setPreferredOrdinal(11);
		AC_BEGCR.setServerColumnName("AC_BEGCR");
		AC_BEGCR.setSqlType(0);

		AC_LSTYR.setColumnName("AC_LSTYR");
		AC_LSTYR.setDataType(Variant.BIGDECIMAL);
		AC_LSTYR.setPreferredOrdinal(12);
		AC_LSTYR.setServerColumnName("AC_LSTYR");
		AC_LSTYR.setSqlType(0);
	}
}
