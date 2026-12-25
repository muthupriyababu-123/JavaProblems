package HomeworkProblems;

public class SearchAParticularString {

	public static void main(String[] args) {
		String s="I like Giraffe";
		String arr[]=s.split(" ");
		for(int i=0;i<arr.length;i++) {
			if(arr[i].equals("like")) {
				System.out.println(arr[i]);
			
			}
			
		}

	}

}
