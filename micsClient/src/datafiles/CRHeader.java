package datafiles;

import com.borland.dx.dataset.*;

public class CRHeader extends TableDataSet
{
	public Column	CR_TRNO		= new Column();
	public Column	CR_DATE		= new Column();
	public Column	CR_PAYFOR	= new Column();
	public Column	CR_BUYER	= new Column();
	public Column	CR_SITE		= new Column();
	public Column	CR_PHASE	= new Column();
	public Column	CR_BLOCK	= new Column();
	public Column	CR_LOT		= new Column();
	public Column	CR_DUE		= new Column();
	public Column	CR_PAYTYPE	= new Column();
	public Column	CR_AMT		= new Column();
	public Column	CR_POST		= new Column();
	public Column	CR_CANCEL	= new Column();
	public Column	CR_REMARKS	= new Column();

	public CRHeader()
	{
		super();

		CR_TRNO.setColumnName("CR_TRNO");
		CR_TRNO.setDataType(Variant.BIGDECIMAL);
		CR_TRNO.setPreferredOrdinal(0);
		CR_TRNO.setServerColumnName("CR_TRNO");
		CR_TRNO.setSqlType(0);

		CR_DATE.setColumnName("CR_DATE");
		CR_DATE.setDataType(Variant.TIMESTAMP);
		CR_DATE.setDisplayMask("MM/dd/yyyy");
		CR_DATE.setEditMask("^MM/dd/yyyy");
		CR_DATE.setPreferredOrdinal(1);
		CR_DATE.setServerColumnName("CR_DATE");
		CR_DATE.setSqlType(0);

		CR_PAYFOR.setColumnName("CR_PAYFOR");
		CR_PAYFOR.setDataType(Variant.SHORT);
		CR_PAYFOR.setPreferredOrdinal(2);
		CR_PAYFOR.setServerColumnName("CR_PAYFOR");
		CR_PAYFOR.setSqlType(0);

		CR_BUYER.setColumnName("CR_BUYER");
		CR_BUYER.setDataType(Variant.BIGDECIMAL);
		CR_BUYER.setPreferredOrdinal(3);
		CR_BUYER.setServerColumnName("CR_BUYER");
		CR_BUYER.setSqlType(0);

		CR_SITE.setColumnName("CR_SITE");
		CR_SITE.setDataType(Variant.STRING);
		CR_SITE.setPreferredOrdinal(4);
		CR_SITE.setServerColumnName("CR_SITE");
		CR_SITE.setSqlType(0);

		CR_PHASE.setColumnName("CR_PHASE");
		CR_PHASE.setDataType(Variant.STRING);
		CR_PHASE.setPreferredOrdinal(5);
		CR_PHASE.setServerColumnName("CR_PHASE");
		CR_PHASE.setSqlType(0);

		CR_BLOCK.setColumnName("CR_BLOCK");
		CR_BLOCK.setDataType(Variant.STRING);
		CR_BLOCK.setPreferredOrdinal(6);
		CR_BLOCK.setServerColumnName("CR_BLOCK");
		CR_BLOCK.setSqlType(0);

		CR_LOT.setColumnName("CR_LOT");
		CR_LOT.setDataType(Variant.STRING);
		CR_LOT.setPreferredOrdinal(7);
		CR_LOT.setServerColumnName("CR_LOT");
		CR_LOT.setSqlType(0);

		CR_DUE.setColumnName("CR_DUE");
		CR_DUE.setDataType(Variant.BIGDECIMAL);
		CR_DUE.setDisplayMask("###,###,###.00");
		CR_DUE.setPreferredOrdinal(8);
		CR_DUE.setServerColumnName("CR_DUE");
		CR_DUE.setSqlType(0);

		CR_PAYTYPE.setColumnName("CR_PAYTYPE");
		CR_PAYTYPE.setDataType(Variant.SHORT);
		CR_PAYTYPE.setPreferredOrdinal(9);
		CR_PAYTYPE.setServerColumnName("CR_PAYTYPE");
		CR_PAYTYPE.setSqlType(0);

		CR_AMT.setColumnName("CR_AMT");
		CR_AMT.setDataType(Variant.BIGDECIMAL);
		CR_AMT.setDisplayMask("###,###,###.00");
		CR_AMT.setPreferredOrdinal(10);
		CR_AMT.setServerColumnName("CR_AMT");
		CR_AMT.setSqlType(0);

		CR_POST.setColumnName("CR_POST");
		CR_POST.setDataType(Variant.SHORT);
		CR_POST.setPreferredOrdinal(11);
		CR_POST.setServerColumnName("CR_POST");
		CR_POST.setSqlType(0);

		CR_CANCEL.setColumnName("CR_CANCEL");
		CR_CANCEL.setDataType(Variant.SHORT);
		CR_CANCEL.setPreferredOrdinal(12);
		CR_CANCEL.setServerColumnName("CR_CANCEL");
		CR_CANCEL.setSqlType(0);

		CR_REMARKS.setColumnName("CR_REMARKS");
		CR_REMARKS.setDataType(Variant.STRING);
		CR_REMARKS.setPreferredOrdinal(13);
		CR_REMARKS.setServerColumnName("CR_REMARKS");
		CR_REMARKS.setSqlType(0);
	}
}
