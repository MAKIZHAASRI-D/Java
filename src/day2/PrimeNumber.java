package day2;

public class PrimeNumber {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i=1;
		int num = 1;
		while(i<=10) {
			int count = 0;
			for(int j=1;j<=num;j++) {
				if(num%j == 0) {
					count++;
				}
			}
			
			if(count==2) {
				System.out.print(num +" ");
				i++;
			}
			num++;
		}
	}

}
