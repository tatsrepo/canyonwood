package datafiles;

import com.borland.dx.dataset.*;

public class UserTask extends TableDataSet
{
	public Column	KEY_ID		= new Column();
	public Column	KEY_SEQ		= new Column();
	public Column	KEY_MODULE	= new Column();
	public Column	KEY_TITLE	= new Column();
	public Column	KEY_WIDTH	= new Column();
	public Column	KEY_HEIGHT	= new Column();
	public Column	KEY_PANELS	= new Column();

	public UserTask()
	{
		super();
		KEY_ID.setColumnName("KEY_ID");
		KEY_ID.setDataType(Variant.STRING);
		KEY_ID.setPreferredOrdinal(0);
		KEY_ID.setServerColumnName("KEY_ID");
		KEY_ID.setSqlType(0);

		KEY_SEQ.setColumnName("KEY_SEQ");
		KEY_SEQ.setDataType(Variant.INT);
		KEY_SEQ.setPreferredOrdinal(1);
		KEY_SEQ.setServerColumnName("KEY_SEQ");
		KEY_SEQ.setSqlType(0);

		KEY_MODULE.setColumnName("KEY_MODULE");
		KEY_MODULE.setDataType(Variant.STRING);
		KEY_MODULE.setPreferredOrdinal(2);
		KEY_MODULE.setServerColumnName("KEY_MODULE");
		KEY_MODULE.setSqlType(0);

		KEY_TITLE.setCaption("Menu Name");
		KEY_TITLE.setColumnName("KEY_TITLE");
		KEY_TITLE.setDataType(Variant.STRING);
		KEY_TITLE.setPreferredOrdinal(3);
		KEY_TITLE.setServerColumnName("KEY_TITLE");
		KEY_TITLE.setSqlType(0);

		KEY_WIDTH.setCaption("Width");
		KEY_WIDTH.setColumnName("KEY_WIDTH");
		KEY_WIDTH.setDataType(Variant.INT);
		KEY_WIDTH.setPreferredOrdinal(4);
		KEY_WIDTH.setServerColumnName("KEY_WIDTH");
		KEY_WIDTH.setSqlType(0);

		KEY_HEIGHT.setCaption("Height");
		KEY_HEIGHT.setColumnName("KEY_HEIGHT");
		KEY_HEIGHT.setDataType(Variant.INT);
		KEY_HEIGHT.setPreferredOrdinal(5);
		KEY_HEIGHT.setServerColumnName("KEY_HEIGHT");
		KEY_HEIGHT.setSqlType(0);

		KEY_PANELS.setCaption("Panels");
		KEY_PANELS.setColumnName("KEY_PANELS");
		KEY_PANELS.setDataType(Variant.INT);
		KEY_PANELS.setPreferredOrdinal(6);
		KEY_PANELS.setServerColumnName("KEY_PANELS");
		KEY_PANELS.setSqlType(0);
	}
}
