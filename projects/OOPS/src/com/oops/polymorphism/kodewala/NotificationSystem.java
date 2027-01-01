/*Design a Notification system where a parent class Notification has a send() method,overridden by EmailNotification
 - and SMSNotification, executing based on the actual object at runtime.*/
package com.oops.polymorphism.kodewala;
class Notification
{
	void send()
	{
	System.out.println("Genric Notification Generated...");	
	}
}
class EmailNotification extends Notification{
	@Override
	void send()
	{
		System.out.println("----Email Notification----");
		System.out.println("Dear Candidates,\r\n"
				+ "\r\n"
				+ "Thank you for your interest in the Graduate Engineer Trainee (GET) Profile through our campus drive at Thapar University. We are pleased to invite you to a virtual interview session.\r\n"
				+ "\r\n"
				+ "The interview will be conducted via Google Meet on 10.10.2025\r\n"
				+ "\r\n"
				+ "Please find your assigned slot below:\r\n"
				+ "\r\n"
				+ "Roll no.	    Name	        Time Slots	Date\r\n"
				+ "102119024	Kanishk Sangal	10:00 AM	10.10.2025\r\n"
				+ "102283018	Atul Shah Singh	10:30 AM	10.10.2025\r\n"
				+ "102115200	Advika Chahar	11:00 AM	10.10.2025\r\n"
				+ "102283049	Aman Aayush	    11:30 AM	10.10.2025\r\n"
				+ "102297019	Gaytri	        12:00 AM	10.10.2025\r\n"
				+ "102283051	Jugraj	        12:30 PM	10.10.2025\r\n"
				+ "Meeting Link: [https://meet.google.com/xyz-xhmv-jww  ]"
				+ "\nNote: We aim to respect everyone's time and keep our schedule running smoothly. To help us ensure an on-time start for your session, please try to join the Google Meet link approximately 5 minutes prior to your assigned time slot. This small window will allow us to admit you promptly and manage any quick technical checks.");
		
	}
}
class SMSNotification extends Notification{
	@Override
	void send()
	{
		System.out.println("----SMS Notification----");
		System.out.println("77 = 5GB atirikat data!"+
	"\nAirtel Thanks App se recharge karein aur unlock karein 5GB + 1GB bonus data, 7 din tak manya. "
	+ "i.airtel.in/RC77");
	}
}
public class NotificationSystem {

	public static void main(String[] args) {
		Notification email=new EmailNotification();
		Notification sms=new SMSNotification();
		sms.send();
		System.out.println();
		email.send();

	}

}
