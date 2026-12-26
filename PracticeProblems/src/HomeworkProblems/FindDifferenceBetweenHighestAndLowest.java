package HomeworkProblems;

public class FindDifferenceBetweenHighestAndLowest {

	public static void main(String[] args) {
		int arr[]= {60,90,75,55,80,90,70};
		int max=arr[0];
		int min=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}else if(arr[i]<min) {
				min=arr[i];
			}
			
		}
		System.out.println("The maximum is "+max);
		System.out.println("The maximum is "+min);
		System.out.println("The difference is "+(max-min));

	}

}
