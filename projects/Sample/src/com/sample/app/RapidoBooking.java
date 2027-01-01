/* WAP to create Rapido Booking class and create an object.
 * Fields/Atttributes
 * - Source
 * - Destination
 * - Fare
 * - Booking type
 * You should be able to create two types of objects.
 * 1.Object with Source,Destination,fare.
 * 2.Source and Booking Type.*/

package com.sample.app;

public class RapidoBooking {
	String source;
	String destination;
	double fare;
	String bookingType;
	RapidoBooking(String _source,String _destination,double _fare)
	{
		source=_source;
		destination=_destination;
		fare=_fare;
	}
	RapidoBooking(String _source,String _bookingType)
	{
	source=_source;
	bookingType=_bookingType;
	}
	

	public static void main(String[] args) {
		RapidoBooking customer1=new RapidoBooking("Cental Silk Board","R.V.Road",180.00);
		System.out.println("Source:-"+customer1.source);
		System.out.println("Destination:-"+customer1.destination);
		System.out.println("Total Fare:-Rs."+customer1.fare);
		
		RapidoBooking customer2=new RapidoBooking("Cental Silk Board","Corporate");
		System.out.println("\nSource:-"+customer2.source);
		System.out.println("Booking Type:-"+customer2.bookingType);
		
		
	}

}
