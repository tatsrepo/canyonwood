package datafiles;

import com.borland.dx.dataset.*;

public class MessageFile extends TableDataSet
{
	public Column	MS_TYPE		= new Column();
	public Column	MS_CODE		= new Column();
	public Column	MS_DESC		= new Column();

	public MessageFile()
	{
		super();

		MS_TYPE.setColumnName("MS_TYPE");
		MS_TYPE.setDataType(Variant.STRING);
		MS_TYPE.setPreferredOrdinal(0);
		MS_TYPE.setServerColumnName("MS_TYPE");
		MS_TYPE.setSqlType(0);

		MS_CODE.setCaption("Code");
		MS_CODE.setColumnName("MS_CODE");
		MS_CODE.setDataType(Variant.STRING);
		MS_CODE.setPreferredOrdinal(1);
		MS_CODE.setServerColumnName("MS_CODE");
		MS_CODE.setSqlType(0);

		MS_DESC.setCaption("M  e  s  s  a  g  e");
		MS_DESC.setColumnName("MS_DESC");
		MS_DESC.setDataType(Variant.STRING);
		MS_DESC.setPreferredOrdinal(2);
		MS_DESC.setServerColumnName("MS_DESC");
		MS_DESC.setSqlType(0);
	}
}
