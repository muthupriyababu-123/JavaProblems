package ArrayProblems;

public class SparseMatrix2DArray {

	public static void main(String[] args) {
		int arr[][]= {{1,0,0},{0,4,8},{0,0,7}};
		int zero=0;
		int digit=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[i][j]==0) {
					zero++;
				}else {
					digit++;
				}
				
			}
			
		}if(zero>digit) {
			System.out.println("Sparse Matrix");
		}else {
			System.out.println(" Not a Sparse Matrix");
		}

	}

}
