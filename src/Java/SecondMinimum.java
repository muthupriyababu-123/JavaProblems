package Java;
import java.util.*;
public class SecondMinimum {

	public static void main(String[] args) {
		int arr[]= {10,50,90,5};
			int min = arr[0];
			int secmin = arr[0];
			for(int i = 1; i<arr.length;i++) {
				if(arr[i]<min) {
					secmin=min;
					min=arr[i];
				}else if(arr[i]<secmin && arr[i]!=min) {
					secmin=arr[i];
					
				}
			}
			System.out.println("Second minimum is "+ secmin);
			
		

	}

}
