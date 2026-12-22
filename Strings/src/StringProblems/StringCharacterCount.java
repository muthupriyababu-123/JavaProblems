package StringProblems;
import java.util.*;

public class StringCharacterCount {

	public static void main(String[] args) {
		String s = "Hello@123";
		int DigitCount=0;
		int CharCount=0;
		int SpecialCharCount=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if( Character.isDigit(ch)) {
				DigitCount++;
			}else if(Character.isLetter(ch)) {
				CharCount++;
			}else {
				SpecialCharCount++;
			}
				
			}
		System.out.println("Character count is "+CharCount);
		System.out.println("Digit count is "+DigitCount);
		System.out.println(" Special Character count is "+SpecialCharCount);

	}

}
