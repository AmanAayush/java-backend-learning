/*🚀 Practice Question 2: E-Commerce Order Processing
💡 Use Case

Different order types in an e-commerce system.

class Order {}

class OnlineOrder extends Order {
    void processOnlinePayment() {
        System.out.println("Processing online payment...");
    }
}

class CashOnDelivery extends Order {
    void processCOD() {
        System.out.println("Processing COD...");
    }
}
🎯 Task

You get:

Order order = fetchOrder(); // runtime decides type
👉 Requirement:
If OnlineOrder → process online payment
If COD → process COD
❌ Avoid crash
🔥 Challenge Twist

👉 You are NOT allowed to:

Assume type
Do blind casting*/
package com.classcastexception.kodewala;

class Order {
	void process() {
        System.out.println("Processing payment...");
    }
}

class OnlineOrder extends Order {
	@Override
    void process() {
        System.out.println("Processing online payment...");
    }
}

class CashOnDelivery extends Order {
	@Override
    void process() {
        System.out.println("Processing COD...");
    }
}
    
public class ECommerceOrderProcessing {
	
	static Order fetchOrder()
    {
    	return new OnlineOrder();
    }

	public static void main(String[] args) {
		Order order = fetchOrder();
		order.process();

	}

}
