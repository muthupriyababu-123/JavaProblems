package StringProblems;

import java.util.regex.*;

import java.util.*;

public class RemoveBracketsFromAnAlgebraicExpression {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter an expression");
		String s=input.nextLine();
		String result=s.replaceAll("[(){},\\[\\]]","");
		System.out.println(result);

	}

}
