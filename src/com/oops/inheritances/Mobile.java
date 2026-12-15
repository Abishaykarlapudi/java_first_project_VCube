package com.oops.inheritances;

public class Mobile extends Device {

	String  camera;
	Integer battery;
	
	public void makeCall() {
		System.out.println("sim vesuko raa babu !!");
	}
	
	public void takephoto() {
		System.out.println("click !! \nhere is the photo");
	}
	
	public void displayDetails() {
			System.out.println("The brand name is : "+getBrand());
			System.out.println("The phone price is : "+getPrice());
			System.out.println("The phone has the cam of : "+ camera);
			System.out.println("The phone has the battery capacity of :"+battery);
	}

}
