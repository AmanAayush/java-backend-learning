/*Q4: Car Manufacturing Tracker

Create class Car.

Requirements:

SIB:

Car factory configuration loaded

Static variable:

totalCarsManufactured

IIB:

Increase number of cars manufactured.

Constructor:

Accept car model name

Print:

Car manufactured: <model>

Create 3 car objects.

Print total cars manufactured.
  */
package com.constructorchaining.practise;

public class Car {
	String carName;
	static int totalCarsManufactured;
	static
	{
		System.out.println("Car factory configuration loaded.....");
	}
	{
		totalCarsManufactured++;
	}
	Car(String _carName)
	{
		this.carName=_carName;
		System.out.println("\nCar manufactured: "+carName);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Car car1=new Car("Maruti 800 (Vxi)");
Car car2=new Car("Hyundai i10 Nios(Magna)");
Car car3=new Car("Honda Amaze VX(2025)");

System.out.println("\n\nTotal Number of Cars Manufactured: "+totalCarsManufactured);
	}

}
