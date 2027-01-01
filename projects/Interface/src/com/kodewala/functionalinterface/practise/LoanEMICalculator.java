/*Interface:

double emi(double loanAmount, int months);

Simple formula:

EMI = loanAmount/months*/
package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface ILoanEMICalc
{
	double emi(double loanAmount, int months);
}
public class LoanEMICalculator {

	public static void main(String[] args) {
		ILoanEMICalc emical=(double loanAmount, int months) ->   loanAmount/months;
		System.out.println("EMI=₹"+emical.emi(18000, 8));
	}

}
