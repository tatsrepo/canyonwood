package tools;

public class NumberField extends RestrictedTextField
{
	private static final String VALID_TEXT = "0123456789";

	public NumberField()
	{
		super(VALID_TEXT);
	}

	public NumberField(int columns)
	{
		super(columns, VALID_TEXT);
	}

	public int getValue(int def)
	{
		int result = def;
		String text = getText();
		if (text != null && text.length() != 0)
		{
			try
			{
				result = Integer.parseInt(text);
			}
			catch (NumberFormatException e)
			{

			}
		}
		return result;
	}

	public void setValue(int value)
	{
		setText(Integer.toString(value));
	}
}
