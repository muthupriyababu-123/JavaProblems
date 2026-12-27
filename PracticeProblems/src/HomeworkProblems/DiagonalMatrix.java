package HomeworkProblems;

public class DiagonalMatrix {

	public static void main(String[] args) {
		int arr[][]= {{1,0,0},{0,6,0},{0,0,9}};
		boolean diagonal = false;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(i==j && arr[i][j]!=0) {
					diagonal=true;
					
					
				}
					
				
			}
			
		}
		if(diagonal==true) {
			System.out.println("Diagonal Matrix");
		}else {
			System.out.println("Not a Diagonal Matrix");
		}

	}

}
