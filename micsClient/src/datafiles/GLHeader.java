package datafiles;

import com.borland.dx.dataset.*;

public class GLHeader extends TableDataSet
{
	public Column	GL_JCODE	= new Column();
	public Column	GL_TRNO		= new Column();
	public Column	GL_DATE		= new Column();
	public Column	GL_REF		= new Column();
	public Column	GL_PART		= new Column();
	public Column	GL_POST		= new Column();
	public Column	GL_CANCEL	= new Column();
	
	public GLHeader()
	{
		super();

		GL_JCODE.setColumnName("GL_JCODE");
		GL_JCODE.setDataType(Variant.STRING);
		GL_JCODE.setPreferredOrdinal(0);
		GL_JCODE.setServerColumnName("GL_JCODE");
		GL_JCODE.setSqlType(0);

		GL_TRNO.setColumnName("GL_TRNO");
		GL_TRNO.setDataType(Variant.BIGDECIMAL);
		GL_TRNO.setPreferredOrdinal(1);
		GL_TRNO.setServerColumnName("GL_TRNO");
		GL_TRNO.setSqlType(0);

		GL_DATE.setColumnName("GL_DATE");
		GL_DATE.setDataType(Variant.DATE);
		GL_DATE.setDisplayMask("MM/dd/yyyy");
		GL_DATE.setEditMask("MM/dd/yyyy");
		GL_DATE.setPreferredOrdinal(2);
		GL_DATE.setServerColumnName("GL_DATE");
		GL_DATE.setSqlType(0);

		GL_REF.setColumnName("GL_REF");
		GL_REF.setDataType(Variant.STRING);
		GL_REF.setPreferredOrdinal(3);
		GL_REF.setServerColumnName("GL_REF");
		GL_REF.setSqlType(0);

		GL_PART.setColumnName("GL_PART");
		GL_PART.setDataType(Variant.STRING);
		GL_PART.setPreferredOrdinal(4);
		GL_PART.setServerColumnName("GL_PART");
		GL_PART.setSqlType(0);

		GL_POST.setColumnName("GL_POST");
		GL_POST.setDataType(Variant.SHORT);
		GL_POST.setPreferredOrdinal(5);
		GL_POST.setServerColumnName("GL_POST");
		GL_POST.setSqlType(0);

		GL_CANCEL.setColumnName("GL_CANCEL");
		GL_CANCEL.setDataType(Variant.SHORT);
		GL_CANCEL.setPreferredOrdinal(6);
		GL_CANCEL.setServerColumnName("GL_CANCEL");
		GL_CANCEL.setSqlType(0);
	}
}
