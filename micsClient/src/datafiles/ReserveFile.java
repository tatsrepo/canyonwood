package datafiles;

import com.borland.dx.dataset.*;
import com.borland.jb.util.*;

public class ReserveFile extends TableDataSet
{
	public Column	CR_CODE			= new Column();
	public Column	CR_SITE			= new Column();
	public Column	CR_PHASE		= new Column();
	public Column	CR_BLOCK		= new Column();
	public Column	CR_LOT			= new Column();
	public Column	CR_TYPE			= new Column();
	public Column	CR_SIZE			= new Column();
	public Column	CR_PRICE		= new Column();
	public Column	CR_RESFEE		= new Column();
	public Column	CR_DP			= new Column();
	public Column	CR_BAL			= new Column();
	public Column	CR_YRS2PAY		= new Column();
	public Column	CR_INT			= new Column();
	public Column	CR_AMORT		= new Column();
	public Column	CR_AGENT		= new Column();
	public Column	CR_SDATE		= new Column();
	public Column	CR_STAT			= new Column();
	public Column	CR_CURRENCY		= new Column();
	public Column	CR_FACTOR		= new Column();

	public ReserveFile()
	{
		CR_CODE.setColumnName("CR_CODE");
		CR_CODE.setPreferredOrdinal(0);
		CR_CODE.setDataType(Variant.BIGDECIMAL);
		CR_CODE.setServerColumnName("CR_CODE");
		CR_CODE.setSqlType(0);

		CR_SITE.setCaption("Site");
		CR_SITE.setColumnName("CR_SITE");
		CR_SITE.setDataType(Variant.STRING);
		CR_SITE.setPreferredOrdinal(1);
		CR_SITE.setServerColumnName("CR_SITE");
		CR_SITE.setSqlType(0);

		CR_PHASE.setCaption("Phase");
		CR_PHASE.setColumnName("CR_PHASE");
		CR_PHASE.setDataType(Variant.STRING);
		CR_PHASE.setPreferredOrdinal(2);
		CR_PHASE.setServerColumnName("CR_PHASE");
		CR_PHASE.setSqlType(0);

		CR_BLOCK.setCaption("Block");
		CR_BLOCK.setColumnName("CR_BLOCK");
		CR_BLOCK.setDataType(Variant.STRING);
		CR_BLOCK.setPreferredOrdinal(3);
		CR_BLOCK.setServerColumnName("CR_BLOCK");
		CR_BLOCK.setSqlType(0);

		CR_LOT.setCaption("Lot No.");
		CR_LOT.setColumnName("CR_LOT");
		CR_LOT.setDataType(Variant.STRING);
		CR_LOT.setPreferredOrdinal(4);
		CR_LOT.setServerColumnName("CR_LOT");
		CR_LOT.setSqlType(0);

		CR_TYPE.setCaption("Lot Type");
		CR_TYPE.setColumnName("CR_TYPE");
		CR_TYPE.setDataType(Variant.SHORT);
		CR_TYPE.setPreferredOrdinal(6);
		CR_TYPE.setVisible(TriStateProperty.FALSE);
		CR_TYPE.setServerColumnName("CR_TYPE");
		CR_TYPE.setSqlType(0);

		CR_SIZE.setCaption("Size(sq.m.)");
		CR_SIZE.setColumnName("CR_SIZE");
		CR_SIZE.setDataType(Variant.BIGDECIMAL);
		CR_SIZE.setDisplayMask("###,###.00");
		CR_SIZE.setPreferredOrdinal(7);
		CR_SIZE.setServerColumnName("CR_SIZE");
		CR_SIZE.setSqlType(0);

		CR_PRICE.setCaption("Price/sq.m.)");
		CR_PRICE.setColumnName("CR_PRICE");
		CR_PRICE.setDataType(Variant.BIGDECIMAL);
		CR_PRICE.setDisplayMask("###,###,###.00");
		CR_PRICE.setPreferredOrdinal(8);
		CR_PRICE.setServerColumnName("CR_PRICE");
		CR_PRICE.setSqlType(0);

		CR_RESFEE.setCaption("Reservation Fee");
		CR_RESFEE.setColumnName("CR_RESFEE");
		CR_RESFEE.setDataType(Variant.BIGDECIMAL);
		CR_RESFEE.setDisplayMask("###,###,###.00");
		CR_RESFEE.setPreferredOrdinal(9);
		CR_RESFEE.setServerColumnName("CR_RESFEE");
		CR_RESFEE.setSqlType(0);

		CR_DP.setCaption("D.P. %");
		CR_DP.setColumnName("CR_DP");
		CR_DP.setDataType(Variant.INT);
		CR_DP.setDisplayMask("###");
		CR_DP.setPreferredOrdinal(10);
		CR_DP.setServerColumnName("CR_DP");
		CR_DP.setSqlType(0);

		CR_BAL.setCaption("Balance");
		CR_BAL.setColumnName("CR_BAL");
		CR_BAL.setDataType(Variant.BIGDECIMAL);
		CR_BAL.setDisplayMask("###,###,###.00");
		CR_BAL.setPreferredOrdinal(11);
		CR_BAL.setServerColumnName("CR_BAL");
		CR_BAL.setSqlType(0);

		CR_YRS2PAY.setColumnName("CR_YRS2PAY");
		CR_YRS2PAY.setDataType(Variant.INT);
		CR_YRS2PAY.setDisplayMask("###");
		CR_YRS2PAY.setPreferredOrdinal(12);
		CR_YRS2PAY.setVisible(TriStateProperty.FALSE);
		CR_YRS2PAY.setServerColumnName("CR_YRS2PAY");
		CR_YRS2PAY.setSqlType(0);

		CR_INT.setColumnName("CR_INT");
		CR_INT.setDataType(Variant.INT);
		CR_INT.setDisplayMask("###");
		CR_INT.setPreferredOrdinal(13);
		CR_INT.setServerColumnName("CR_INT");
		CR_INT.setSqlType(0);

		CR_AMORT.setColumnName("CR_AMORT");
		CR_AMORT.setDataType(Variant.BIGDECIMAL);
		CR_AMORT.setDisplayMask("###,###.00");
		CR_AMORT.setPreferredOrdinal(14);
		CR_AMORT.setServerColumnName("CR_AMORT");
		CR_AMORT.setSqlType(0);

		CR_AGENT.setColumnName("CR_AGENT");
		CR_AGENT.setDataType(Variant.STRING);
		CR_AGENT.setPreferredOrdinal(15);
		CR_AGENT.setServerColumnName("CR_AGENT");
		CR_AGENT.setSqlType(0);

		CR_SDATE.setColumnName("CR_SDATE");
		CR_SDATE.setDataType(Variant.TIMESTAMP);
		CR_SDATE.setDisplayMask("MM/dd/yyyy");
		CR_SDATE.setEditMask("MM/dd/yyyy");
		CR_SDATE.setPreferredOrdinal(16);
		CR_SDATE.setServerColumnName("CR_SDATE");
		CR_SDATE.setSqlType(0);

		CR_STAT.setColumnName("CR_STAT");
		CR_STAT.setDataType(Variant.SHORT);
		CR_STAT.setPreferredOrdinal(17);
		CR_STAT.setServerColumnName("CR_STAT");
		CR_STAT.setSqlType(0);

		CR_CURRENCY.setColumnName("CR_CURRENCY");
		CR_CURRENCY.setDataType(Variant.STRING);
		CR_CURRENCY.setPreferredOrdinal(18);
		CR_CURRENCY.setServerColumnName("CR_CURRENCY");
		CR_CURRENCY.setSqlType(0);

		CR_FACTOR.setColumnName("CR_FACTOR");
		CR_FACTOR.setDataType(Variant.DOUBLE);
		CR_FACTOR.setPreferredOrdinal(19);
		CR_FACTOR.setServerColumnName("CR_FACTOR");
		CR_FACTOR.setSqlType(0);
	}
}
