package datafiles;

import com.borland.dx.dataset.*;

public class QueryLib extends TableDataSet
{
	public Column	Q_SET		= new Column();
	public Column	Q_FILE		= new Column();
	public Column	Q_CAPTION	= new Column();
	public Column	Q_WIDTH		= new Column();
	public Column	Q_FIELD		= new Column();
	public Column	Q_ORDER		= new Column();
	public Column	Q_KEYS		= new Column();
	public Column	Q_SQL		= new Column();

	public QueryLib()
	{
		super();

		Q_SET.setCaption("Set Name");
		Q_SET.setColumnName("Q_SET");
		Q_SET.setDataType(Variant.STRING);
		Q_SET.setPreferredOrdinal(0);
		Q_SET.setServerColumnName("Q_SET");
		Q_SET.setSqlType(0);

		Q_FILE.setCaption("File Name");
		Q_FILE.setColumnName("Q_FILE");
		Q_FILE.setDataType(Variant.STRING);
		Q_FILE.setPreferredOrdinal(1);
		Q_FILE.setServerColumnName("Q_FILE");
		Q_FILE.setSqlType(0);

		Q_CAPTION.setColumnName("Q_CAPTION");
		Q_CAPTION.setDataType(Variant.STRING);
		Q_CAPTION.setPreferredOrdinal(2);
		Q_CAPTION.setServerColumnName("Q_CAPTION");
		Q_CAPTION.setSqlType(0);

		Q_WIDTH.setColumnName("Q_WIDTH");
		Q_WIDTH.setDataType(Variant.STRING);
		Q_WIDTH.setPreferredOrdinal(3);
		Q_WIDTH.setServerColumnName("Q_WIDTH");
		Q_WIDTH.setSqlType(0);

		Q_FIELD.setColumnName("Q_FIELD");
		Q_FIELD.setDataType(Variant.STRING);
		Q_FIELD.setPreferredOrdinal(4);
		Q_FIELD.setServerColumnName("Q_FIELD");
		Q_FIELD.setSqlType(0);

		Q_ORDER.setColumnName("Q_ORDER");
		Q_ORDER.setDataType(Variant.STRING);
		Q_ORDER.setPreferredOrdinal(5);
		Q_ORDER.setServerColumnName("Q_ORDER");
		Q_ORDER.setSqlType(0);

		Q_KEYS.setColumnName("Q_KEYS");
		Q_KEYS.setDataType(Variant.STRING);
		Q_KEYS.setPreferredOrdinal(6);
		Q_KEYS.setServerColumnName("Q_KEYS");
		Q_KEYS.setSqlType(0);

		Q_SQL.setColumnName("Q_SQL");
		Q_SQL.setDataType(Variant.STRING);
		Q_SQL.setPreferredOrdinal(7);
		Q_SQL.setServerColumnName("Q_SQL");
		Q_SQL.setSqlType(0);
	}
}
