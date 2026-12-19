package ArrayProblems;
import java.util.*;

public class LeftRotation {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int k=2;// how many times we need to rotate
		for(int r=1;r<=k; r++) {
			int first = arr[0];
			for(int i=0;i<n-1;i++) {
				arr[i]=arr[i+1];
				
			}
			arr[n-1]=first;
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		
		
		
		
		

	}

}
