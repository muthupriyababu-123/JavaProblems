package ArrayProblems;
import java.util.*;

public class MoveZeroToEndOfArray {

	public static void main(String[] args) {
		int arr[] = {0,5,0,3,8,0,2};
		int j=0;
		for(int i=0;i<arr.length;i++) {			
				if(arr[i]!=0) {
					int temp=arr[i];//temp is 5
					arr[i]=arr[j];//arr[1]=0
					arr[j]=temp;//arr[0]=5
					j++;
				}
			}
		System.out.println("Moving zeroes to end:");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		
		

	}

}
