package tools;

import javax.swing.*;
import javax.swing.text.*;

public class RestrictedTextField extends JTextField
{
	protected String validText;

	public RestrictedTextField(String validText)
	{
		setValidText(validText);
	}

	public RestrictedTextField(int columns, String validText)
	{
		super(columns);
		setValidText(validText);
	}

	public RestrictedTextField(String text, String validText)
	{
		super(text);
		setValidText(validText);
	}

	public RestrictedTextField(String text, int columns, String validText)
	{
		super(text, columns);
		setValidText(validText);
	}

	private void setValidText(String validText)
	{
		this.validText = validText;
	}

	public Document createDefaultModel()
	{
		return new RestrictedDocument();
	}

	class RestrictedDocument extends PlainDocument
	{

		public RestrictedDocument()
		{}

		public void insertString(int offset, String string, AttributeSet attributes) throws BadLocationException
		{

			if (string == null)
				return;

			int len = string.length();
			StringBuffer buffer = new StringBuffer(string.length());
			for (int i = 0; i < len; i++)
			{
				char ch = string.charAt(i);
				if (validText.indexOf(ch) >= 0)
					buffer.append(ch);
			}
			super.insertString(offset, new String(buffer), attributes);
		}
	}
}
