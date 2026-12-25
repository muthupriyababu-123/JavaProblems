package HomeworkProblems;
import java.util.*;
public class FIndLongestAndShortestString {

	public static void main(String[] args) {
		String s="I like Giraffe";
		String arr[]=s.split(" ");
		String longest=arr[0];
		String shortest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i].length()>longest.length()) {
				longest=arr[i];
				
			}
			else if(arr[i].length()<shortest.length()) {
				shortest=arr[i];
			}
			
		}
		System.out.println("Longest string is "+longest);
		System.out.println("shortest string is "+shortest);
		
		

	}

}
