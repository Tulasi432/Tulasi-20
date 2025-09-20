package com.codegnan.oopexamples;

public class CarDemo {

	public static void main(String[] args) {
		CarRentalSystem car1 = new CarRentalSystem();
		car1.setModel("BMW");
		car1.setYear(2030);
		System.out.println("Model:"+car1.getModel());
		System.out.println("year:"+car1.getYear());

	}

}
