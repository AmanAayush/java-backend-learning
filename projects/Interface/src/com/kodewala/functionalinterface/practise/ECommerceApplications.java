/*
 E-Commerce Applications:-
 Discount Calculator

Interface:

double discount(double price);

Apply 15% discount.*/
package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface IDiscountCalculator
{
	double discount(double price);
}
public class ECommerceApplications {

	public static void main(String[] args) {
		IDiscountCalculator discountcal = price -> price- price*0.15;
		System.out.println("Final price after 15% discount is = ₹"+discountcal.discount(2250));
	}

}
