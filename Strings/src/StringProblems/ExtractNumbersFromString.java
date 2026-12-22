package StringProblems;
import java.util.*;
import java.util.regex.*;

public class ExtractNumbersFromString {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a String:");
		String s=input.nextLine();
		Pattern p=Pattern.compile("\\d+");
		Matcher m=p.matcher(s);
		while(m.find()) {
			System.out.println(m.group());
		}
		
		

	}

}
