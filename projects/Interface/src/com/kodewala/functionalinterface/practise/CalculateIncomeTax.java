/*Calculate Income Tax

Interface:

double calculateTax(double income);

Requirement:

Tax = 20%*/
package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface TaxCalculator
{
	double calculateTax(double income);
}
public class CalculateIncomeTax 
{

	public static void main(String[] args)
	{
		TaxCalculator taxcal = income -> income*0.20;
		System.out.println("Tax based on 20% of income is :₹"+taxcal.calculateTax(1500000));

	}

}
