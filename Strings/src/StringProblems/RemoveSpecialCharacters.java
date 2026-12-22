package StringProblems;
import java.util.regex.*;

public class RemoveSpecialCharacters {

	public static void main(String[] args) {
		String s="Hello@123#Java!";
		String result=s.replaceAll("[^a-zA-Z0-9]","");//selects all char except the alphabets(a-z,A-Z,digits)
		System.out.println(result);
		

	}

}
