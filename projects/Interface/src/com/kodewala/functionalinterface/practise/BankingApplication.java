/*
 Interest Calculator

Interface:

double calculateInterest(double amount);

Interest Rate = 7%

Example:

Amount = 100000
Interest = 7000 
  */
package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface InterestCalc
{
	double calculateInterest(double amount);
}
public class BankingApplication {

	public static void main(String[] args) {
		InterestCalc interestcal =amount -> (amount * 7 )/100;
		System.out.println("Interest is:₹"+interestcal.calculateInterest(2600000));
		

	}

}
