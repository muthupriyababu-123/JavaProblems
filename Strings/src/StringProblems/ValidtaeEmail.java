package StringProblems;
import java.util.regex.*;
import java.util.*;
public class ValidtaeEmail {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter Email");
		String mobile=input.nextLine();
		if(mobile.matches("[a-z0-9]+@[a-z]+\\.+[a-z]{2,}")) {
			System.out.println("Valid Email ");
			
		}else {
			System.out.println("Invalid");
		}
		

		
	}

}
