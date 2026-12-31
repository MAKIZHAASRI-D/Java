package day11;

public class Savings extends Account {
	int interestRate;
	Savings(int accNo,String name,String accType,double balance,int interestRate){
		super(accNo,name,accType,balance);
		this.interestRate = interestRate;
	}
	
	void calcInterest() {
		double i=super.getBalance() * interestRate/100.0;
		System.out.println(i);
	}
	void display() {
		super.display();
		System.out.println(" "+interestRate);
	}
	void deposit(double amount) {
		super.deposit(amount);
	}
	void deposit(double amount , String mode) {
		super.deposit(amount, mode);
	}
	void deposit(double amount, int trancId) {
		super.deposit(amount, trancId);
	}
	/*void calcInterest(){
		double b = super.getBalance();
		System.out.println(b*interestRate/100);
		
	}*/
	void calcCharges() {
		super.display();
	}

}
