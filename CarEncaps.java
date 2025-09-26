package com.codegnan.OOP;

public class CarEncaps {
	private String model;
	private int year;
	
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}

public static void main(String[] args) {
	CarEncaps car1=new CarEncaps();
	car1.setModel("Audi A5");
	car1.setYear(2025);
	System.out.println("Model:"+car1.getModel()+ " and" + " Year :"+car1.getYear());
}
}