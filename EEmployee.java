package com.codegnan.OOP;

public class EEmployee {
	private String name;
	private int employeeID;
	private double salary;
	
	public EEmployee(String name, int employeeID, double salary) {
		super();
		this.name = name;
		this.employeeID = employeeID;
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getEmployeeID() {
		return employeeID;
	}
	public void setEmployeeID(int employeeID) {
		this.employeeID = employeeID;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		if(salary>0) {
		this.salary = salary;
	}else {
		System.out.println("Salary must be positive");
	}
	}
	public void displayEmployeeInfo() {
	System.out.println("Employee ID: "+ employeeID);	
	System.out.println("Employee Name: "+ employeeName);
	System.out.println("Salary ");
	}
	public static void main(String[] args) {
		EEmployee emp1=new EEmployee(509,"Teja",36000);
		emp1.displayEmployeeInfo();
		emp1.employeeID(618);
		emp1.setName("Sai");
		emp1.setSalary(45000);
	}

}
