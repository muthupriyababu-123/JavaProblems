package objectProblems;
class Student5{
	int rollNo;
	String name;
	static String college="KITE";
	Student5(int rollNo,String name){
		this.rollNo=rollNo;
		this.name=name;
	}
	void display() {
		System.out.println(rollNo);
		System.out.println(name);
		System.out.println(college);
	}
}
public class StaticMembers {

	public static void main(String[] args) {
		Student5 s1=new Student5(132,"Priya");
		Student5 s2=new Student5(122,"Thoori");
		Student5 s3=new Student5(990,"varun");
		s1.display();
		s2.display();
		s3.display();

	}

}
