package HomeworkProblems;
import java.util.Arrays;

public class SortStringsAlphabetically {

	public static void main(String[] args) {
		String s="Giraffe";
		s=s.toLowerCase();
		char arr[]=s.toCharArray();
		Arrays.sort(arr);
		String result = new String(arr);
		System.out.println(result);
		
		

	}

}
