package datafiles;

import com.borland.dx.dataset.*;

public class MenuLib extends TableDataSet
{
	public Column			PROG_NUM				= new Column();
	public Column			PROG_CODE				= new Column();
	public Column			PROG_NAME				= new Column();
	public Column			PROG_INDEX				= new Column();
	public Column			PROG_LEVEL				= new Column();
	public Column			PROG_TYPE				= new Column();
	public Column			PROG_MENU				= new Column();
	public Column			PROG_SCUT				= new Column();
	public Column			PROG_MOD				= new Column();
	public Column			PROG_PARAM				= new Column();
	public Column			PROG_SEP				= new Column();
	public Column			PROG_REQ				= new Column();
	public Column			PROG_TASK				= new Column();
	public Column			PROG_WIDTH				= new Column();
	public Column			PROG_HEIGHT				= new Column();
	public Column			PROG_PANELS				= new Column();

	public MenuLib()
	{
		super();
		PROG_NUM.setCaption("Seq.");
		PROG_NUM.setColumnName("PROG_NUM");
		PROG_NUM.setDataType(Variant.BIGDECIMAL);
		PROG_NUM.setDisplayMask("######");
		PROG_NUM.setPreferredOrdinal(0);
		PROG_NUM.setServerColumnName("PROG_NUM");
		PROG_NUM.setSqlType(0);

		PROG_CODE.setCaption("Program Code");
		PROG_CODE.setColumnName("PROG_CODE");
		PROG_CODE.setDataType(Variant.STRING);
		PROG_CODE.setPreferredOrdinal(1);
		PROG_CODE.setServerColumnName("PROG_CODE");
		PROG_CODE.setSqlType(0);

		PROG_NAME.setCaption("Program Name");
		PROG_NAME.setColumnName("PROG_NAME");
		PROG_NAME.setDataType(Variant.STRING);
		PROG_NAME.setPreferredOrdinal(2);
		PROG_NAME.setServerColumnName("PROG_NAME");
		PROG_NAME.setSqlType(0);

		PROG_INDEX.setCaption("Index");
		PROG_INDEX.setColumnName("PROG_INDEX");
		PROG_INDEX.setDataType(Variant.INT);
		PROG_INDEX.setPreferredOrdinal(3);
		PROG_INDEX.setServerColumnName("PROG_INDEX");
		PROG_INDEX.setSqlType(0);

		PROG_LEVEL.setCaption("Level");
		PROG_LEVEL.setColumnName("PROG_LEVEL");
		PROG_LEVEL.setDataType(Variant.INT);
		PROG_LEVEL.setPreferredOrdinal(4);
		PROG_LEVEL.setServerColumnName("PROG_LEVEL");
		PROG_LEVEL.setSqlType(0);


		PROG_TYPE.setCaption("Type");
		PROG_TYPE.setColumnName("PROG_TYPE");
		PROG_TYPE.setDataType(Variant.SHORT);
		PROG_TYPE.setPreferredOrdinal(5);
		PROG_TYPE.setServerColumnName("PROG_TYPE");
		PROG_TYPE.setSqlType(0);

		PROG_MENU.setCaption("Menu Title");
		PROG_MENU.setColumnName("PROG_MENU");
		PROG_MENU.setDataType(Variant.STRING);
		PROG_MENU.setPreferredOrdinal(6);
		PROG_MENU.setServerColumnName("PROG_MENU");
		PROG_MENU.setSqlType(0);

		PROG_SCUT.setCaption("Short Cut");
		PROG_SCUT.setColumnName("PROG_SCUT");
		PROG_SCUT.setDataType(Variant.STRING);
		PROG_SCUT.setPreferredOrdinal(7);
		PROG_SCUT.setServerColumnName("PROG_SCUT");
		PROG_SCUT.setSqlType(0);

		PROG_MOD.setCaption("Program Module");
		PROG_MOD.setColumnName("PROG_MOD");
		PROG_MOD.setDataType(Variant.STRING);
		PROG_MOD.setPreferredOrdinal(8);
		PROG_MOD.setServerColumnName("PROG_MOD");
		PROG_MOD.setSqlType(0);

		PROG_PARAM.setCaption("Parameter");
		PROG_PARAM.setColumnName("PROG_PARAM");
		PROG_PARAM.setDataType(Variant.STRING);
		PROG_PARAM.setPreferredOrdinal(9);
		PROG_PARAM.setServerColumnName("PROG_PARAM");
		PROG_PARAM.setSqlType(0);

		PROG_SEP.setCaption("Sep");
		PROG_SEP.setColumnName("PROG_SEP");
		PROG_SEP.setDataType(Variant.SHORT);
		PROG_SEP.setPreferredOrdinal(10);
		PROG_SEP.setServerColumnName("PROG_SEP");
		PROG_SEP.setSqlType(0);

		PROG_REQ.setCaption("Req");
		PROG_REQ.setColumnName("PROG_REQ");
		PROG_REQ.setDataType(Variant.SHORT);
		PROG_REQ.setPreferredOrdinal(11);
		PROG_REQ.setServerColumnName("PROG_REQ");
		PROG_REQ.setSqlType(0);

		PROG_TASK.setCaption("Task?");
		PROG_TASK.setColumnName("PROG_TASK");
		PROG_TASK.setDataType(Variant.SHORT);
		PROG_TASK.setPreferredOrdinal(11);
		PROG_TASK.setServerColumnName("PROG_TASK");
		PROG_TASK.setSqlType(0);

		PROG_WIDTH.setCaption("Width");
		PROG_WIDTH.setColumnName("PROG_WIDTH");
		PROG_WIDTH.setDataType(Variant.INT);
		PROG_WIDTH.setPreferredOrdinal(12);
		PROG_WIDTH.setServerColumnName("PROG_WIDTH");
		PROG_WIDTH.setSqlType(0);

		PROG_HEIGHT.setCaption("Height");
		PROG_HEIGHT.setColumnName("PROG_HEIGHT");
		PROG_HEIGHT.setDataType(Variant.INT);
		PROG_HEIGHT.setPreferredOrdinal(13);
		PROG_HEIGHT.setServerColumnName("PROG_HEIGHT");
		PROG_HEIGHT.setSqlType(0);

		PROG_PANELS.setCaption("Panels");
		PROG_PANELS.setColumnName("PROG_PANELS");
		PROG_PANELS.setDataType(Variant.INT);
		PROG_PANELS.setPreferredOrdinal(14);
		PROG_PANELS.setServerColumnName("PROG_PANELS");
		PROG_PANELS.setSqlType(0);
	}
}
