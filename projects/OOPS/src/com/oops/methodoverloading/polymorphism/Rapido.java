/*🔥 Question 3: Ride Fare Calculator 🚕 (Advanced)
💡 Requirement

Create a RideService class:

Overload calculateFare():

Only distance
distance + rideType (Mini/Prime)
distance + rideType + couponCode
🎯 Challenge

👉 Add logic:

Mini = ₹10/km
Prime = ₹20/km
Coupon → flat ₹50 off
If distance > 20km → apply extra 10% discount
⚡ Important Tip (Game Changer)

👉 Try this pattern:

calculateFare(distance, "Mini", null);

👉 This will slowly push you toward better design thinking*/
package com.oops.methodoverloading.polymorphism;
class RideService
{
	
	void calculateFare(double distance)
	{
		calculateFare(distance, "Mini", null);
	}
	void calculateFare(double distance,String rideType)
	{
		calculateFare(distance,rideType , null);
	}
	 void calculateFare(double distance,String rideType,String couponCode)
	 {
		 double rate;
		 if(rideType.equalsIgnoreCase("Mini"))
		 {
			 rate=10;
		 }
		 else if(rideType.equalsIgnoreCase("Prime"))
		 {
			 rate=20;
		 }
		 else
		 {
			 System.out.println("Ivalid Ride Type.");
			 return;
		 }
		 double fare=distance*rate;
		 if(distance>20)
		 {
			 fare=fare-(fare*0.10);
		 }
		 if (couponCode!=null)
		 {
			 fare=fare-50;
		 }
		 System.out.println("Ride Type: "+ rideType);
		 System.out.println("Distance : "+distance+" km");
		 System.out.println("Final fare: ₹" +fare);
		 System.out.println();
	 }
}
public class Rapido {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RideService ride =new RideService();
		ride.calculateFare(25);
	}

}
