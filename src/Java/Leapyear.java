package Java;
import java.util.*;

public class Leapyear {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int a = input.nextInt();
		if((a%4==0 && a%100!=0)||(a%400==0)) {
			System.out.println("Leap Year");
		}else {
			System.out.println("Not a leap year");
		}
				

	}

}
