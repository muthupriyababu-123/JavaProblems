package StringProblems;
import java.util.*;
import java.util.regex.*;

public class RemoveDoubleSpaces {

	public static void main(String[] args) {
		String s="Java  Program  ";
		String result=s.replaceAll("[\\s]","");
		System.out.println(result);
		

	}

}
