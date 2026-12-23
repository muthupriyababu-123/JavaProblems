package StringProblems;
import java.util.*;
import java.util.regex.*;

public class RemoveAllCharExceptAlphabets {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=input.nextLine();
		String result=s.replaceAll("[^a-zA-Z]","");
		System.out.println(result);
		

	}

}
