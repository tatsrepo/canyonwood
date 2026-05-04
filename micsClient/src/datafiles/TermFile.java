package datafiles;

import com.borland.dx.dataset.*;

public class TermFile extends TableDataSet
{
	public Column	TM_CODE		= new Column();
	public Column	TM_DESC		= new Column();
	public Column	TM_TYPE		= new Column();
	public Column	TM_RATE		= new Column();
	public Column	TM_DISC		= new Column();
	public Column	TM_DAYS		= new Column();

	public TermFile()
	{
		super();

		TM_CODE.setCaption("Code");
		TM_CODE.setColumnName("TM_CODE");
		TM_CODE.setDataType(Variant.STRING);
		TM_CODE.setPreferredOrdinal(0);
		TM_CODE.setServerColumnName("TM_CODE");
		TM_CODE.setSqlType(0);

		TM_DESC.setCaption("D e s c r i p t i o n");
		TM_DESC.setColumnName("TM_DESC");
		TM_DESC.setDataType(Variant.STRING);
		TM_DESC.setPreferredOrdinal(1);
		TM_DESC.setServerColumnName("TM_DESC");
		TM_DESC.setSqlType(0);

		TM_TYPE.setCaption("Type");
		TM_TYPE.setColumnName("TM_TYPE");
		TM_TYPE.setDataType(Variant.STRING);
		TM_TYPE.setPreferredOrdinal(2);
		TM_TYPE.setServerColumnName("TM_TYPE");
		TM_TYPE.setSqlType(0);

		TM_RATE.setCaption("Discount Rate");
		TM_RATE.setColumnName("TM_RATE");
		TM_RATE.setDataType(Variant.FLOAT);
		TM_RATE.setDisplayMask("##,###.##");
		TM_RATE.setPreferredOrdinal(3);
		TM_RATE.setServerColumnName("TM_RATE");
		TM_RATE.setSqlType(0);

		TM_DISC.setCaption("Discount Days");
		TM_DISC.setColumnName("TM_DISC");
		TM_DISC.setDataType(Variant.SHORT);
		TM_DISC.setDisplayMask("###,###");
		TM_DISC.setPreferredOrdinal(4);
		TM_DISC.setServerColumnName("TM_DISC");
		TM_DISC.setSqlType(0);

		TM_DAYS.setCaption("Due Days");
		TM_DAYS.setColumnName("TM_DAYS");
		TM_DAYS.setDataType(Variant.SHORT);
		TM_DAYS.setDisplayMask("###,###");
		TM_DAYS.setPreferredOrdinal(5);
		TM_DAYS.setServerColumnName("TM_DAYS");
		TM_DAYS.setSqlType(0);
	}
}
