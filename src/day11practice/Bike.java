package day11practice;

public class Bike extends Vehicle {
	int engineCapacity;
	String bikeType;
	
	Bike(int vid,String vb,String m,String vt,double rp,boolean isAvailable,int cc,String bikeType){
		super(vid,vb,m,vt,rp,isAvailable);
		this.engineCapacity = cc;
		this.bikeType = bikeType;
	}
	
	void displayBikeDetails() {
		System.out.println(super.getVehicleId() + " "+super.getVehicleBrand()+" "+super.getModel()+" "+super.getVehicleType()+" "+super.getRentalPrice()+" "+super.getIsAvailable()+" "+engineCapacity+" "+bikeType);
	}

}
