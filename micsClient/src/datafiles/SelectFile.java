package datafiles;

import com.borland.dx.dataset.TableDataSet;
import com.borland.dx.dataset.Column;
import com.borland.dx.dataset.Variant;

public class SelectFile extends TableDataSet
{
	public Column	P_SELE	= new Column();
	public Column	P_DESC	= new Column();

	public SelectFile()
	{
		super();

		P_SELE.setCaption("Select");
		P_SELE.setColumnName("P_SELE");
		P_SELE.setDataType(Variant.SHORT);
		P_SELE.setPreferredOrdinal(0);
		P_SELE.setServerColumnName("P_SELE");
		P_SELE.setSqlType(0);

		P_DESC.setCaption("Description");
		P_DESC.setColumnName("P_DESC");
		P_DESC.setDataType(Variant.STRING);
		P_DESC.setPreferredOrdinal(1);
		P_DESC.setServerColumnName("P_DESC");
		P_DESC.setSqlType(0);
	}
}
