/*🔹 4. Ride Booking System (Uber/Ola/Rapido style)
Parent class: Ride
Method: calculateFare()

Child classes:

MiniRide
PrimeRide
AutoRide

👉 Different fare calculations

💡 Dynamic pricing logic*/
package com.oops.inheritance.methodoverriding.kodewala;
class Ride
{

String pickupPoint;
String destination;
double distance;
Ride(String pickupPoint,
String destination,double distance)
{
	
	this.pickupPoint=pickupPoint;
	this.destination=destination;
	this.distance=distance;
}

	public void calculateFare()
	{
		
		System.out.println("Your Ride Fair from "+pickupPoint+" to"+destination+" is ₹ " );
	}
}



class MiniRide extends Ride

{
	MiniRide(String pickupPoint,
			String destination,double distance)
	{
		super(pickupPoint,destination,distance);
	}
	@Override
	public void calculateFare()
	{
		double rideFare=distance*12;//₹12/km
		System.out.println("Your Mini Ride Fare from "+pickupPoint+" to "+destination+" is ₹"+rideFare );
		System.out.println();
		
	}
}
class PrimeRide extends Ride
{
	PrimeRide(String pickupPoint,
			String destination,double distance)
	{
		super(pickupPoint,destination,distance);
	}
	@Override
	public void calculateFare()
	{
		double rideFare=distance*20;//₹20/km
		System.out.println("Your Premium Ride Fare from "+pickupPoint+" to "+destination+" is ₹"+rideFare );
		System.out.println();
	}
}
class AutoRide extends Ride
{
	AutoRide(String pickupPoint,
			String destination,double distance)
	{
		super(pickupPoint,destination,distance);
	}
	@Override
	public void calculateFare()
	{
		double rideFare=distance*8;//₹8/km
		System.out.println("Your Auto Ride Fare from "+pickupPoint+" to "+destination+" is ₹"+rideFare );
		System.out.println();
	}
}
public class Rapido {

	public static void main(String[] args) {
		Ride ride1=new PrimeRide("Anand Nagar,A-Extension,Tripuri,Patiala","Chandigar,Airport",70.5);
		Ride ride2=new MiniRide("Adarsh colony,Ablowal Road,Patiala","Omax Mall,Patiala",7.5);
		Ride ride3=new MiniRide("Adarsh Colony","Thapar University,Main gate",2.0);

		
		ride1.calculateFare();
		ride2.calculateFare();
		ride3.calculateFare();
	}

}
