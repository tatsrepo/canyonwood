package tools;

import javax.swing.*;
import javax.swing.text.*;

public class UCTextField extends JTextField
{
	 public UCTextField()
	 {
		 super();
	 }

	 public UCTextField(int cols)
	 {
		 super(cols);
	 }

	 protected Document createDefaultModel()
	 {
		 return new UpperCaseDoc();
	 }

	 static class UpperCaseDoc extends PlainDocument
	 {
		 public void insertString(int offs, String str, AttributeSet a) throws BadLocationException
		 {
			if (str == null)
				return;

			char[] upper = str.toCharArray();
			for (int i = 0; i < upper.length; i++)
				upper[i] = Character.toUpperCase(upper[i]);

			super.insertString(offs, new String(upper), a);
		}
	}
}
