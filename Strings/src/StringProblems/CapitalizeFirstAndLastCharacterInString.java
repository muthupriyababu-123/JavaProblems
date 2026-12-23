package StringProblems;

import java.util.Scanner;

public class CapitalizeFirstAndLastCharacterInString {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=input.nextLine();
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(i==0 || i==s.length()-1) {
				result=result+Character.toUpperCase(ch);
								
			}else {
				result=result+ch;
				
			}
		}
		System.out.println(result);
	}

}
