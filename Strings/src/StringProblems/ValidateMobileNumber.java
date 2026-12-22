package StringProblems;
import java.util.regex.*;

import java.util.*;

public class ValidateMobileNumber {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter Mobile number");
		String mobile=input.nextLine();
		if(mobile.matches("[0-9]{10}")) {
			System.out.println("Valid mobile number");
			
		}else {
			System.out.println("Invalid");
		}
		

	}

}
