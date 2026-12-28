package MethodProblems;

public class ParameterPassing {
	static void increment(int x) {
		x++;
		x++;
		System.out.println(x);
	}

	public static void main(String[] args) {
		int a=10,b=15;
		increment(a);
		System.out.println(a);
	}

}
