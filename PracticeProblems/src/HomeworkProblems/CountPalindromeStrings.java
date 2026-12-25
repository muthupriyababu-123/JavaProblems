package HomeworkProblems;

public class CountPalindromeStrings {

	public static void main(String[] args) {
		String s="I like my mom and dad";
		String arr[]=s.split(" ");
		int count=0;
		
		for(int i=0;i<arr.length;i++) {
			String rev="";
			for(int j=arr[i].length()-1; j>=0; j--) {
			    rev = rev + arr[i].charAt(j);
			}
			if(arr[i].equals(rev)) {
				count++;
			}			
			
		}
		
		System.out.println(count);

	}

}
