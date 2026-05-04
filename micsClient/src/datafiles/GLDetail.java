package datafiles;

import com.borland.dx.dataset.TableDataSet;
import com.borland.dx.dataset.Column;
import com.borland.jb.util.TriStateProperty;
import com.borland.dx.dataset.DataSet;
import com.borland.dx.dataset.ColumnChangeAdapter;
import com.borland.dx.dataset.Variant;
import com.borland.dx.dataset.CalcType;

public class GLDetail extends TableDataSet
{
	public Column	GL_JCODE	= new Column();
	public Column	GL_TRNO		= new Column();
	public Column	GL_SEQ		= new Column();
	public Column	GL_ACCT		= new Column();
	public Column	GL_DESC		= new Column();
	public Column	GL_DR		= new Column();
	public Column	GL_CR		= new Column();
	public Column	GL_POST		= new Column();
	
	public GLDetail()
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

		GL_SEQ.setColumnName("GL_SEQ");
		GL_SEQ.setDataType(Variant.INT);
		GL_SEQ.setPreferredOrdinal(2);
		GL_SEQ.setServerColumnName("GL_SEQ");
		GL_SEQ.setSqlType(0);

		GL_ACCT.setCaption("Account");
		GL_ACCT.setColumnName("GL_ACCT");
		GL_ACCT.setDataType(Variant.STRING);
		GL_ACCT.setPreferredOrdinal(3);
		GL_ACCT.setServerColumnName("GL_ACCT");
		GL_ACCT.setSqlType(0);

		GL_DESC.setCalcType(CalcType.CALC);
		GL_DESC.setCaption("D e s c r i p t i o n");
		GL_DESC.setColumnName("GL_DESC");
		GL_DESC.setDataType(Variant.STRING);
		GL_DESC.setPreferredOrdinal(4);
		GL_DESC.setServerColumnName("GL_DESC");
		GL_DESC.setSqlType(0);

		GL_DR.setCaption("Debit");
		GL_DR.setColumnName("GL_DR");
		GL_DR.setDataType(Variant.BIGDECIMAL);
		GL_DR.setDisplayMask("###,###,###.00");
		GL_DR.setPreferredOrdinal(5);
		GL_DR.setServerColumnName("GL_DR");
		GL_DR.setSqlType(0);

		GL_CR.setCaption("Credit");
		GL_CR.setColumnName("GL_CR");
		GL_CR.setDataType(Variant.BIGDECIMAL);
		GL_CR.setDisplayMask("###,###,###.00");
		GL_CR.setPreferredOrdinal(6);
		GL_CR.setServerColumnName("GL_CR");
		GL_CR.setSqlType(0);

		GL_POST.setColumnName("GL_POST");
		GL_POST.setDataType(Variant.SHORT);
		GL_POST.setPreferredOrdinal(7);
		GL_POST.setServerColumnName("GL_POST");
		GL_POST.setSqlType(0);
	}
}
