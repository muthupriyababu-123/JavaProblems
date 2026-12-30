package InheritanceProblems;
class Animal5{
	void eat() {
		System.out.println("Animal eats");
	}
}
class Dog5 extends Animal5{
	void barks() {
		System.out.println("Dog barks");
	}
}
class cat extends Animal5{
	void meow() {
		System.out.println("Cat meows");
	}
}
public class HierarchicalInheritance {

	public static void main(String[] args) {
		Dog5 d=new Dog5();
		cat c=new cat();
		d.barks();
		d.eat();
		c.meow();
		c.eat();

	}

}
