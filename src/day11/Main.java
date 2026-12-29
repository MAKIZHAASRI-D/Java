package day11;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account test = new Account();
		Account a = new Account(1021,"anu","savings",2000.0);
		Account a1 = new Account(1022,"arun","savings",2000.0);
		
		test.display();
		a.display();
		a1.display();
		
		
		
		//a.balance = 50;
		//a.name="alex";
		Account[] s= new Account[3];
		int ind=0;
		s[ind++]= new Account(1023,"ram","current",1000.0);
		s[ind++]= new Account(1024,"alice","current",1000.0);
		s[ind++]= new Account(1025,"bob","savings",2000.0);
		for(int i=0;i<s.length;i++) {
			s[i].display();
		}
		System.out.println(a.getBalance());
		a.setBalance(500.0);
		System.out.println(a.getBalance());
		a.depPublic(2000.0);
		System.out.println(a.getBalance());
		
		

	}

}
