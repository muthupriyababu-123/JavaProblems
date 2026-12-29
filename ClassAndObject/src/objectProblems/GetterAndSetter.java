package objectProblems;
class Student1{
	private int age;		
	
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
}
public class GetterAndSetter {

	public static void main(String[] args) {
		Student1 s= new Student1();
		s.setAge(24);
		System.out.println(s.getAge());
	}
}