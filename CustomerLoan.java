package com.codegnan.oopsconcepts;

import java.util.Scanner;

public class CustomerLoan {

	int loadid;
	String name;
	double loanamount;
	String loanType;

	public CustomerLoan() {
		this(0,"Unknown");
		
	}


	public CustomerLoan(int loanid,String name) {
		this(loanid,name,0.0,"Unknown");
	
	}

	public CustomerLoan(int loadid,String name,double loanamount,String loanType) {
		this.loadid=loadid;
		this.name=name;
		this.loanamount=loanamount;
		this.loanType=loanType;
		
	}
	public double type() {
		double i=0;
		if(loanType.equals("Home")) {
			i=8;	
		}
		if(loanType.equals("Car")) {
			i=9;
		}
		if(loanType.equals("Personal")) {
			i=11;
		}
		return i;
	}
	public double payable() {
		double total_payment_payable;
		total_payment_payable=this.loanamount+(loanamount*type()/100);
		return total_payment_payable;
	}
	public void display() {
		System.out.println("Loan ID: " +loadid);
		System.out.println("Customer Name: "+name);
		System.out.println("Loan Amount: " +loanamount);
		System.out.println("Loan Type: " +loanType);
		System.out.println("Total Payable: " +payable());
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);	
		int n=sc.nextInt();
		String s=sc.next();
		double d=sc.nextDouble();
		String ex=sc.next();
		CustomerLoan m=new CustomerLoan(n,s,d,ex);
		m.display();
		sc.close();
	}

}
