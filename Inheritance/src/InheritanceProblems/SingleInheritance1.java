package InheritanceProblems;
class Dad{
	int money=2000;
	void ShowMoney() {
		System.out.println("Dad has Rs."+money);
	}
}
class son extends Dad{
	void useMoney() {
		System.out.println("Son is using the money");
	}
}
public class SingleInheritance1 {

	public static void main(String[] args) {
		son s=new son();
		s.ShowMoney();
		s.useMoney();
		

	}

}
