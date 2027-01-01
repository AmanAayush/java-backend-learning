/*🚀 Practice Question 1: Notification System (Backend Service)
💡 Use Case

A backend service handles different notification types.

class Notification {
    void send() {
        System.out.println("Sending notification...");
    }
}

class EmailNotification extends Notification {
    void sendEmail() {
        System.out.println("Sending Email...");
    }
}

class SMSNotification extends Notification {
    void sendSMS() {
        System.out.println("Sending SMS...");
    }
}
🎯 Task

You receive a Notification object from another module:

Notification n = getNotification(); // could be Email or SMS
👉 You need to:
Call sendEmail() if it's Email
Call sendSMS() if it's SMS
❌ Avoid ClassCastException

✅ What you should do

👉 Write logic to safely handle this situation.
*/
package com.classcastexception.kodewala;

class Notification {
    void send() {
        System.out.println("Sending notification...");
    }
}

class EmailNotification extends Notification {
	@Override
    void send() {
        System.out.println("Sending Email...");
    }
}

class SMSNotification extends Notification {
	@Override
    void send() {
        System.out.println("Sending SMS...");
    }
}

public class NotificationSystem {

	public static void main(String[] args) {
		
		Notification n = new EmailNotification();
		//EmailNotification en=(EmailNotification) n;
		
		n.send();
		
		//en.send();
		
		System.out.println();
		
		Notification notifi = new SMSNotification();
		//SMSNotification smsnotifi=(SMSNotification) notifi;
		notifi.send();
		
	}

}
