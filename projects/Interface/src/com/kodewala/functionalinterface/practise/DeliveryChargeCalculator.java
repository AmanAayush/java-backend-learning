/*Interface:

double deliveryCharge(double amount);

Rules:

Amount > 1000 → Free Delivery
Otherwise ₹100*/
package com.kodewala.functionalinterface.practise;

@FunctionalInterface
interface DeliveryCharge
{
	double deliveryCharge(double amount);
}
public class DeliveryChargeCalculator {

	public static void main(String[] args) {
		DeliveryCharge charge = amount -> 
		{
			if(amount>1000)
			{
				System.out.println("Free Delivery.");
				return 0;
			}
			else 
			{
				System.out.println("₹100/- Delivery charges.");
				return 100;
			}
			
		};
		System.out.println("Delivery Charge = ₹"+charge.deliveryCharge(1255));
	}

}
