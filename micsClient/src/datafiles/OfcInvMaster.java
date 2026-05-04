package datafiles;

import com.borland.dx.dataset.*;

public class OfcInvMaster extends TableDataSet
{
	public Column STK_CODE		= new Column();
	public Column STK_TYPE		= new Column();
	public Column STK_ACCT		= new Column();
	public Column STK_CLASS		= new Column();
	public Column STK_DESC		= new Column();
	public Column STK_BRAND		= new Column();
	public Column STL_ROLEV		= new Column();
	public Column STK_REORD		= new Column();
	public Column STK_MESS		= new Column();
	public Column STK_UM		= new Column();
	public Column STK_PRICE		= new Column();
	public Column STK_VEND		= new Column();
	public Column STK_VITEM		= new Column();
	public Column STK_LIFE		= new Column();
	public Column STK_QTY		= new Column();
	public Column STK_RESERVE	= new Column();
	public Column STK_EDIT		= new Column();
	public Column STK_USER		= new Column();
	public Column STK_IMAGE		= new Column();
	public Column STK_STATUS	= new Column();
	public Column STK_DMY		= new Column();

	public OfcInvMaster()
	{
		super();

		STK_CODE.setColumnName("STK_CODE");
		STK_CODE.setDataType(Variant.STRING);
		STK_CODE.setPreferredOrdinal(0);
		STK_CODE.setServerColumnName("STK_CODE");
		STK_CODE.setSqlType(0);

		STK_TYPE.setColumnName("STK_TYPE");
		STK_TYPE.setDataType(Variant.INT);
		STK_TYPE.setPreferredOrdinal(1);
		STK_TYPE.setServerColumnName("STK_TYPE");
		STK_TYPE.setSqlType(0);

		STK_ACCT.setColumnName("STK_ACCT");
		STK_ACCT.setDataType(Variant.INT);
		STK_ACCT.setPreferredOrdinal(2);
		STK_ACCT.setServerColumnName("STK_ACCT");
		STK_ACCT.setSqlType(0);

		STK_CLASS.setColumnName("STK_CLASS");
		STK_CLASS.setDataType(Variant.INT);
		STK_CLASS.setPreferredOrdinal(3);
		STK_CLASS.setServerColumnName("STK_CLASS");
		STK_CLASS.setSqlType(0);

		STK_DESC.setColumnName("STK_DESC");
		STK_DESC.setDataType(Variant.STRING);
		STK_DESC.setPreferredOrdinal(4);
		STK_DESC.setServerColumnName("STK_DESC");
		STK_DESC.setSqlType(0);

		STK_BRAND.setColumnName("STK_BRAND");
		STK_BRAND.setDataType(Variant.STRING);
		STK_BRAND.setPreferredOrdinal(5);
		STK_BRAND.setServerColumnName("STK_BRAND");
		STK_BRAND.setSqlType(0);

		STL_ROLEV.setColumnName("STK_ROLEV");
		STL_ROLEV.setDataType(Variant.INT);
		STL_ROLEV.setPreferredOrdinal(6);
		STL_ROLEV.setServerColumnName("STK_ROLEV");
		STL_ROLEV.setSqlType(0);

		STK_REORD.setColumnName("STK_REORD");
		STK_REORD.setDataType(Variant.INT);
		STK_REORD.setPreferredOrdinal(7);
		STK_REORD.setServerColumnName("STK_REORD");
		STK_REORD.setSqlType(0);

		STK_MESS.setColumnName("STK_MESS");
		STK_MESS.setDataType(Variant.STRING);
		STK_MESS.setPreferredOrdinal(8);
		STK_MESS.setServerColumnName("STK_MESS");
		STK_MESS.setSqlType(0);

		STK_UM.setColumnName("STK_UM");
		STK_UM.setDataType(Variant.STRING);
		STK_UM.setPreferredOrdinal(9);
		STK_UM.setServerColumnName("STK_UM");
		STK_UM.setSqlType(0);

		STK_PRICE.setColumnName("STK_PRICE");
		STK_PRICE.setDataType(Variant.BIGDECIMAL);
		STK_PRICE.setPreferredOrdinal(10);
		STK_PRICE.setServerColumnName("STK_PRICE");
		STK_PRICE.setSqlType(0);

		STK_VEND.setColumnName("STK_VEND");
		STK_VEND.setDataType(Variant.STRING);
		STK_VEND.setPreferredOrdinal(11);
		STK_VEND.setServerColumnName("STK_VEND");
		STK_VEND.setSqlType(0);

		STK_VITEM.setColumnName("STK_VITEM");
		STK_VITEM.setDataType(Variant.STRING);
		STK_VITEM.setPreferredOrdinal(12);
		STK_VITEM.setServerColumnName("STK_VITEM");
		STK_VITEM.setSqlType(0);

		STK_LIFE.setColumnName("STK_LIFE");
		STK_LIFE.setDataType(Variant.INT);
		STK_LIFE.setPreferredOrdinal(13);
		STK_LIFE.setServerColumnName("STK_LIFE");
		STK_LIFE.setSqlType(0);

		STK_QTY.setColumnName("STK_QTY");
		STK_QTY.setDataType(Variant.BIGDECIMAL);
		STK_QTY.setPreferredOrdinal(14);
		STK_QTY.setServerColumnName("STK_QTY");
		STK_QTY.setSqlType(0);

		STK_RESERVE.setColumnName("STK_RESERVE");
		STK_RESERVE.setDataType(Variant.BIGDECIMAL);
		STK_RESERVE.setPreferredOrdinal(15);
		STK_RESERVE.setServerColumnName("STK_RESERVE");
		STK_RESERVE.setSqlType(0);

		STK_EDIT.setColumnName("STK_EDIT");
		STK_EDIT.setDataType(Variant.DATE);
		STK_EDIT.setPreferredOrdinal(16);
		STK_EDIT.setServerColumnName("STK_EDIT");
		STK_EDIT.setSqlType(0);

		STK_USER.setColumnName("STK_USER");
		STK_USER.setDataType(Variant.STRING);
		STK_USER.setPreferredOrdinal(17);
		STK_USER.setServerColumnName("STK_USER");
		STK_USER.setSqlType(0);

		STK_IMAGE.setColumnName("STK_IMAGE");
		STK_IMAGE.setDataType(Variant.STRING);
		STK_IMAGE.setPreferredOrdinal(18);
		STK_IMAGE.setServerColumnName("STK_IMAGE");
		STK_IMAGE.setSqlType(0);

		STK_STATUS.setColumnName("STK_STATUS");
		STK_STATUS.setDataType(Variant.INT);
		STK_STATUS.setPreferredOrdinal(19);
		STK_STATUS.setServerColumnName("STK_STATUS");
		STK_STATUS.setSqlType(0);

		STK_DMY.setColumnName("STK_DMY");
		STK_DMY.setDataType(Variant.INT);
		STK_DMY.setPreferredOrdinal(20);
		STK_DMY.setServerColumnName("STK_DMY");
		STK_DMY.setSqlType(0);
	}
}
