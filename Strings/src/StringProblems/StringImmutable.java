package StringProblems;
import java.util.*;

public class StringImmutable {

	public static void main(String[] args) {
		//String s="Programming";
		
		//s.concat("World");
		//s=s.concat("World");
		//System.out.println(s);
		//System.out.println(s.length());
		//System.out.println(s.charAt(3));//charAt used access a char at particular index
		//System.out.println(s.substring(3));
		//System.out.println(s.substring(0,3));
		//System.out.println(s.indexOf('g'));
		String str = "Java,C,Pyhton,Sql";
		String arr[]=str.split(",");//split used split , - space etc;
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}

}
