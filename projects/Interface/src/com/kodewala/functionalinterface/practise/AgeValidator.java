/*Level 5: Validation Tasks (Very Common in Industry)
15. Age Validator

Interface:

boolean validate(int age);

Condition:

age >= 18*/
package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface AgeValidate
{
	boolean validate(int age);
}
public class AgeValidator {

	public static void main(String[] args) {
		AgeValidate validation = age -> 
		{
			if(age >= 18)
			{
				System.out.println("Valid Age.");
				return true;
			}
			
			else
			{
				System.out.println("You are not 18+");
				return false;
			}
				
		};
		
System.out.println("Age Validation Result: "+validation.validate(25));
}
}
