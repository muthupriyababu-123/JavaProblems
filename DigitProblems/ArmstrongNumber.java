package DigitProblems;

public class ArmstrongNumber {

	public static void main(String[] args) {
		int n = 153;
		int temp = n;
		int sum = 0;
		while(n>0) {
			int digit = n%10;//153%10 = 3
			sum = sum+digit*digit*digit;//sum=sum+(int)Math.pow(digit,3);
			n=n/10;
		}
		if(temp==sum) {
			System.out.println("Armstrong number");
		}else {
			System.out.println("Not an armstrong number");
		}

	}

}
