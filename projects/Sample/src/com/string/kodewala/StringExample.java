package com.string.kodewala;

public class StringExample {

	public static void main(String[] args) {
	/*There are two ways in which we can create String Object:-
	 * i)using String Literal method.
	 * ii)using New Keyword.*/	
String name="Aman Aayush";//String object creation using String literal method.


String academy=new String("Kodewala Academy.");//String object creation using new keyword.

System.out.println(name+" is doing Java Back-End Course in "+academy);
System.out.println(name==academy);
System.out.println(name.equals(academy));
	}

}
