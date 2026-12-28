package objectProblems;
class student{
	int id;
	String name;
	student(){
		id=132;
		name="Varun";
		System.out.println("Constructor called");
		
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
	
}

public class Constructor {

	public static void main(String[] args) {
		student s1=new student();		
		s1.display();

	}

}
