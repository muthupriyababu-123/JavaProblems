package HomeworkProblems;
import java.util.*;

public class FindSecondestHighestMark {

	public static void main(String[] args) {
		int arr[]= {30,40,20,50,80};
		int max=arr[0];
		int second=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				second=max;
				max=arr[i];
			}else if(arr[i]>second && arr[i]!=max) {
				second=arr[i];
				
			}
		}
		System.out.println("the second highest is "+second);
		

	}

}
