package com.oops.inheritances;

public class Device {

	private String brand;
	private Integer price;

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public Integer getPrice() {
		return price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}

	public void displayDetails() {
		System.out.println("The brand is : " + brand);
		System.out.println("The price is : " + price);
	}

}
