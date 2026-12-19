package ArrayProblems;
import java.util.*;

public class SumOfDiagonal {

	public static void main(String[] args) {
		int a[][]= {{1,2,3},{3,4,6},{7,8,9}};
		
		int sum=0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				if(i==j) {
					sum=sum+a[i][j];
				}
			}
			System.out.print(sum);
		}
		System.out.println();

	}

}
