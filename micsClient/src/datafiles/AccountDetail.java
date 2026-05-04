package datafiles;

import com.borland.dx.dataset.*;

public class AccountDetail extends TableDataSet
{
	public Column	AC_CODE			= new Column();
	public Column	AC_CYCLE		= new Column();
	public Column	AC_PDR			= new Column();
	public Column	AC_PCR			= new Column();
	public Column	AC_BALANCE		= new Column();
	public Column	AC_BUDGET		= new Column();
	public Column	AC_VARIANCE		= new Column();

	public AccountDetail()
	{
		super();

		AC_CODE.setCaption("Code");
		AC_CODE.setColumnName("AC_CODE");
		AC_CODE.setDataType(Variant.STRING);
		AC_CODE.setPreferredOrdinal(0);
		AC_CODE.setServerColumnName("AC_CODE");
		AC_CODE.setSqlType(0);

		AC_CYCLE.setCaption("Cycle");
		AC_CYCLE.setColumnName("AC_CYCLE");
		AC_CYCLE.setDataType(Variant.TIMESTAMP);
		AC_CYCLE.setDisplayMask("MM/dd/yyyy");
		AC_CYCLE.setEditMask("MM/dd/yyyy");
		AC_CYCLE.setPreferredOrdinal(1);
		AC_CYCLE.setServerColumnName("AC_CYCLE");
		AC_CYCLE.setSqlType(0);

		AC_PDR.setCaption("Debit");
		AC_PDR.setColumnName("AC_PDR");
		AC_PDR.setDataType(Variant.BIGDECIMAL);
		AC_PDR.setDisplayMask("###,###,###.00##");
		AC_PDR.setPreferredOrdinal(2);
		AC_PDR.setServerColumnName("AC_PDR");
		AC_PDR.setSqlType(0);

		AC_PCR.setCaption("Credit");
		AC_PCR.setColumnName("AC_PCR");
		AC_PCR.setDataType(Variant.BIGDECIMAL);
		AC_PCR.setDisplayMask("###,###,###.00##");
		AC_PCR.setPreferredOrdinal(3);
		AC_PCR.setEditable(false);
		AC_PCR.setServerColumnName("AC_PCR");
		AC_PCR.setSqlType(0);

		AC_BUDGET.setCaption("Budget");
		AC_BUDGET.setColumnName("AC_BUD");
		AC_BUDGET.setDataType(Variant.BIGDECIMAL);
		AC_BUDGET.setDisplayMask("###,###,###.00##");
		AC_BUDGET.setPreferredOrdinal(4);
		AC_BUDGET.setServerColumnName("AC_BUD");
		AC_BUDGET.setSqlType(0);

		AC_BALANCE.setCalcType(CalcType.CALC);
		AC_BALANCE.setCaption("Balance");
		AC_BALANCE.setColumnName("AC_BALANCE");
		AC_BALANCE.setDataType(Variant.BIGDECIMAL);
		AC_BALANCE.setDisplayMask("###,###,###.00##CR;###,###,###.00##DB");
		AC_BALANCE.setPreferredOrdinal(5);
		AC_BALANCE.setServerColumnName("AC_BALANCE");
		AC_BALANCE.setSqlType(0);

		AC_VARIANCE.setCalcType(CalcType.CALC);
		AC_VARIANCE.setCaption("Variance");
		AC_VARIANCE.setColumnName("AC_VARIANCE");
		AC_VARIANCE.setDataType(Variant.BIGDECIMAL);
		AC_VARIANCE.setDisplayMask("###,###,###.00##");
		AC_VARIANCE.setPreferredOrdinal(6);
		AC_VARIANCE.setServerColumnName("AC_VARIANCE");
		AC_VARIANCE.setSqlType(0);
	}
}
