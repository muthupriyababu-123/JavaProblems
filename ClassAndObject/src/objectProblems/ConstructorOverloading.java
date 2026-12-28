package objectProblems;
class Stu{
	int id;
	String name;
	int marks;
	Stu(){
		id=0;
		name="Unknown";
		marks=0;
	}
	Stu(int i,String n,int m){
		id=i;
		name=n;
		marks=m;
	}
	void display() {
		System.out.println("ID: "+id);
		System.out.println("NAME: "+name);
		System.out.println("MARKS:"+marks);
		System.out.println();
	}
	
}

public class ConstructorOverloading {

	public static void main(String[] args) {
		Stu s1=new Stu();
		Stu s2=new Stu(102,"Thoori",0);
		Stu s3=new Stu(103,"Varun",5);
		
		s1.display();
		s2.display();
		s3.display();
		

	}

}
