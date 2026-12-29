package objectProblems;
class BankAccount{
	private double balance;
	public double getBalance(){
		return balance;
	}
	public void deposit(double amount) {
		if(amount > 0) {
			balance=balance+amount;
			System.out.println("Amount Deposited");
		}else {
			System.out.println("Invalid amount");
		}
	}
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance=balance-amount;
			System.out.println("Withdraw Successful");
			
		}else {
			System.out.println("Insufficient Balance");
		}
	}
}

public class Encapsulation {

	public static void main(String[] args) {
		BankAccount b=new BankAccount();
		b.deposit(10000);
		b.withdraw(2000);
		System.out.println(b.getBalance());
		

	}

}
