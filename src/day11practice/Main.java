package day11practice;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Vehicle a = new Vehicle();
		Vehicle b = new Vehicle(101,"TVS","Raider 125","bike",100000.0,true);
		a.display();
		b.display();
		Vehicle[] v = new Vehicle[50];
		System.out.println("Enter the number vehicle you want to add: ");
		int n = sc.nextInt();
		int count =0;
		for(int i=0;i<n;i++) {
			System.out.println("Vehicle ID: ");
			int vid = sc.nextInt();
			for(int j=0;j<count;j++) {
				if(v[j].getVehicleId() == vid) {
					System.out.println("ID already exists.");
					break;
				}
			}
			sc.nextLine();
			System.out.println("Vehicle Brand: ");
			String vb = sc.nextLine();
			System.out.println("Vehicle Model: ");
			String vm = sc.nextLine();
			System.out.println("Vehicle Type: ");
			String vt = sc.nextLine();
			System.out.println("Rental Price: ");
			double rp = sc.nextDouble();
			System.out.println("Availability: ");
			boolean isAvail = sc.nextBoolean();
			
			v[i] = new Vehicle(vid,vb,vm,vt,rp,isAvail);
			count++;
		}
		
		for(int i=0;i<count;i++) {
			v[i].display();
		}
		
		for(int i=0;i<count;i++) {
			if(v[i].getIsAvailable() == true) {
				v[i].display();
			}
		}
		
		System.out.println("Enter the ID to search: ");
		int search = sc.nextInt();
		for(int i=0;i<count;i++) {
			if(v[i].getVehicleId() == search) {
				v[i].display();
				break;
			}
		}
		
		System.out.println("Enter the Vehicle ID and Rental Price: ");
		int uVID = sc.nextInt();
		double uRP = sc.nextDouble();
		for(int i=0;i<count;i++) {
			if(v[i].getVehicleId() == uVID) {
				v[i].setRentalPrice(uRP);
				break;
			}
		}
		
		System.out.println("Enter the Vehicle ID and Availability Status: ");
		int auVID=sc.nextInt();
		boolean auIS = sc.nextBoolean();
		for(int i=0;i<count;i++) {
			if(v[i].getVehicleId() == auVID) {
				v[i].setIsAvailable(auIS);
				break;
			}
		}
		
		for(int i = 0;i<count;i++) {
			v[i].display();
		}
		sc.close();
	}
		
}
