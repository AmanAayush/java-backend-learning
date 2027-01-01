package com.kodewala.userdefined.exception;
class UserAlreadyExists extends Exception
{
	
	UserAlreadyExists(String message)
	{
		super(message);
	}
	
}
public class UserDefinedExceptionExample {

	public static void main(String[] args) {
		try
		{
			String user="Kodewala";
			if(user.equals("Kodewala"))
				
			{
				throw new UserAlreadyExists("User Already Exists In the System.");
			}
			
		}
		catch (UserAlreadyExists  e) 
		{
			System.err.println(e.getMessage());
		}

	}

}
