package StringProblems;
import java.util.regex.*;
import java.util.*;

public class ValidPassword {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("EnterPassword");
		String mobile=input.nextLine();
		if(mobile.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%!&^+=]).{8,}")) {
			System.out.println("Valid Password ");
			
		}else {
			System.out.println("Invalid");
		}
		
		

	}

}
//? positive look ahead
//*zero or more char
//.any char