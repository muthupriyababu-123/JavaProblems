package InheritanceProblems;
class A{
	int one=1;
}
class B{
	int two=2;
}
class C{
	int three=3;
}
public class MultipleInheritance1 {

	public static void main(String[] args) {
		C obje=new C();
		B obje1=new B();
		A obje2=new A();
		
		System.out.println(obje2.one);
		System.out.println(obje1.two);
		System.out.println(obje.three);
		

	}

}
