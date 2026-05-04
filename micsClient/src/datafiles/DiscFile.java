package datafiles;

import com.borland.dx.dataset.*;

public class DiscFile extends  TableDataSet
{
	public Column			CT_CODE			= new Column();
	public Column			CT_SITE			= new Column();
	public Column			CT_PHASE		= new Column();
	public Column			CT_BLOCK		= new Column();
	public Column			CT_LOT			= new Column();
	public Column			CT_SEQ			= new Column();
	public Column			CT_DISC			= new Column();

	public DiscFile()
	{
		super();

		CT_CODE.setColumnName("CT_CODE");
		CT_CODE.setDataType(Variant.BIGDECIMAL);
		CT_CODE.setPreferredOrdinal(0);
		CT_CODE.setServerColumnName("CT_CODE");
		CT_CODE.setSqlType(0);

		CT_SITE.setColumnName("CT_SITE");
		CT_SITE.setDataType(Variant.STRING);
		CT_SITE.setPreferredOrdinal(1);
		CT_SITE.setServerColumnName("CT_SITE");
		CT_SITE.setSqlType(0);

		CT_PHASE.setColumnName("CT_PHASE");
		CT_PHASE.setDataType(Variant.STRING);
		CT_PHASE.setPreferredOrdinal(2);
		CT_PHASE.setServerColumnName("CT_PHASE");
		CT_PHASE.setSqlType(0);

		CT_BLOCK.setColumnName("CT_BLOCK");
		CT_BLOCK.setDataType(Variant.STRING);
		CT_BLOCK.setPreferredOrdinal(3);
		CT_BLOCK.setServerColumnName("CT_BLOCK");
		CT_BLOCK.setSqlType(0);

		CT_LOT.setColumnName("CT_LOT");
		CT_LOT.setDataType(Variant.STRING);
		CT_LOT.setPreferredOrdinal(4);
		CT_LOT.setServerColumnName("CT_LOT");
		CT_LOT.setSqlType(0);

		CT_SEQ.setColumnName("CT_SEQ");
		CT_SEQ.setDataType(Variant.INT);
		CT_SEQ.setPreferredOrdinal(5);
		CT_SEQ.setServerColumnName("CT_SEQ");
		CT_SEQ.setSqlType(0);

		CT_DISC.setCaption("Discount");
		CT_DISC.setColumnName("CT_DISC");
		CT_DISC.setDataType(Variant.INT);
		CT_DISC.setDisplayMask("###");
		CT_DISC.setPreferredOrdinal(6);
		CT_DISC.setServerColumnName("CT_DISC");
		CT_DISC.setSqlType(0);
	}
}
