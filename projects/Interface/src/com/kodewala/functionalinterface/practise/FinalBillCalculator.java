/*14. Final Bill Calculator

Interface:

double finalBill(double amount);

Apply GST 18%.*/
package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface FilaBillCalCulator
{
	double finalBill(double amount);
}
public class FinalBillCalculator {

	public static void main(String[] args) {
		FilaBillCalCulator bill = amount -> amount + amount*0.18;//GST 18%
		System.out.println("Final bill = ₹"+bill.finalBill(2800));
	}

}
