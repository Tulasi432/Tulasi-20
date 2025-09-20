package com.codegnan.oopexamples;

public class Employee {
	private int employeeId;
	private String Name;
	 private double salaray;
	 public Employee(int employeeId, String name, double salaray) {
		super();
		this.employeeId = employeeId;
		Name = name;
		this.salaray = salaray;
	 }
 //private int employeeId;
 public int getEmployeeId() {
	return employeeId;
}
 public void setEmployeeId(int employeeId) {
	this.employeeId = employeeId;
 }
 public String getName() {
	return Name;
 }
 public void setName(String name) {
	Name = name;
 }
 public double getSalaray() {
	return salaray;
 }
 public void setSalaray(double salaray) {
	 if(salaray>0) {
	this.salaray = salaray;
 }else {
	 System.out.println("salaray must be positive");
 }
 }
public void displayInfo() {
	System.out.println("Enter EmployeeName"+Name);
	System.out.println("Enter Salary");
}
 
 
}
