package com.codegnan.oopsconcepts;

import java.util.Scanner;


public class Manageemployee {
	int empid;
	String name;
	double salary;
	int exp;

	public Manageemployee() {
		this(0, "Unknown");
	}

	public Manageemployee(int empid, String name) {
		this(empid, name, 0.0,0);
		// TODO Auto-generated constructor stub
	}

	/*public Manageemployee(int empid, String name, double salary) {
		this(empid,name,salary,exp);

	}*/
	public Manageemployee(int empid, String name, double salary,int exp) {
		this.empid=empid;
		this.name=name;
		this.salary=salary;
		this.exp=exp;
		
	}
	public double calbonus() {
		double bonus = 0;
		if(this.exp<3) {
			bonus=salary*0.05;
		}
		if(this.exp>=3 && this.exp<=7) {
			bonus=salary*0.10;
		}
		if(this.exp>7) {
			bonus=salary*0.15;
		}
		return bonus;
	}
	public void display() {
		System.out.println("ID: " +empid);
		System.out.println("Name: "+name);
		System.out.println("Salary: " +salary);
		System.out.println("Experience: " +exp);
		System.out.println("Bonus: " +calbonus());
	}
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);	
	int e=sc.nextInt();
	String n=sc.next();
	double d=sc.nextDouble();
	int ex=sc.nextInt();
	Manageemployee m=new Manageemployee(e,n,d,ex);
	m.display();
	sc.close();
	
	}	
}