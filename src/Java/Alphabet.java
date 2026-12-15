package Java;
import java.util.*;

public class Alphabet {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		char ch = input.next().charAt(0);
		
		if((ch>='A' && ch<='Z')||(ch>='a' && ch <'z')){
			System.out.println("Alphabet");
		}else {
			System.out.println("NOt Alphabet");
		
			
		}
			
		
		

	}

}
