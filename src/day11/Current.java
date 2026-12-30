package day11;

public class Current extends Account {
	
	double overDraftLimit;
	
	Current(int accNo,String name,String accType,double balance,double overlimit){
		super(accNo,name,accType,balance);
		this.overDraftLimit = overlimit;
	}
	
	void display() {
		super.display();
		System.out.println(overDraftLimit);
	}

}
