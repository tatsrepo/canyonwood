package datafiles;

import com.borland.dx.dataset.*;

public class CompanyFile extends TableDataSet
{
	public Column			COMP_CODE		= new Column();
	public Column			COMP_NAME		= new Column();
	public Column			COMP_ADDR		= new Column();
	public Column			COMP_TIN		= new Column();
	public Column			COMP_TEL		= new Column();
	public Column			COMP_FAX		= new Column();
	public Column			COMP_EMAIL		= new Column();
	public Column			COMP_VAT		= new Column();

	public CompanyFile()
	{
		super();

		COMP_CODE.setCaption("Code");
		COMP_CODE.setColumnName("COMP_CODE");
		COMP_CODE.setDataType(Variant.STRING);
		COMP_CODE.setPreferredOrdinal(0);
		COMP_CODE.setServerColumnName("COMP_CODE");
		COMP_CODE.setSqlType(0);

		COMP_NAME.setCaption("N  a  m  e");
		COMP_NAME.setColumnName("COMP_NAME");
		COMP_NAME.setDataType(Variant.STRING);
		COMP_NAME.setPreferredOrdinal(1);
		COMP_NAME.setServerColumnName("COMP_NAME");
		COMP_NAME.setSqlType(0);

		COMP_ADDR.setColumnName("COMP_ADDR");
		COMP_ADDR.setDataType(Variant.STRING);
		COMP_ADDR.setPreferredOrdinal(2);
		COMP_ADDR.setServerColumnName("COMP_ADDR");
		COMP_ADDR.setSqlType(0);

		COMP_TIN.setColumnName("COMP_TIN");
		COMP_TIN.setDataType(Variant.STRING);
		COMP_TIN.setPreferredOrdinal(3);
		COMP_TIN.setServerColumnName("COMP_TIN");
		COMP_TIN.setSqlType(0);

		COMP_TEL.setColumnName("COMP_TEL");
		COMP_TEL.setDataType(Variant.STRING);
		COMP_TEL.setPreferredOrdinal(4);
		COMP_TEL.setServerColumnName("COMP_TEL");
		COMP_TEL.setSqlType(0);

		COMP_FAX.setColumnName("COMP_FAX");
		COMP_FAX.setDataType(Variant.STRING);
		COMP_FAX.setPreferredOrdinal(5);
		COMP_FAX.setServerColumnName("COMP_FAX");
		COMP_FAX.setSqlType(0);

		COMP_EMAIL.setColumnName("COMP_EMAIL");
		COMP_EMAIL.setDataType(Variant.STRING);
		COMP_EMAIL.setPreferredOrdinal(6);
		COMP_EMAIL.setServerColumnName("COMP_EMAIL");
		COMP_EMAIL.setSqlType(0);

		COMP_VAT.setColumnName("COMP_VAT");
		COMP_VAT.setDataType(Variant.STRING);
		COMP_VAT.setPreferredOrdinal(7);
		COMP_VAT.setServerColumnName("COMP_VAT");
		COMP_VAT.setSqlType(0);
	}
}
