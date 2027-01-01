/*Create a payment class with processPayment() method,overridden by UPIPayment and CCPay,executing
 * dynamically at runtime.*/
package com.oops.inheritance.methodoverriding.kodewala;
//import java.util.Scanner;

//Base class
class Payment {
 public void processPayment(double amount) {
     System.out.println("Processing payment...");
 }
}

//UPI Payment
class UPIPayment extends Payment {

 @Override
 public void processPayment(double amount) {
     System.out.println("---- UPI PAYMENT ----");
    System.out.println("₹"+amount+"Paid using PhonePe.");
 }
}

//Credit Card Payment
class CCPay extends Payment {

 @Override
 public void processPayment(double amount) {
     System.out.println("---- CARD PAYMENT ----");
     System.out.println("₹"+amount+"Paid using your SBI Credit Card.");
}
}
//Main class
public class CashlessPaymentSystem 
{
	
 public static void main(String[] args) 
 {
Payment payment=new UPIPayment();
Payment payment1=new CCPay();
payment.processPayment(15000);
System.out.println();
payment1.processPayment(45000);
 }
}
