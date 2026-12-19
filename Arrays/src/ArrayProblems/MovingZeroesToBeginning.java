package ArrayProblems;
import java.util.*;

public class MovingZeroesToBeginning {

	public static void main(String[] args) {
		int arr[]= {0,3,0,5,8,0,2};
		int j=0;
		for(int i=arr.length-1;i>=0;i--) {
			if(arr[i]!=0) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j--;
				
			}
		}
		System.out.println("After moving :");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}

	}

}
