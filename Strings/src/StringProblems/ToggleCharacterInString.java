package StringProblems;
import java.util.*;

public class ToggleCharacterInString {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=input.nextLine();
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(Character.isUpperCase(ch)) {
				result=result+Character.toLowerCase(ch);
			}else if(Character.isLowerCase(ch)) {
				result=result+Character.toUpperCase(ch);
			}else {
				result=result+ch;
			}
		}
		System.out.println("Toggle string: "+result);

	}

}
