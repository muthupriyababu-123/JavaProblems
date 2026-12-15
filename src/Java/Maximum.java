package Java;
import java.util.*;
public class Maximum {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println();
		int a = input.nextInt();
		int b = input.nextInt();
		int c = input.nextInt();
		int d = input.nextInt();
		 if(a>b && a>c && a>d) {
			 System.out.println("Maximum is " + a );
		 }else if(b>a && b>c && b>d) {
			 System.out.println("Maximum is " + b );
			 
		 }else if(c>a && c>b && c>d) {
			 System.out.println("Maximum is " + c );
		 }else {
			 System.out.println("Maximum is " + d );
		 }
		
				

	}

}
