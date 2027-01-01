/*7. Railway Reservation System
Scenario

Passenger books a ticket.

Custom Exception
SeatNotAvailableException
Condition

No seats available.

Example
Available Seats = 0
Output
No Seats Available.*/
package com.kodewala.userdefined.exception;
class SeatNotAvailableException extends Exception
{
	String message;
	SeatNotAvailableException(String message)
	{
		super(message);
	}
}
public class RailwayReservationSystem {
int availSeat;
RailwayReservationSystem(int availSeat)
{
	this.availSeat=availSeat;
}
public void bookTicket() throws SeatNotAvailableException
{
	if(availSeat==0)
	{
		throw new SeatNotAvailableException("No Seats Available.");
	}
	
}
	public static void main(String[] args) {
		
		RailwayReservationSystem user1=new RailwayReservationSystem(0);
		try
		{
			user1.bookTicket();
		}
		catch(SeatNotAvailableException e)
		
		{
			System.err.println(e.getMessage());
		}
	}

}
