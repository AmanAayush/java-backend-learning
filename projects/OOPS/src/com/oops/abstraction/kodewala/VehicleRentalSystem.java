/*Interview-Level Question (Very Important)
6. Vehicle Rental System

Create an abstract class Vehicle.

Requirements:-

Data members:
vehicleNumber
rentPerDay

Abstract method:
calculateRent(int days)

Concrete method:
displayVehicleDetails()

Subclasses:-
Car
Bike
Bus

Each vehicle should calculate rent differently (e.g., extra service charges).

This question is excellent because it combines:

Abstraction ✅
Inheritance ✅
Method Overriding ✅
Runtime Polymorphism ✅

and is commonly asked in interviews and lab exams.*/
package com.oops.abstraction.kodewala;
abstract class Vehicle
{
	String vehicleNumber;
	double rentPerDay;
	Vehicle(String vehicleNumber,double rentPerDay)
	{
		this.vehicleNumber=vehicleNumber;
		this.rentPerDay=rentPerDay;
		
	}
	public abstract double calculateRent(int days);
	public void displayVehicleDetails(int days)
	{
		System.out.println("Vehile Reg.Number: "+vehicleNumber);
		System.out.println("Rent per day :₹"+rentPerDay);
		System.out.println("Total Rent:₹"+calculateRent(days));
	}
}

class Car extends Vehicle
{
	Car(String vehicleNumber,double rentPerDay)
	{
		super(vehicleNumber,rentPerDay);
		
	}

	@Override
	public double calculateRent(int days) 
	{
		
		return (rentPerDay*days)+1250;
	}
}

class Bike extends Vehicle
{
	Bike(String vehicleNumber,double rentPerDay)
	{
		super(vehicleNumber,rentPerDay);
		
	}

	@Override
	public double calculateRent(int days) 
	{
		
		return (rentPerDay*days)+50;
	}
	
}


class Bus extends Vehicle
{
	Bus(String vehicleNumber,double rentPerDay)
	{
		super(vehicleNumber,rentPerDay);
		
	}

	@Override
	public double calculateRent(int days)
	{
		return (rentPerDay*days)+200;
	}
	
}
public class VehicleRentalSystem {

	public static void main(String[] args) {
		Vehicle car=new Car("PB-11-AK-6016",250);
		car.displayVehicleDetails(7);
		
		System.out.println();
		
		Vehicle bike=new Bike("BR-22-C-5774",55);
		bike.displayVehicleDetails(25);
		System.out.println();
		
		Vehicle bus=new Bus("MH-14-MT-1446",1440);
		bus.displayVehicleDetails(1);
		
		
	}

}
