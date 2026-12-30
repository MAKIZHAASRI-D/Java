package day12;

public class Bike extends Vehicle {
	String model="BMW";
	/*
	Bike(){
		super();
		System.out.println("Car Constructor");
	}
	*/
	
	Bike(String color, String type,String model){
		super(color,type);
		this.model = model;
	}
	void display() {
		super.display();
		System.out.println(model+" "+super.color);
	}
	void speed() {
		System.out.println("speed func");
	}

}
