package tools;

public class BreakDate
{
	protected Integer mm;
	protected Integer dd;
	protected Integer yy;

	public BreakDate(String dateString)
	{
		yy = yy.decode(dateString.substring(0, 4));
		mm = mm.decode(dateString.substring(5, 7));
		dd = dd.decode(dateString.substring(8, 10));
	}

	public int getMM()
	{
		return mm.intValue() - 1;
	}

	public int getDD()
	{
		return dd.intValue();
	}

	public int getYY()
	{
		return yy.intValue();
	}

	public String getStrMM()
	{
		return mm.toString();
	}

	public String getStrDD()
	{
		return dd.toString();
	}

	public String getStrYY()
	{
		return yy.toString();
	}
}
