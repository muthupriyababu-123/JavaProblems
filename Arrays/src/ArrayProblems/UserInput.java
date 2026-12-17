package ArrayProblems;
import java.util.*;

public class UserInput {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int arr[]=new int[5];
		System.out.println("Enter the 5 elements:");
		for(int i=0;i<arr.length;i++) {
			arr[i]=input.nextInt();
			System.out.println(arr[i]);
		}

	}

}
