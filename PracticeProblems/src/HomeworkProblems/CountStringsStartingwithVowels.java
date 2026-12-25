package HomeworkProblems;
import java.util.*;

public class CountStringsStartingwithVowels {

	public static void main(String[] args) {
		String s="I am Muthu Priya";
		int count=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(i==0 ||s.charAt(i-1)==' '  ) {
				if(ch =='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
				count++;
			}
		}
		
		}
		System.out.println(count);
		

	}

}
