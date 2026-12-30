package day11practice;

public class Vehicle {
	
	private int vehicleId;
	private String vehicleBrand;
	private String model;
	private String vehicleType;
	private double rentalPrice;
	private boolean isAvailable;
	
	Vehicle(){
		this.vehicleId=0;
		this.vehicleBrand="unknown";
		this.model="unknown";
		this.vehicleType="nil";
		this.rentalPrice=0.0;
		this.isAvailable=false;
		}
	Vehicle(int vid,String vb,String model,String vType,double rp,boolean isAvailable){
		this.vehicleId=vid;
		this.vehicleBrand=vb;
		this.model=model;
		this.vehicleType=vType;
		this.rentalPrice=rp;
		this.isAvailable=isAvailable;
	}
	
	public int getVehicleId() {
		return vehicleId;
	}
	
	public void setVehicleId(int x) {
		if(x>0)
			vehicleId=x;
	}
	public String getVehicleBrand() {
		return vehicleBrand;
	}
	public void setVehicleBrand(String x) {
		if(x != null && !x.equals(""))
			vehicleBrand=x;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String x) {
		if(x != null && !x.equals(""))
			model=x;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String x) {
		if(x.toLowerCase().equals("car") || x.toLowerCase().equals("bike"))
			vehicleType=x;
	}
	public double getRentalPrice() {
		return rentalPrice;
	}
	public void setRentalPrice(double x) {
		if(x>0.0)
			rentalPrice=x;
	}
	public boolean getIsAvailable() {
		return isAvailable;
	}
	public void setIsAvailable(boolean x) {
		isAvailable = x;
	}
	
	void display() {
		System.out.println(vehicleId+" "+vehicleBrand+" "+model+" "+vehicleType+" "+rentalPrice+" "+isAvailable);
	}
	
	
	public boolean checkAvailability() {
		return getIsAvailable();
	}
	
	public void updateAvailability(boolean y) {
		setIsAvailable(y);
	}

}
