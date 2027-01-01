/*
 * Design a class LibrarySystem where: 
 * Requirements: Use SIB to load library configuration. 
 * Use IIB to increment the number of books created. 
 * Use constructor to assign book name.*/

package com.constructorchaining.practise;

public class LibrarySystem {
	String name;
	static int booksCreated;

	static 
	{
		System.out.println("Libray Configuration Loading.....");
	}
	{
		booksCreated++;
	}
	LibrarySystem(String _name)
	{
		this.name=_name;
		System.out.println("Book Created: " +name);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LibrarySystem book1=new LibrarySystem("Let us C.");
		LibrarySystem book2=new LibrarySystem("Java.");
		System.out.println("Total Books: "+booksCreated);
		
	}

}
