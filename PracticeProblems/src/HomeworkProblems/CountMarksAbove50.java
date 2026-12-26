package HomeworkProblems;
import java.util.*;

public class CountMarksAbove50 {

	public static void main(String[] args) {
		int arr[]= {30,50,60,40,75,90};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>50) {
				count=count+1;
			}
		}
		System.out.println("The count is "+count);
		

	}

}
