/*8. Library Management System
Scenario

Student issues a book.

Custom Exception
BookNotAvailableException
Condition

Book already issued by another student.

Output
Book Not Available.*/
package com.kodewala.userdefined.exception;
class BookNotAvailableException extends Exception
{
	String message;
	BookNotAvailableException(String message)
	{
		super(message);
	}
}
public class LibraryManagementSystem {
	
	String bookName;
	boolean bookStatus;
	LibraryManagementSystem(String bookName,boolean bookStatus)
	{
		this.bookName=bookName;
		this.bookStatus=bookStatus;
	}
public void bookIssue() throws BookNotAvailableException
{
	if(bookStatus==true)
	{
		throw new BookNotAvailableException("Book Not Available.");
	}
	else {
		System.out.println("Book Issued Successfully.");
	}
}
	public static void main(String[] args) {
		LibraryManagementSystem student1=new LibraryManagementSystem("Let Us C",true);
		LibraryManagementSystem student2=new LibraryManagementSystem("Core JAVA an Integrated Approach",false);
	try
	{
		student1.bookIssue();
	}
	catch (BookNotAvailableException e) {
		System.err.println(e.getMessage());
	}
	try
	{
		student2.bookIssue();
	}
	catch (BookNotAvailableException e) {
		System.err.println(e.getMessage());
	}
	
	
	}

}
