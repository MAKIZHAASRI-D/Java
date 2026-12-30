package day11practice;

public class Car extends Vehicle{
	int seatingCapacity;
	String fuelType;
	
	Car(int vid,String vb,String m,String vt,double rp,boolean isAvailable,int cap,String fuelType){
		super(vid,vb,m,vt,rp,isAvailable);
		this.seatingCapacity = cap;
		this.fuelType = fuelType;
	}
	
	void displayCarDetails() {
		System.out.println(super.getVehicleId() + " "+super.getVehicleBrand()+" "+super.getModel()+" "+super.getVehicleType()+" "+super.getRentalPrice()+" "+super.getIsAvailable()+" "+seatingCapacity+" "+fuelType);
	}

}
