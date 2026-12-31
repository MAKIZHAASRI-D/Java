package day11;

 abstract public class Account {
	
	private int accNo;
	private String name;
	private String accType;
	private double balance;
	
	Account(){
		this.accNo= 0;
		this.name="unknown";
		this.accType="nil";
		this.balance=0.0;
	}
	
	Account(int accNo, String name,String accType,double balance){
		this.accNo=accNo;
		this.name=name;
		this.accType=accType;
		this.balance=balance;
	}
	void display() {
		System.out.println(accNo+" "+name+" "+accType+" "+balance);
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void setBalance(double balance) {
		this.balance = balance;
	}
	void deposit(double amount,String mode) {
		if(amount >=0) {
			balance += amount;
			System.out.println("Deposited : "+amount+" Balance : "+balance+" Deposit Mode : "+mode);		}
		
	}
	void deposit(double amount) {
		if(amount >=0) {
			balance += amount;
			System.out.println("Deposited : "+balance);		}
		
	}
	void deposit(double amount,int trancId) {
		if(amount >=0) {
			balance += amount;
			System.out.println("Deposited : "+amount+" Balance : "+balance+" Transaction ID : "+trancId);		}
		
	}
	public void depPublic(double amount) {
		deposit(amount);
	}
	
	abstract void calcInterest();
	abstract void calcCharges(); 
}

