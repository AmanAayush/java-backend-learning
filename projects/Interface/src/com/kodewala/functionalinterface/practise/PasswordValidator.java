/*16. Password Validator

Interface:

boolean validate(String password);

Condition:

Length >= 8*/
package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface PasswordValid
{
	boolean validate(String password);
}
public class PasswordValidator {

	public static void main(String[] args) {
		PasswordValid validation = password -> 
		{
			if(password.length()>=8)
			{
				return true;
			}
			else
			{
				return false;
			}
		};
		System.out.println("Password Status: "+validation.validate("Ama@Aay0302"));

	}

}
