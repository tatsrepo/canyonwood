package datafiles;

import com.borland.dx.dataset.TableDataSet;
import com.borland.dx.dataset.Column;
import com.borland.dx.dataset.Variant;

public class TaxFile extends TableDataSet
{
	public Column			TX_CODE				= new Column();
	public Column			TX_DESC				= new Column();
	public Column			TX_RATE				= new Column();
	public Column			TX_SALES			= new Column();
	public Column			TX_PURCH			= new Column();

	public TaxFile()
	{
		super();

		TX_CODE.setCaption("Code");
		TX_CODE.setColumnName("TX_CODE");
		TX_CODE.setDataType(Variant.STRING);
		TX_CODE.setPreferredOrdinal(0);
		TX_CODE.setServerColumnName("TX_CODE");
		TX_CODE.setSqlType(0);

		TX_DESC.setCaption("D e s c r i p t i o n");
		TX_DESC.setColumnName("TX_DESC");
		TX_DESC.setDataType(Variant.STRING);
		TX_DESC.setPreferredOrdinal(1);
		TX_DESC.setServerColumnName("TX_DESC");
		TX_DESC.setSqlType(0);

		TX_RATE.setCaption("Rate");
		TX_RATE.setColumnName("TX_RATE");
		TX_RATE.setDataType(Variant.FLOAT);
		TX_RATE.setDisplayMask("###.##");
		TX_RATE.setPreferredOrdinal(2);
		TX_RATE.setServerColumnName("TX_RATE");
		TX_RATE.setSqlType(0);

		TX_SALES.setCaption("Sales Acct");
		TX_SALES.setColumnName("TX_SALES");
		TX_SALES.setDataType(Variant.STRING);
		TX_SALES.setPreferredOrdinal(3);
		TX_SALES.setServerColumnName("TX_SALES");
		TX_SALES.setSqlType(0);

		TX_PURCH.setCaption("Purchase Acct");
		TX_PURCH.setColumnName("TX_PURCH");
		TX_PURCH.setDataType(Variant.STRING);
		TX_PURCH.setPreferredOrdinal(4);
		TX_PURCH.setServerColumnName("TX_PURCH");
		TX_PURCH.setSqlType(0);
	}
}
