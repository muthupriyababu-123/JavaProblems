package InheritanceProblems;
class Animal1{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Dog1 extends Animal1{
	void Bark() {
		System.out.println("Dog is barking");
	}
	
}
class Puppy extends Dog1{
	void weep() {
		System.out.println("Puppy weeps");
	}
}

public class MultilevelInheritance {

	public static void main(String[] args) {
		Puppy p=new Puppy();
		p.eat();
		p.Bark();
		p.weep();
		

	}

}
