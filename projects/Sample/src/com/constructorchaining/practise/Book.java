/*Q2: Book Creation Counter

Create a class Book.

Requirements:

Use a static variable totalBooks.

Use SIB to print:

Library system initialized

Use IIB to increase totalBooks.

Constructor should accept book name and print:

Book created: <bookName>

In main():

Create 3 books

Print:

Total books created: X
 */
package com.constructorchaining.practise;

public class Book
{
	String bookName;
	static  int totalBooks;
	static 
	{
		System.out.println("Library system initialized.");

	}
	{
		totalBooks++;
	}
	Book(String _bookName)
	{
		this.bookName=_bookName;
		System.out.println("Book Created: "+bookName);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Book book1=new Book("Let us C.");
Book book2=new Book("8085 Microprocessor.");
Book book3=new Book("Operating System.");
System.out.println("Total Number of books = "+totalBooks);
	}

}
