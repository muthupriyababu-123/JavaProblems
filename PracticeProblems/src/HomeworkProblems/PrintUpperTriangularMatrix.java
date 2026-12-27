package HomeworkProblems;

public class PrintUpperTriangularMatrix {

	public static void main(String[] args) {
		int arr[][] = {{1,2,3},{0,5,6},{0,0,9}};
                for(int i=0; i<arr.length; i++) {
            for(int j=0; j<arr.length; j++) {
            	if(i<=j) {
                    System.out.print(arr[i][j] + " ");
                }
                else {
                    System.out.println("  ");
                }
            
            }
        }
        
		

	}

}
