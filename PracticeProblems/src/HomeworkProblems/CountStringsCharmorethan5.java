package HomeworkProblems;
import java.util.*;

public class CountStringsCharmorethan5 {

	public static void main(String[] args) {
		String s="I like Giraffe";
		String arr[]=s.split(" ");
		int count=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i].length()>5) {
				count++;
				
			}
			
			
		}
		System.out.println(count);
		
		


	}

}
