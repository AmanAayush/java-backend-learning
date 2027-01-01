/*Challenge 4 — TreeSet navigation

Create a TreeSet of Integer:
TreeSet<Integer> numbers = new TreeSet<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);
numbers.add(40);
numbers.add(50);


Practise:
- first()
- last()
- higher(20)
- lower(30)
- ceiling(25)
- floor(25)
- pollFirst()
- pollLast()*/
package com.kodewala.collectionfw.treeset;
import java.util.*;
public class TreeSetNavigation 
{

	

	public static void main(String[] args) {
		TreeSet<Integer> numbers = new TreeSet<>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);

		System.out.println(numbers);
		System.out.println(numbers.first());
		System.out.println(numbers.last());
		System.out.println(numbers.higher(20));
		System.out.println(numbers.lower(30));
		System.out.println(numbers.ceiling(25));
		System.out.println(numbers.floor(25));
		System.out.println(numbers.pollFirst());
		System.out.println(numbers.pollLast());
		
	}

	
	

}
