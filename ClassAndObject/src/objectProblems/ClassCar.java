package objectProblems;
class Car{
	int speed;
	String colour;
	void accelerate() {
		speed=speed+10;
	}
	void brake() {
		speed=speed;
	}
	void dispaly() {
		System.out.println("Speed:"+speed);
		System.out.println("Colour:"+colour);
	}
}

public class ClassCar {

	public static void main(String[] args) {
		Car c1=new Car();
		Car c2=new Car();
		c1.speed=0;
		c1.colour="Black";
		c2.speed=10;
		c2.colour="Blue";
		c1.dispaly();
		c2.dispaly();
		c1.accelerate();
		c1.dispaly();
		c2.accelerate();
		c2.dispaly();
		c1.brake();
		c1.dispaly();
		c2.brake();
		c2.dispaly();
	

	}

}
