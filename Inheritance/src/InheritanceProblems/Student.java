package InheritanceProblems;
class Person {

    String name = "Muthu";
    int age = 20;
}

class Student8 extends Person {

    int rollNo = 101;
    double marks = 95.5;

    void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);
    }
}
public class Student {
	public static void main(String[] args) {

        Student8 s = new Student8();

        s.display();
}

}
