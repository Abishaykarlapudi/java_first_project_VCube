package com.oops.inheritances;

public class Vcube {
	
	 public static void main(String[] args) {
		 
		 Laptop l=new Laptop();
		 l.setBrand("love");
		 l.setPrice(100000);
		 l.ram = 123;
		 l.processor="intel i5";
		 l.runIDE();
		 l.compilecode();
		 l.displayDetails();
		 
		 System.out.println("**********************************************");
		 
		 Mobile m = new Mobile();
		 m.setBrand("my");
		 m.setPrice(80000);
		 m.camera="120p";
		 m.battery=7000;
		 m.makeCall();
		 m.takephoto();
		 m.displayDetails();
		 
	 }
	
}
