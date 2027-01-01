/*5. Online Exam Portal
Scenario

Student logs in for an exam.

Custom Exception
ExamAlreadyStartedException
Condition

Login attempted after exam start time.

Output
Exam Already Started.*/
package com.kodewala.userdefined.exception;
class ExamAlreadyStartedException extends Exception
{
	ExamAlreadyStartedException(String message)
	{
		super(message);
	}
}
public class OnlineExamPortal {

	boolean examStatus;
	OnlineExamPortal(boolean examStatus)
	{
		this.examStatus=examStatus;
	}
	public void login() throws ExamAlreadyStartedException
	{
		if(examStatus==true)
		{
			throw new ExamAlreadyStartedException("Exam Already Started.");
		}
		else
		{
			System.out.println("Filled out your details.");
		}
	}
	
	public static void main(String[] args) 
	{
		OnlineExamPortal student1=new OnlineExamPortal(true);
		try
		{
			student1.login();
		}
		catch (ExamAlreadyStartedException e) {
			System.err.println(e.getMessage());
		}

	}

}
