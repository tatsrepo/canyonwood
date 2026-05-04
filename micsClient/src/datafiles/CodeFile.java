package datafiles;

import com.borland.dx.dataset.*;

public class CodeFile extends TableDataSet
{
	public Column	P_CODE1		= new Column();
	public Column	P_CODE2		= new Column();
	public Column	P_DESC		= new Column();
	public Column	P_DATA		= new Column();
	public Column	P_SELE		= new Column();
	public Column	P_ACCT		= new Column();

	public CodeFile()
	{
		super();

		P_CODE1.setCaption("Primary Code");
		P_CODE1.setColumnName("P_CODE1");
		P_CODE1.setDataType(Variant.BIGDECIMAL);
		P_CODE1.setPreferredOrdinal(0);
		P_CODE1.setServerColumnName("P_CODE1");
		P_CODE1.setSqlType(0);

		P_CODE2.setCaption("Code");
		P_CODE2.setColumnName("P_CODE2");
		P_CODE2.setDataType(Variant.STRING);
		P_CODE2.setPreferredOrdinal(1);
		P_CODE2.setServerColumnName("P_CODE2");
		P_CODE2.setSqlType(0);

		P_DESC.setCaption("Description");
		P_DESC.setColumnName("P_DESC");
		P_DESC.setDataType(Variant.STRING);
		P_DESC.setPreferredOrdinal(2);
		P_DESC.setServerColumnName("P_DESC");
		P_DESC.setSqlType(0);

		P_DATA.setCaption("Data");
		P_DATA.setColumnName("P_DATA");
		P_DATA.setDataType(Variant.DOUBLE);
		P_DATA.setPreferredOrdinal(3);
		P_DATA.setServerColumnName("P_DATA");
		P_DATA.setSqlType(0);

		P_SELE.setCaption("Select");
		P_SELE.setColumnName("P_SELE");
		P_SELE.setDataType(Variant.SHORT);
		P_SELE.setPreferredOrdinal(4);
		P_SELE.setServerColumnName("P_SELE");
		P_SELE.setSqlType(0);

		P_ACCT.setCaption("Account");
		P_ACCT.setColumnName("P_ACCT");
		P_ACCT.setDataType(Variant.STRING);
		P_ACCT.setPreferredOrdinal(5);
		P_ACCT.setServerColumnName("P_ACCT");
		P_ACCT.setSqlType(0);
	}
}
