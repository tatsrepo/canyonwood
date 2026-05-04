package datafiles;

import com.borland.dx.dataset.*;

public class POCodeFile extends TableDataSet
{
	public Column	MS_TYPE	= new Column();
	public Column	MS_CODE	= new Column();
	public Column	MS_DESC	= new Column();
	public Column	MS_ACCT	= new Column();
	public Column	MS_TAX	= new Column();
	public Column	MS_DISC	= new Column();
	public Column	MS_AMT	= new Column();

	public POCodeFile()
	{
		super();

		MS_TYPE.setColumnName("MS_TYPE");
		MS_TYPE.setDataType(Variant.STRING);
		MS_TYPE.setPreferredOrdinal(0);
		MS_TYPE.setServerColumnName("MS_TYPE");
		MS_TYPE.setSqlType(0);

		MS_CODE.setCaption("Code");
		MS_CODE.setColumnName("MS_CODE");
		MS_CODE.setDataType(Variant.STRING);
		MS_CODE.setPreferredOrdinal(1);
		MS_CODE.setServerColumnName("MS_CODE");
		MS_CODE.setSqlType(0);

		MS_DESC.setCaption("M  e  s  s  a  g  e");
		MS_DESC.setColumnName("MS_DESC");
		MS_DESC.setDataType(Variant.STRING);
		MS_DESC.setPreferredOrdinal(2);
		MS_DESC.setServerColumnName("MS_DESC");
		MS_DESC.setSqlType(0);

		MS_ACCT.setCaption("Account Code");
		MS_ACCT.setColumnName("MS_ACCT");
		MS_ACCT.setDataType(Variant.STRING);
		MS_ACCT.setPreferredOrdinal(3);
		MS_ACCT.setServerColumnName("MS_ACCT");
		MS_ACCT.setSqlType(0);

		MS_TAX.setCaption("Taxable");
		MS_TAX.setColumnName("MS_TAX");
		MS_TAX.setDataType(Variant.SHORT);
		MS_TAX.setPreferredOrdinal(4);
		MS_TAX.setWidth(8);
		MS_TAX.setServerColumnName("MS_TAX");
		MS_TAX.setSqlType(0);

		MS_DISC.setCaption("Discount");
		MS_DISC.setColumnName("MS_DISC");
		MS_DISC.setDataType(Variant.SHORT);
		MS_DISC.setPreferredOrdinal(5);
		MS_DISC.setServerColumnName("MS_DISC");
		MS_DISC.setSqlType(0);

		MS_AMT.setCaption("Amount");
		MS_AMT.setColumnName("MS_AMT");
		MS_AMT.setDataType(Variant.BIGDECIMAL);
		MS_AMT.setDisplayMask("##,###,###.00");
		MS_AMT.setPreferredOrdinal(6);
		MS_AMT.setServerColumnName("MS_AMT");
		MS_AMT.setSqlType(0);

	}
}
