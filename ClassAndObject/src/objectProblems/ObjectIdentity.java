package objectProblems;
class Student{
	int id;
	String name;
}

public class ObjectIdentity {

	public static void main(String[] args) {
		Student s1=new Student();
		Student s2=new Student();
		s1.id=132;
		s1.name="Muthu";
		s2.id=132;
		s2.name="Muthu";
		System.out.println(s1==s2);
		
	

	}

}
