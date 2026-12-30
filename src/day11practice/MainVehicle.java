package day11practice;

public class MainVehicle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c1= new Car(101,"TATA","heron","car",10000,true,2,"petrol");
		c1.displayCarDetails();
		Car c2= new Car(102,"Mahindra","Thar","car",30000,true,4,"petrol");
		c2.displayCarDetails();
		Bike b1 = new Bike(102,"RoyalEnfield","xx","bike",3000,true,2,"petrol");
		Bike b2 = new Bike(101,"TVS","Raider125","bike",1000,true,2,"petrol");
		b1.displayBikeDetails();
		b2.displayBikeDetails();
		System.out.println();
		System.out.println();
		c1.display();
		c2.display();
		b1.display();
		b2.display();
		System.out.println();
		System.out.println();
		c1.setRentalPrice(40000);
		c1.displayCarDetails();
		b1.setIsAvailable(false);
		b1.displayBikeDetails();
		
	}

}
