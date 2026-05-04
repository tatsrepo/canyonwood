package datafiles;

import com.borland.dx.dataset.*;

public class UserFile extends TableDataSet
{
	public Column	USER_ID		= new Column();
	public Column	USER_LEVEL	= new Column();
	public Column	USER_NAME	= new Column();
	public Column	USER_DEPT	= new Column();
	public Column	USER_COMP	= new Column();

	public UserFile()
	{
		super();

		USER_ID.setCaption("User ID");
		USER_ID.setColumnName("USER_ID");
		USER_ID.setDataType(Variant.STRING);
		USER_ID.setPreferredOrdinal(0);
		USER_ID.setServerColumnName("USER_ID");
		USER_ID.setSqlType(0);

		USER_LEVEL.setCaption("Level");
		USER_LEVEL.setColumnName("USER_LEVEL");
		USER_LEVEL.setDataType(Variant.SHORT);
		USER_LEVEL.setPreferredOrdinal(1);
		USER_LEVEL.setServerColumnName("USER_LEVEL");
		USER_LEVEL.setSqlType(0);

		USER_NAME.setCaption("N  a  m  e");
		USER_NAME.setColumnName("USER_NAME");
		USER_NAME.setDataType(Variant.STRING);
		USER_NAME.setPreferredOrdinal(2);
		USER_NAME.setServerColumnName("USER_NAME");
		USER_NAME.setSqlType(0);

		USER_DEPT.setCaption("Department");
		USER_DEPT.setColumnName("USER_DEPT");
		USER_DEPT.setDataType(Variant.STRING);
		USER_DEPT.setPreferredOrdinal(3);
		USER_DEPT.setServerColumnName("USER_DEPT");
		USER_DEPT.setSqlType(0);

		USER_COMP.setCaption("Company");
		USER_COMP.setColumnName("USER_COMP");
		USER_COMP.setDataType(Variant.STRING);
		USER_COMP.setPreferredOrdinal(4);
		USER_COMP.setServerColumnName("USER_COMP");
		USER_COMP.setSqlType(0);
	}
}
