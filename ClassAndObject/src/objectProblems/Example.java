package objectProblems;
class Car{
	String colour="Blue";
	int speed=0;
	void accelerate() {
		speed=speed+20;
	}
	void brake() {
		speed=0;
	}void display(){
		System.out.println("Colour:"+colour);
		System.out.println("speed:"+speed);
	}
}

public class Example {

	public static void main(String[] args) {
		Car c1=new Car();
		c1.display();
		c1.accelerate();
		c1.display();
		c1.brake();
		c1.display();

	}

}
