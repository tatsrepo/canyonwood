package datafiles;

import com.borland.dx.dataset.*;

public class LastNumbersFile extends TableDataSet
{
	public Column	LT_LOC		= new Column();
	public Column	LT_CODE		= new Column();
	public Column	LT_DESC		= new Column();
	public Column	LT_LASTNO	= new Column();
	public Column	LT_LASTTO	= new Column();

	public LastNumbersFile()
	{
		super();

		LT_LOC.setColumnName("LT_LOC");
		LT_LOC.setDataType(Variant.STRING);
		LT_LOC.setPreferredOrdinal(0);
		LT_LOC.setServerColumnName("LT_LOC");
		LT_LOC.setSqlType(0);

		LT_CODE.setCaption("Code");
		LT_CODE.setColumnName("LT_CODE");
		LT_CODE.setDataType(Variant.STRING);
		LT_CODE.setPreferredOrdinal(1);
		LT_CODE.setServerColumnName("LT_CODE");
		LT_CODE.setSqlType(0);

		LT_DESC.setCaption("Description");
		LT_DESC.setColumnName("LT_DESC");
		LT_DESC.setDataType(Variant.STRING);
		LT_DESC.setPreferredOrdinal(2);
		LT_DESC.setServerColumnName("LT_DESC");
		LT_DESC.setSqlType(0);

		LT_LASTNO.setCaption("Last Number");
		LT_LASTNO.setColumnName("LT_LASTNO");
		LT_LASTNO.setDataType(Variant.BIGDECIMAL);
		LT_LASTNO.setPreferredOrdinal(3);
		LT_LASTNO.setServerColumnName("LT_LASTNO");
		LT_LASTNO.setSqlType(0);

		LT_LASTTO.setCaption("Ending Number");
		LT_LASTTO.setColumnName("LT_LASTTO");
		LT_LASTTO.setDataType(Variant.BIGDECIMAL);
		LT_LASTTO.setPreferredOrdinal(4);
		LT_LASTTO.setServerColumnName("LT_LASTTO");
		LT_LASTTO.setSqlType(0);
	}
}
