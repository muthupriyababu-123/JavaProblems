package DigitProblems;
import java.util.*;

public class SumOfOddEven {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int n = input.nextInt();
		int OddSum =0;
		int EvenSum = 0;
		for(int i = 1;i <= n; i++) {
			if(i % 2 != 0) {
				OddSum= OddSum + i;
				
				
			}else {
				EvenSum=EvenSum + i;
			}
		}
		System.out.println("OddSum "+ OddSum);
		System.out.println("EvenSum "+ EvenSum);

	}

}
