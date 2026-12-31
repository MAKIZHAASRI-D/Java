package day11;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Account test = new Account();
		//Account a = new Account(1021,"anu","savings",2000.0);
		//Account a1 = new Account(1022,"arun","savings",2000.0);
		 
		//test.display();
		//a.display();
		//a1.display();
		
		
		
		//a.balance = 50;
		//a.name="alex";
		//Account[] s= new Account[3];
		//int ind=0;
		//s[ind++]= new Account(1023,"ram","current",1000.0);
		//s[ind++]= new Account(1024,"alice","current",1000.0);
		//s[ind++]= new Account(1025,"bob","savings",2000.0);
		/*for(int i=0;i<s.length;i++) {
			s[i].display();
		}
		System.out.println(a.getBalance());
		a.setBalance(500.0);
		System.out.println(a.getBalance());
		a.depPublic(2000.0);
		System.out.println(a.getBalance());
		*/
		
		Savings s1 = new Savings(100,"Anu","Savings",1000.0,5);
		s1.display();
		s1.calcInterest();
		
		Current c = new Current(102,"Arun","Current",5000.0,100);
		c.display();
		/*a.deposit(100001);
		a1.deposit(100,"Atm");
		a.deposit(250,1023);*/
		
		/*Account x = new Current(102,"Arun","Current",5000.0,100);
		 * x.display();
		 * x.withdraw();
		
		 * can access the parent and child common function
		 * cannot access the child only functions
		 */
		s1.calcCharges();
		s1.calcInterest();
		c.calcCharges();
		c.calcInterest();
		

	}

}
