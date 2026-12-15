package com.oops.inheritances;

public class Laptop extends Device {
	
	Integer ram;
	String processor;

	@Override
	public void displayDetails() {
		System.out.println("This laptop belong to : "+getBrand());
		System.out.println("This laptop Price is :"+getPrice());
		System.out.println("This laptop has the ram of :"+ram);
		System.out.println("This laptop has the Processor Of :"+processor);
	}
	
	 public void runIDE() {
		 System.out.println("It was running in somthing");
	 }
	 public void compilecode() {
		 System.out.println("This code is compiled");
	 }

}
