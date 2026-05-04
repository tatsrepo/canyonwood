package datafiles;

import com.borland.dx.dataset.*;

public class PriceFile extends TableDataSet
{
	public Column	P_SITE		= new Column();
	public Column	P_PHASE		= new Column();
	public Column	P_BLOCK		= new Column();
	public Column	P_LOT		= new Column();
	public Column	P_TYPE		= new Column();
	public Column	P_SIZE		= new Column();
	public Column	P_PRICE		= new Column();
	public Column	P_DISC		= new Column();
	public Column	P_OWNER		= new Column();
	public Column	P_STATUS	= new Column();

	public PriceFile()
	{
		super();
		P_SITE.setCaption("Site");
		P_SITE.setColumnName("P_SITE");
		P_SITE.setDataType(Variant.STRING);
		P_SITE.setPreferredOrdinal(0);
		P_SITE.setServerColumnName("P_SITE");
		P_SITE.setSqlType(0);

		P_PHASE.setCaption("Phase");
		P_PHASE.setColumnName("P_PHASE");
		P_PHASE.setDataType(Variant.STRING);
		P_PHASE.setPreferredOrdinal(1);
		P_PHASE.setServerColumnName("P_PHASE");
		P_PHASE.setSqlType(0);

		P_BLOCK.setCaption("Block");
		P_BLOCK.setColumnName("P_BLOCK");
		P_BLOCK.setDataType(Variant.STRING);
		P_BLOCK.setPreferredOrdinal(2);
		P_BLOCK.setServerColumnName("P_BLOCK");
		P_BLOCK.setSqlType(0);

		P_LOT.setCaption("Lot");
		P_LOT.setColumnName("P_LOT");
		P_LOT.setDataType(Variant.STRING);
		P_LOT.setPreferredOrdinal(3);
		P_LOT.setServerColumnName("P_LOT");
		P_LOT.setSqlType(0);

		P_SIZE.setCaption("Lot Area (sq.m.)");
		P_SIZE.setColumnName("P_SIZE");
		P_SIZE.setDataType(Variant.BIGDECIMAL);
		P_SIZE.setDisplayMask("###,###.00");
		P_SIZE.setPreferredOrdinal(5);
		P_SIZE.setServerColumnName("P_SIZE");
		P_SIZE.setSqlType(0);

		P_PRICE.setCaption("Price/sq.m.");
		P_PRICE.setColumnName("P_PRICE");
		P_PRICE.setDataType(Variant.BIGDECIMAL);
		P_PRICE.setDisplayMask("###,###,###.00");
		P_PRICE.setPreferredOrdinal(6);
		P_PRICE.setServerColumnName("P_PRICE");
		P_PRICE.setSqlType(0);

		P_DISC.setCaption("Discount");
		P_DISC.setColumnName("P_DISC");
		P_DISC.setDataType(Variant.INT);
		P_DISC.setDisplayMask("###");
		P_DISC.setPreferredOrdinal(7);
		P_DISC.setServerColumnName("P_DISC");
		P_DISC.setSqlType(0);

		P_OWNER.setCaption("Owner");
		P_OWNER.setColumnName("P_OWNER");
		P_OWNER.setDataType(Variant.STRING);
		P_OWNER.setPreferredOrdinal(8);
		P_OWNER.setServerColumnName("P_OWNER");
		P_OWNER.setSqlType(0);

		P_TYPE.setCaption("Lot Type");
		P_TYPE.setColumnName("P_TYPE");
		P_TYPE.setDataType(Variant.SHORT);
		P_TYPE.setPreferredOrdinal(9);
		P_TYPE.setServerColumnName("P_TYPE");
		P_TYPE.setSqlType(0);

		P_STATUS.setCaption("Status");
		P_STATUS.setColumnName("P_STATUS");
		P_STATUS.setDataType(Variant.SHORT);
		P_STATUS.setPreferredOrdinal(10);
		P_STATUS.setServerColumnName("P_STATUS");
		P_STATUS.setSqlType(0);
	}
}
