//-- Ok --//
package datafiles;

import com.borland.dx.dataset.*;

public class UserReports extends TableDataSet
{
	public Column	KEY_ID		= new Column();
	public Column	KEY_MODULE	= new Column();

	public UserReports()
	{
		super();

		KEY_ID.setColumnName("KEY_ID");
		KEY_ID.setDataType(Variant.STRING);
		KEY_ID.setPreferredOrdinal(0);
		KEY_ID.setServerColumnName("KEY_ID");
		KEY_ID.setSqlType(0);

		KEY_MODULE.setColumnName("KEY_MODULE");
		KEY_MODULE.setDataType(Variant.STRING);
		KEY_MODULE.setPreferredOrdinal(1);
		KEY_MODULE.setServerColumnName("KEY_MODULE");
		KEY_MODULE.setSqlType(0);
	}
}
