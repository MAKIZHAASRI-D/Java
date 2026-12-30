package day12;

public class Vehicle {
	String color;
	String type;
	
	Vehicle(){
		System.out.println("Parent constructor");
	}
	Vehicle(String color,String type){
		this.color = color;
		this.type = type;
		
	}
	
	void display() {
		System.out.println(color+" "+type);
	}

}
