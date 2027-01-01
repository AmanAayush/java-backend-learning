/*Vechile as a Parent Class ,with Car and Bike as child classes implementing their own fuelType().*/
package com.oops.inheritance.methodoverriding.kodewala;

class Vechile
{
	public void fuelType()
	{
		System.out.println("Fuel Type Config........");
	}
}

class Car extends Vechile
{
	String carName;
	String fuelType;
	Car(String carName,
			String fuelType	)
	{
		this.carName=carName;
		this.fuelType=fuelType;
	}
	@Override
	public void fuelType()
	{
	if(fuelType.equalsIgnoreCase("Diseal"))
	{
		System.out.println(carName);
		System.out.println("Better power and torque.");
		System.out.println("As Observed..More milege than Petrol Cars.");
	}
	else
	{
		System.out.println(carName);
		System.out.println(carName+" comes with Petrol engine only!!No need for DPF.");
	}
	}
}

class Bike extends Vechile

{
	String bikeName;
	Bike(String bikeName)
	{
		this.bikeName=bikeName;
	}
	
	@Override
	public void fuelType()
	{
		System.out.println(bikeName);
		System.out.println("Bike fuel Type is Petrol only.");
	}
}
public class Automobile {

	public static void main(String[] args) {
		Vechile car1=new Car("Honda Amaze VX","petrol");
		Vechile jeep =new Car("Mahindra CJ3B","diseal");
		Vechile bike1=new Bike("Bajaj CT 110");
		
car1.fuelType();
System.out.println();
jeep.fuelType();
System.out.println();
bike1.fuelType();
	}

}
