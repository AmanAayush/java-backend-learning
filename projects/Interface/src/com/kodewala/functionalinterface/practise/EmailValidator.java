/*17. Email Validator

Interface:

boolean validate(String email);

Condition:

Email contains:

@

and

.com*/
package com.kodewala.functionalinterface.practise;
interface EmailValidation
{
	boolean validate(String email);
}
public class EmailValidator {

	public static void main(String[] args) {
		EmailValidation validation = email ->
		{
			if(email.contains("@") && email.contains(".com"))
			{
				return true;
			}
			else
			{
				return false;
			}
			
		};
		System.out.println("Email id Validation Status: "+validation.validate("aayushaman424@gmail.com"));

	}

}
