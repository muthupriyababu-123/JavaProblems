package HomeworkProblems;
import java.util.*;

public class CountStringsEndingWithParticularChar {

	public static void main(String[] args) {
		String s="I like giraffe";
		int count=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='e' ) {
				
				count++;
			
		}
		
		}
		System.out.println(count);
		

		

	}

}
