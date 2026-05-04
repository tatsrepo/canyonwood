package datafiles;

import com.borland.dx.dataset.*;
import com.borland.dx.text.*;

public class DependentsFile extends TableDataSet
{
	public Column			CD_CODE			= new Column();
	public Column			CD_NAME			= new Column();
	public Column			CD_BIRTH		= new Column();

	public DependentsFile()
	{
		super();

		CD_CODE.setColumnName("CD_CODE");
		CD_CODE.setDataType(Variant.BIGDECIMAL);
		CD_CODE.setPreferredOrdinal(0);
		CD_CODE.setServerColumnName("CD_CODE");
		CD_CODE.setSqlType(0);

		CD_NAME.setCaption("Name");
		CD_NAME.setColumnName("CD_NAME");
		CD_NAME.setDataType(Variant.STRING);
		CD_NAME.setPreferredOrdinal(1);
		CD_NAME.setServerColumnName("CD_NAME");
		CD_NAME.setSqlType(0);

		CD_BIRTH.setCaption("Date of Birth");
		CD_BIRTH.setAlignment(Alignment.CENTER | Alignment.MIDDLE);
		CD_BIRTH.setColumnName("CD_BIRTH");
		CD_BIRTH.setDataType(Variant.TIMESTAMP);
		CD_BIRTH.setDisplayMask("MM/dd/yyyy");
		CD_BIRTH.setEditMask("MM/dd/yyyy");
		CD_BIRTH.setPreferredOrdinal(2);
		CD_BIRTH.setServerColumnName("CD_BIRTH");
		CD_BIRTH.setSqlType(0);
	}
}
