package datafiles;

import com.borland.dx.dataset.*;

public class CRDetail extends TableDataSet
{
	public Column	CR_TRNO		= new Column();
	public Column	CR_SEQ		= new Column();
	public Column	CR_TYPE		= new Column();
	public Column	CR_BANK		= new Column();
	public Column	CR_CKNO		= new Column();
	public Column	CR_CKDATE	= new Column();
	public Column	CR_CKAMT	= new Column();
	public Column	CR_POST		= new Column();
	
	public CRDetail()
	{
		super();

		CR_TRNO.setColumnName("CR_TRNO");
		CR_TRNO.setDataType(Variant.BIGDECIMAL);
		CR_TRNO.setPreferredOrdinal(0);
		CR_TRNO.setServerColumnName("CR_TRNO");
		CR_TRNO.setSqlType(0);

		CR_SEQ.setColumnName("CR_SEQ");
		CR_SEQ.setDataType(Variant.INT);
		CR_SEQ.setPreferredOrdinal(1);
		CR_SEQ.setServerColumnName("CR_SEQ");
		CR_SEQ.setSqlType(0);

		CR_TYPE.setCaption("Type");
		CR_TYPE.setColumnName("CR_TYPE");
		CR_TYPE.setDataType(Variant.SHORT);
		CR_TYPE.setPreferredOrdinal(2);
		CR_TYPE.setServerColumnName("CR_TYPE");
		CR_TYPE.setSqlType(0);

		CR_BANK.setCaption("Bank");
		CR_BANK.setColumnName("CR_BANK");
		CR_BANK.setDataType(Variant.STRING);
		CR_BANK.setPreferredOrdinal(3);
		CR_BANK.setServerColumnName("CR_BANK");
		CR_BANK.setSqlType(0);

		CR_CKNO.setCaption("CK Number");
		CR_CKNO.setColumnName("CR_CKNO");
		CR_CKNO.setDataType(Variant.STRING);
		CR_CKNO.setPreferredOrdinal(4);
		CR_CKNO.setServerColumnName("CR_CKNO");
		CR_CKNO.setSqlType(0);

		CR_CKDATE.setCaption("Date");
		CR_CKDATE.setColumnName("CR_CKDATE");
		CR_CKDATE.setDataType(Variant.TIMESTAMP);
		CR_CKDATE.setDisplayMask("MM/dd/yyyy");
		CR_CKDATE.setEditMask("^MM/dd/yyyy");
		CR_CKDATE.setPreferredOrdinal(5);
		CR_CKDATE.setServerColumnName("CR_CKDATE");
		CR_CKDATE.setSqlType(0);

		CR_CKAMT.setCaption("Amount");
		CR_CKAMT.setColumnName("CR_CKAMT");
		CR_CKAMT.setDataType(Variant.BIGDECIMAL);
		CR_CKAMT.setDisplayMask("###,###,###.00");
		CR_CKAMT.setPreferredOrdinal(6);
		CR_CKAMT.setServerColumnName("CR_CKAMT");
		CR_CKAMT.setSqlType(0);

		CR_POST.setColumnName("CR_POST");
		CR_POST.setDataType(Variant.SHORT);
		CR_POST.setPreferredOrdinal(7);
		CR_POST.setServerColumnName("CR_POST");
		CR_POST.setSqlType(0);
	}
}
