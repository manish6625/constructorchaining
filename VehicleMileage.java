package com.codegnan.oopsconcepts;

import java.util.Scanner;

public class VehicleMileage {
	String v;
	String brand;
	double fuel;
	double distance;

	public VehicleMileage() {
		this("Unavailable","abc");
		
	}


	public VehicleMileage(String v,String brand) {
		this(v,brand,0.0,0.0);
	
	}

	public VehicleMileage(String v,String brand,double fuel,double distance) {
		this.v=v;
		this.brand=brand;
		this.fuel=fuel;
		this.distance=distance;
		
	}
	public double mileage() {
		double m=0;
		m=(distance/fuel);
		return m;
	}
	public void display() {
		System.out.println("Vehicle Details: " +v);
		System.out.println("Brand: "+brand);
		System.out.println("Fuel Consumed: " +fuel);
		System.out.println("Distance travelled: " +distance);
		System.out.println("mileage: " +mileage());
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);	
		String n=sc.next();
		String s=sc.next();
		double d=sc.nextDouble();
		double ex=sc.nextDouble();
		VehicleMileage m=new VehicleMileage(n,s,d,ex);
		m.display();
		sc.close();
	}

}
