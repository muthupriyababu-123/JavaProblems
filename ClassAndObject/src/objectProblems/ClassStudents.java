package objectProblems;
class Students{
	int rollnumber;
	String name;
	int marks;

      void dispaly() {
    	  System.out.println("ID:"+rollnumber);
    	  System.out.println("NAME:"+name);
    	  System.out.println("MARKS:"+marks);
	
}
}
public class ClassStudents {

	public static void main(String[] args) {
		Students s1=new Students();
		Students s2=new Students();
		s1.rollnumber=101;
		s1.name="Muthu";
		s1.marks=90;
		s2.rollnumber=102;
		s2.name="Priya";
		s2.marks=80;
		s1.dispaly();
		s2.dispaly();
		

	}

}
