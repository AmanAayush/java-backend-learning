/*🔹 3. Notification Service (Very Important 🔥)
Parent class: Notification
Method: sendNotification()

Child classes:

EmailNotification
SMSNotification
PushNotification

👉 Override method to simulate different delivery mechanisms

💡 Used in real apps like Amazon, Swiggy, etc.*/
package com.oops.inheritance.methodoverriding.kodewala;
class Notification
{
	public void sendNotification()

{
	System.out.println("Order Has Been Placed.");	
}
}



class EmailNotification extends Notification
{
	
	@Override
	public void sendNotification()

	{
		String name="Aman Aayush";
		String orderNumber="OD435979854164077100";
		String status="Placed";
		String companyName= "Flipkart";
		
		StringBuilder sb=new StringBuilder("Dear ");	
		sb.append(name);
		sb.append(",");
		sb.append("\n");
		sb.append("Your order(");
		sb.append(orderNumber);
		sb.append(")has been successfully placed and current status is:");
		sb.append(status);
		sb.append(".");
		sb.append("\n");
		sb.append("Regards,");
		sb.append("\n");
		sb.append(companyName);
		System.out.println(sb);
		
	}
}

class SMSNotification extends Notification
{   
	@Override
	public void sendNotification()

	{
		String shipmentNo="FMPC5565848973";
		String deliveryExecutiveNo="08048317777";
		int pin=106;
		System.out.println("\n𝖤𝗄𝖺𝗋𝗍 𝖴𝗉𝖽𝖺𝗍𝖾: 𝖶𝖾 𝗍𝗋𝗂𝖾𝖽 𝗋𝖾𝖺𝖼𝗁𝗂𝗇𝗀 𝗒𝗈𝗎 𝖿𝗈𝗋 𝗌𝗁𝗂𝗉𝗆𝖾𝗇𝗍 "+shipmentNo+"."+
		                   "𝖯𝗅𝖾𝖺𝗌𝖾 𝖼𝖺𝗅𝗅 𝖽𝖾𝗅𝗂𝗏𝖾𝗋𝗒 𝖾𝗑𝖾𝖼𝗎𝗍𝗂𝗏𝖾 𝗍𝗈𝖽𝖺𝗒 𝗈𝗇 "+deliveryExecutiveNo+", PIN "+pin+".");
		
		
	}
}


class PushNotification extends Notification
{   
	@Override
	public void sendNotification()

	{
		System.out.println();
		System.out.println("Your order has been shipped 🚚.");	
	}
}



public class NotificationService {

	public static void main(String[] args) {
		Notification user1 = new EmailNotification();
		Notification user2 = new SMSNotification();
		Notification user3 = new PushNotification();

		user1.sendNotification();
		user2.sendNotification();
		user3.sendNotification();

	}

}
