package ArrayProblems;
import java.util.*;

public class SecondLargestElement {
	

	public static void main(String[] args) {
		int arr[]= {10,50,80,30,10};
		int max=arr[0];//max is 10;
		int second=arr[0];//second is also 10;
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				second=max;
				max=arr[i];
			}else if(arr[i]>second && arr[i]!=max) {
				second=arr[i];
			}
			
		}
		System.out.println("Second largest element is "
+ second);		

	}

}
