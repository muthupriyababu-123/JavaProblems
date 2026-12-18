package ArrayProblems;
import java.util.*;

public class ThirdLargestElement {

	public static void main(String[] args) {
		int arr[]= {10,40,90,20,30};
		int max=arr[0];
		int second=arr[0];
		int third=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				third=second;
				second=max;
				max=arr[i];
			}else if(arr[i]>third && arr[i]!= second && arr[i]!=max) {
				third=arr[i];
			}
		}
		System.out.println("Third maximum is "+ third);
		

	}

}
