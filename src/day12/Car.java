package day12;

public class Car extends Vehicle {
	String model="BMW";
	/*
	Car(){
		super();
		System.out.println("Car Constructor");
	}
	*/
	
	Car(String color, String type,String model){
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
