package datafiles;

import com.borland.dx.dataset.*;
import com.borland.dx.text.*;

public class ParameterFile extends TableDataSet
{
	public Column	SET_NAME	= new Column();
	public Column	SET_DESC	= new Column();
	public Column	SET_VALUE	= new Column();
	
	public ParameterFile()
	{
		super();

		SET_NAME.setAlignment(Alignment.LEFT | Alignment.MIDDLE);
		SET_NAME.setCaption("N a m e");
		SET_NAME.setColumnName("SET_NAME");
		SET_NAME.setDataType(Variant.STRING);
		SET_NAME.setPreferredOrdinal(0);
		SET_NAME.setServerColumnName("SET_NAME");
		SET_NAME.setSqlType(0);

		SET_DESC.setAlignment(Alignment.LEFT | Alignment.MIDDLE);
		SET_DESC.setCaption("D e s c r t i p t i o n");
		SET_DESC.setColumnName("SET_DESC");
		SET_DESC.setDataType(Variant.STRING);
		SET_DESC.setPreferredOrdinal(1);
		SET_DESC.setServerColumnName("SET_DESC");
		SET_DESC.setSqlType(0);

		SET_VALUE.setAlignment(Alignment.LEFT | Alignment.MIDDLE);
		SET_VALUE.setCaption("V a l u e");
		SET_VALUE.setColumnName("SET_VALUE");
		SET_VALUE.setDataType(Variant.STRING);
		SET_VALUE.setPreferredOrdinal(2);
		SET_VALUE.setServerColumnName("SET_VALUE");
		SET_VALUE.setSqlType(0);
	}
}
