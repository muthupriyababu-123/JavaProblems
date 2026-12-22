package StringProblems;
import java.util.regex.*;
import java.util.regex.Pattern;

public class RegularExpression {

	public static void main(String[] args) {
		String s = "Hello123";
		Pattern p=Pattern.compile("[\\d]+");//to store the pattern that we want to search
		Matcher m=p.matcher(s);//it will serach for the pattern in the given string
		if(m.find()) {
			System.out.println("Number found:"+m.group());
		}

	}

}
