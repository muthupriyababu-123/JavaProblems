package MethodProblems;
class Person {
    String name = "Muthu";
    int age = 20;
}
class Student extends Person {
    int rollNo = 101;
    void display() {
        System.out.println("Student Details");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
    }
}
class Teacher extends Person {
    String subject = "Java";
    void display() {
        System.out.println("Teacher Details");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Subject: " + subject);
    }
}
public class StudentAndTeacher {

	public static void main(String[] args) { 
		    Student s = new Student();
	        Teacher t = new Teacher();
	        s.display();
	        System.out.println();
	        t.display();
	    
	}

}
