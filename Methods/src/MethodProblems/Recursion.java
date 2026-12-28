package MethodProblems;

public class Recursion {
	static int factorial(int n) {
		if(n==1) {
			return 1;
		}
		return n* factorial(n-1);//Recursion calling a function by itself;
	}

	public static void main(String[] args) {
		System.out.println(factorial(5));
		

	}

}
