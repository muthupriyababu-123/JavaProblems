package MethodProblems;
// method overloading is defined as it has same method name with different parameter

public class MethodOverloading {
	static int add(int a,int b) {
		return a+b;
	}
	static int add(int a,int b,int c){
		return a+b+c;
	}

	public static void main(String[] args) {
		System.out.println(add(10,20,30));
		System.out.println(add(10,20));

	}

}
