/*Calculate Overtime Pay

Interface:

double overtime(int hours);

Requirement:

₹500 per extra hour

Example:

Hours = 4
Pay = 2000*/
package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface OvertimePayCal
{
	double overtime(int hours);	
}
public class CalculateOverTimePay {

	public static void main(String[] args) {
		OvertimePayCal calc=hours-> hours*500;
		System.out.println("Pay for extra hours is:₹"+calc.overtime(6) );
		
	}

}
