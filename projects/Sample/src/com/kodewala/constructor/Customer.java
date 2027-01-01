/*Create a Bank class with constructor that initializes the Bank name.create a customer class that 
 * -inherits from Bank class and uses super() to pass the Bank name while adding customer details .*/
package com.kodewala.constructor;

class Bank
{
	String bankName;
	 public Bank(String bankName)
	{
		this.bankName=bankName;
	}
}
public class Customer extends Bank {
	
	String customerName;
	private int accountNumber;
	String ifscCode;
	String branch;
	
	Customer(String customerName, int accountNumber,String ifscCode,String branch)
	{
		super("Uttar Bihar Gramin Bank");
		this.customerName=customerName;
		this.accountNumber=accountNumber;
		this.ifscCode=ifscCode;
		this.branch=branch;
	}
	public void display()
	    {
	        System.out.println("Bank Name: " + bankName);
	        System.out.println("Customer Name: Mr. " +customerName);
	        System.out.println("Account No: " + accountNumber);
	        System.out.println("IFSC: " + ifscCode);
	        System.out.println("Branch: "+branch);
	        System.out.println();
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Customer cust1=new Customer("Aman Aayush",102283049,"UBGB06256224397","Dumariya Estate");
Customer cust2=new Customer("Jitendra Kishore Dwivedi",102283022,"UBGB06256224397","Dumariya Estate");

cust1.display();

cust2.display();

	}

}
