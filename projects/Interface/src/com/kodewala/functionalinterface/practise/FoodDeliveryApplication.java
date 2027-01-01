/*19. Food Delivery Application

Interface:

double calculateTotal(double billAmount);

Requirements:

Add 5% packaging charge
Add 10% GST*/
package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface IFoodDeliveryApp
{
	double calculateTotal(double billAmount);
}
public class FoodDeliveryApplication {

	public static void main(String[] args) {
		IFoodDeliveryApp order = billAmount -> billAmount+billAmount*0.05+billAmount*0.1;
		System.out.println("Total Bill Amount:₹"+order.calculateTotal(225));
	}

}
