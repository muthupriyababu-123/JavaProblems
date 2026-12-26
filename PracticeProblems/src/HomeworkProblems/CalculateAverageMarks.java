package HomeworkProblems;
import java.util.*;

public class CalculateAverageMarks {

	public static void main(String[] args) {
		int arr[]= {50,55,60,65,70,75};
		double avg;
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		avg=sum/arr.length;
		System.out.println("The average is "+avg);

	}

}
