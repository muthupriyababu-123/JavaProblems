package InheritanceProblems;
class person{
	int age;
	String name;
	person(int age,String name){
		this.name=name;
		this.age=age;
	}
}
class employee extends person{
	int empId;
	double salary;
	employee(int age,String name,int empId,double salary){
		super(age,name);
		this.empId=empId;
		this.salary=salary;
	}	
	
}
class manager extends employee{
	String dept;
	manager(int age,String name,int empId,double salary,String dept){
		super(age,name,empId,salary);
		this.dept=dept;
	}
	void display() {
		System.out.println("Age:"+age);
		System.out.println("Name:"+name);
		System.out.println("Employee ID:"+empId);
		System.out.println("Salary:"+salary);
		System.out.println("Department:"+dept);
	}
	
	
}

public class RealTimeInheritanceExample {

	public static void main(String[] args) {
		manager m=new manager(20,"Muthu",222,55000,"IT");
		m.display();

	}

}
