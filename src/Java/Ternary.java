package Java;
import java.util.*;

public class Ternary {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int a = input.nextInt();
		int b = input.nextInt();
		int c = input.nextInt();
		int d = input.nextInt();
		
		int max = (a>b)?a:b;
		max=(max>c)?max:c;
		max=(max>d)?max:d;

		System.out.println("The maximum is "+ max);
	}

}
