package datafiles;

import com.borland.dx.dataset.*;

public class DPFile extends  TableDataSet
{
	public Column			CP_CODE			= new Column();
	public Column			CP_SITE			= new Column();
	public Column			CP_PHASE		= new Column();
	public Column			CP_BLOCK		= new Column();
	public Column			CP_LOT			= new Column();
	public Column			CP_DATE			= new Column();
	public Column			CP_AMT			= new Column();
	
	public DPFile()
	{
		super();
		
		CP_CODE.setColumnName("CP_CODE");
		CP_CODE.setDataType(Variant.BIGDECIMAL);
		CP_CODE.setPreferredOrdinal(0);
		CP_CODE.setServerColumnName("CP_CODE");
		CP_CODE.setSqlType(0);

		CP_SITE.setColumnName("CP_SITE");
		CP_SITE.setDataType(Variant.STRING);
		CP_SITE.setPreferredOrdinal(1);
		CP_SITE.setServerColumnName("CP_SITE");
		CP_SITE.setSqlType(0);

		CP_PHASE.setColumnName("CP_PHASE");
		CP_PHASE.setDataType(Variant.STRING);
		CP_PHASE.setPreferredOrdinal(2);
		CP_PHASE.setServerColumnName("CP_PHASE");
		CP_PHASE.setSqlType(0);

		CP_BLOCK.setColumnName("CP_BLOCK");
		CP_BLOCK.setDataType(Variant.STRING);
		CP_BLOCK.setPreferredOrdinal(3);
		CP_BLOCK.setServerColumnName("CP_BLOCK");
		CP_BLOCK.setSqlType(0);

		CP_LOT.setColumnName("CP_LOT");
		CP_LOT.setDataType(Variant.STRING);
		CP_LOT.setPreferredOrdinal(4);
		CP_LOT.setServerColumnName("CP_LOT");
		CP_LOT.setSqlType(0);

		CP_DATE.setCaption("Date");
		CP_DATE.setColumnName("CP_DATE");
		CP_DATE.setDataType(Variant.TIMESTAMP);
		CP_DATE.setDisplayMask("MM/dd/yyyy");
		CP_DATE.setEditMask("MM/dd/yyyy");
		CP_DATE.setPreferredOrdinal(5);
		CP_DATE.setServerColumnName("CP_DATE");
		CP_DATE.setSqlType(0);

		CP_AMT.setCaption("Amount");
		CP_AMT.setColumnName("CP_AMT");
		CP_AMT.setDataType(Variant.BIGDECIMAL);
		CP_AMT.setDisplayMask("###,###,###.00");
		CP_AMT.setPreferredOrdinal(6);
		CP_AMT.setServerColumnName("CP_AMT");
		CP_AMT.setSqlType(0);
	}
}
