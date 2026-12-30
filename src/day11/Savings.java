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

}
