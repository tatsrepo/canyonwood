package datafiles;

import com.borland.dx.dataset.*;
import com.borland.dx.text.*;

public class PeriodsFile extends TableDataSet
{
	public Column	OP_MON		= new Column();
	public Column	OP_STA		= new Column();
	
	public PeriodsFile()
	{
		super();

		OP_MON.setAlignment(Alignment.CENTER | Alignment.MIDDLE);
		OP_MON.setCaption("Period");
		OP_MON.setColumnName("OP_MON");
		OP_MON.setDataType(Variant.TIMESTAMP);
		OP_MON.setDisplayMask("MM/dd/yyyy");
		OP_MON.setEditMask("MM/dd/yyyy");
		OP_MON.setPreferredOrdinal(0);
		OP_MON.setServerColumnName("OP_MON");
		OP_MON.setSqlType(0);

		OP_STA.setAlignment(Alignment.CENTER | Alignment.MIDDLE);
		OP_STA.setCaption("Status");
		OP_STA.setColumnName("OP_STA");
		OP_STA.setDataType(Variant.STRING);
		OP_STA.setPreferredOrdinal(1);
		OP_STA.setServerColumnName("OP_STA");
		OP_STA.setSqlType(0);
	}
}
