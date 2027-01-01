/*Create a train booking system where users can book a ticket using name,name+email,or
 -name+phone number using method overloading.*/
package com.oops.methodoverloading.polymorphism;

class BookTicket{
	
	void bookTicket(String name)
	{
		System.out.println("Ticket Booked for Mr."+name);
	}
	void bookTicket(String name,String email)
	{
		System.out.println("Ticket Booked for Mr."+name+",using Gmail:"+email);
	}
	void bookTicket(String name,long phoneNumber)
	{
		System.out.println("Ticket Booked for Mr."+name+", using Mobile Number:"+phoneNumber);
	}
}
public class IRCTC {

	public static void main(String[] args) {
		
BookTicket booking1=new BookTicket();
BookTicket booking2=new BookTicket();
BookTicket booking3=new BookTicket();
booking1.bookTicket("Aman Aayush");
System.out.println();
booking2.bookTicket("Pankaj","ggaytri50_be22@thapar.edu");
System.out.println();
booking3.bookTicket("Abhay Kishore Dwivedi",9507100351L);
	}

}
