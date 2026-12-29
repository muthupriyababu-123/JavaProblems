package objectProblems;
class Mobile3{
	private String brand;
	private String model;
	private double price;
	public void setDetails(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }
	public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }
}
public class ANotherMobile {

	public static void main(String[] args) {
		Mobile3 m=new Mobile3();
		m.setDetails("Samsung","S25FE",75000);
        m.displayDetails();

	}

}
