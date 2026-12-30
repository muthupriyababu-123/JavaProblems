package InheritanceProblems;
class Animal7{
	void eat() {
		System.out.println("Animal eats");
	}
}
class dog extends Animal7{
	void bark() {
		System.out.println("Dog barks");
	}
}
class cat5 extends Animal7{
	void meow() {
		System.out.println("Cat meows");
	}
}
class puppy extends dog{
	void weep() {
		System.out.println("Puppy weeps");
	}
}
public class HybridInheritance {

	public static void main(String[] args) {
		puppy p=new puppy();
		cat5 c=new cat5();
		p.eat();
		p.bark();
		p.weep();
		c.eat();
		c.meow();

	}

}
