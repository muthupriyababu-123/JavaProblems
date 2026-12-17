package ArrayProblems;
import java.util.*;

public class MinimumElement {

	public static void main(String[] args) {
		int arr[]= {10,30,15,50,23};
		int min=arr[0];
		for(int i=1;i<=arr.length-1;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println("Minimum is "+ min);

	}

}
