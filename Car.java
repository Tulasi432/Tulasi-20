package com.codegnan.oopexamples;

public class Car {
   String brand;
   String model;
   int year;
   public Car(String brand,String model,int year) {
	   this.brand=brand;
	   this.model=model;
	   this.year=year;
			   
   }
   public Car() {
	   
   }
   //non-static method.
   public void displayCarDetails() {
	   System.out.println("Car Brand:"+brand);
	   System.out.println("Car Model:"+model);
	   System.out.println("Car Year:"+year);
	   
	   
   }
	public static void main(String[] args) {
		Car defaultCar=new Car();
		defaultCar.displayCarDetails();
		Car parametersConstructors=new Car("Honda","carmy",2020);
		parametersConstructors.displayCarDetails();
		
		

	}

}
