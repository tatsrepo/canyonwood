package datafiles;

import com.borland.dx.dataset.*;

public class GLJCode extends TableDataSet
{
	public Column	GL_JCODE	= new Column();
	public Column	GL_JDESC	= new Column();
	public Column	GL_RECS		= new Column();

	public GLJCode()
	{
		super();

		GL_JCODE.setColumnName("GL_JCODE");
		GL_JCODE.setDataType(Variant.STRING);
		GL_JCODE.setPreferredOrdinal(0);
		GL_JCODE.setServerColumnName("GL_JCODE");
		GL_JCODE.setSqlType(0);

		GL_JDESC.setColumnName("GL_JDESC");
		GL_JDESC.setDataType(Variant.STRING);
		GL_JDESC.setPreferredOrdinal(1);
		GL_JDESC.setServerColumnName("GL_JDESC");
		GL_JDESC.setSqlType(0);

		GL_RECS.setColumnName("GL_RECS");
		GL_RECS.setDataType(Variant.INT);
		GL_RECS.setPreferredOrdinal(2);
		GL_RECS.setServerColumnName("GL_RECS");
		GL_RECS.setSqlType(0);
	}
}
