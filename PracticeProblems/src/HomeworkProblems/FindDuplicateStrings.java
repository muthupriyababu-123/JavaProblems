package HomeworkProblems;

public class FindDuplicateStrings {

	public static void main(String[] args) {
		String s="I like both the moon and the star";
		String arr[]=s.split(" ");
		boolean duplicate=false;
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i].equals(arr[j])) {
					duplicate=true;
					System.out.println(arr[i]);
				}
				
			}
			
			
		}
		
	}

}
