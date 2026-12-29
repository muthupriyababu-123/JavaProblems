package objectProblems;
class Mobile1{
	private String brand;
	private String model;
	private double price;
	
	public void setBrand(String brand) {
		this.brand=brand;
	}
	public String getBrand() {
		return brand;
	}
	public void setModel(String model) {
		this.model=model;
		
	}
	public String getModel() {
		return model;
	}
	public void setPrice(double price) {
		this.price=price;
	}
	public double getPrice() {
		return price;
	}
}
public class Mobile {
	public static void main(String[] args) {
		Mobile1 m= new Mobile1();
		m.setBrand("Samsung");
		m.setModel("s25");
		m.setPrice(50000);
		System.out.println("Brand:"+ m.getBrand());
		System.out.println("Model:"+ m.getModel());
		System.out.println("Price:"+ m.getPrice());


	}

}
