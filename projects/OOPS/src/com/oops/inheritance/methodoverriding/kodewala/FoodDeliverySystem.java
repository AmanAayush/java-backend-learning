/*🔹 6. Food Delivery System 🍔
Parent class: Order
Method: calculateDeliveryTime()

Child classes:

NormalOrder
ExpressOrder

👉 Override method with different delivery logic*/
package com.oops.inheritance.methodoverriding.kodewala;

class Order
{
	double prepTime;
	double distance;
	double speed;
	boolean isTraffic;
	double delayTimeDueToTrafficCondition;
	Order(double prepTime,
	double distance,double speed,
	boolean isTraffic,double delayTimeDueToTrafficCondition)
	{
		
		this.prepTime=prepTime;
		this.distance=distance;
		this.speed=speed;
		
		this.isTraffic=isTraffic;
		this.delayTimeDueToTrafficCondition=delayTimeDueToTrafficCondition;
	}
	public void calculateDeliveryTime()
	{
		System.out.println("Your Order will be delivered within given condition.");
	}

}





class NormalOrder extends Order
{
	
	NormalOrder(double prepTime,
			double distance,double speed,
			boolean isTraffic,double delayTimeDueToTrafficCondition)
	{
		super(prepTime,distance,speed,isTraffic,delayTimeDueToTrafficCondition);
		
	}
	public void calculateDeliveryTime()
	{
		double travelTime=distance/speed;
		if(isTraffic==false)
		{
			double totalTime=prepTime+travelTime;
			System.out.println("Your Delivery Partner is on the Way!!Your order Will be delivered within "+totalTime+" minutes.");
		}
		else {
			double totalTime=prepTime+travelTime+delayTimeDueToTrafficCondition;
			System.out.println("Your Delivery Partner is on the Way!!SORRY Your order is delayed due to Traffic.Your order will be delivered within "
					+totalTime+" minutes.");
		}
		System.out.println();
	}
}

class ExpressOrder extends Order
{
	//km/hr
	ExpressOrder(double prepTime,
			double distance,double speed,
			boolean isTraffic,double delayTimeDueToTrafficCondition)
	{
		super(prepTime,distance,speed,isTraffic,delayTimeDueToTrafficCondition);
		
	}
	public void calculateDeliveryTime()
	{   double expressAvgSpeed=25;
		double travelTime=distance/expressAvgSpeed;
		if(isTraffic==false)
		{
			double totalTime=prepTime+travelTime;
			System.out.println("Your Delivery Partner is on the Way!!Your order Will be delivered within "+totalTime+" minutes.");
		}
		else
		{
			double totalTime=prepTime+travelTime+delayTimeDueToTrafficCondition;
			System.out.println("Your Delivery Partner is on the Way!!SORRY Your order is delayed due to heavy Traffic but it takes less time than Normal Order.Your order will be delivered within "
					+totalTime+" minutes.");
		}
		System.out.println();
	}
}

public class FoodDeliverySystem {

	public static void main(String[] args) {
		Order order1=new NormalOrder(20,10,16,true,10);
		Order order2=new NormalOrder(25,6.5,17,false,0);
		Order order3=new ExpressOrder(25,12.8,0,true,7);
		
order1.calculateDeliveryTime();
order2.calculateDeliveryTime();
order3.calculateDeliveryTime();
	}

}
