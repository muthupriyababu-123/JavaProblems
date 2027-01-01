package objectProblems;
class stu{
	int id;
	String name;
	stu(int i,String n){
		id=i;
		name=n;
		
	}
	void display() {
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
	}
}

public class ParameterizedConstructor {

	public static void main(String[] args) {
		stu s1=new stu(101,"Thoori");
		stu s2=new stu(102,"varun");
		stu s3=new stu(103,"Priya");
		
		s1.display();
		s2.display();
		

	}

}
