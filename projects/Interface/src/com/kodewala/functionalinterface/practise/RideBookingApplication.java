/*20. Ride Booking Application

Interface:

double calculateFare(double distance);

Requirement:

₹15 per km

Example:

Distance = 10 km
Fare = ₹150*/
package com.kodewala.functionalinterface.practise;

@FunctionalInterface
interface IRideBookingApp
{
	double calculateFare(double distance);

}
public class RideBookingApplication {

	public static void main(String[] args) {
		IRideBookingApp ride = distance -> distance*15;
		
		System.out.println("Total fare: ₹"+ride.calculateFare(24.67));

	}

}
