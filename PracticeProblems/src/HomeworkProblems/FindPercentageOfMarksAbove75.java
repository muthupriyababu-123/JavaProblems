package HomeworkProblems;
import java.util.*;

public class FindPercentageOfMarksAbove75 {

	public static void main(String[] args) {
		int arr[]= {50,75,46,80,55,95,90};
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>75) {
				double p=arr[i]/100.0;
				double percentage=p*100.0;
				System.out.println(percentage);
				
			}
			
		}
		
		

	}

}
