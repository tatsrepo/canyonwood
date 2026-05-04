package datafiles;

import com.borland.dx.dataset.*;
import com.borland.dx.text.*;

public class ReportFile extends TableDataSet
{
	public Column	REP_MODULE	= new Column();
	public Column	REP_SEQ		= new Column();
	public Column	REP_DESC	= new Column();
	public Column	REP_NAME	= new Column();
	public Column	REP_GROUP	= new Column();

	public ReportFile()
	{
		super();

		REP_MODULE.setAlignment(Alignment.LEFT | Alignment.MIDDLE);
		REP_MODULE.setCaption("Module");
		REP_MODULE.setColumnName("REP_MODULE");
		REP_MODULE.setDataType(Variant.STRING);
		REP_MODULE.setPreferredOrdinal(0);
		REP_MODULE.setServerColumnName("REP_MODULE");
		REP_MODULE.setSqlType(0);

		REP_SEQ.setAlignment(Alignment.MIDDLE | Alignment.MIDDLE);
		REP_SEQ.setCaption("Seq");
		REP_SEQ.setColumnName("REP_SEQ");
		REP_SEQ.setDataType(Variant.SHORT);
		REP_SEQ.setPreferredOrdinal(1);
		REP_SEQ.setServerColumnName("REP_SEQ");
		REP_SEQ.setSqlType(0);

		REP_DESC.setAlignment(Alignment.LEFT | Alignment.MIDDLE);
		REP_DESC.setCaption("D e s c r i p t i o n");
		REP_DESC.setColumnName("REP_DESC");
		REP_DESC.setDataType(Variant.STRING);
		REP_DESC.setPreferredOrdinal(2);
		REP_DESC.setServerColumnName("REP_DESC");
		REP_DESC.setSqlType(0);

		REP_NAME.setAlignment(Alignment.LEFT | Alignment.MIDDLE);
		REP_NAME.setCaption("N   a   m   e");
		REP_NAME.setColumnName("REP_NAME");
		REP_NAME.setDataType(Variant.STRING);
		REP_NAME.setPreferredOrdinal(2);
		REP_NAME.setServerColumnName("REP_NAME");
		REP_NAME.setSqlType(0);

		REP_GROUP.setAlignment(Alignment.LEFT | Alignment.MIDDLE);
		REP_GROUP.setCaption("G r o u p");
		REP_GROUP.setColumnName("REP_GROUP");
		REP_GROUP.setDataType(Variant.STRING);
		REP_GROUP.setPreferredOrdinal(2);
		REP_GROUP.setServerColumnName("REP_GROUP");
		REP_GROUP.setSqlType(0);
	}
}
