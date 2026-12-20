package DigitProblems;
import java.util.*;
public class ReverseNumber {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int n = input.nextInt();
		int rev =0;
		while(n>0) {
			int digit = n%10;//n%10 == 1234%10 =4
			rev = rev*10+digit;//0*10+4
			n=n/10;
		}
		System.out.println(rev);
		

	}

}
