/*🟠 Level 3: String Practice

Create

ArrayList<String> names = new ArrayList<>();

Store

Aman
Deepak
Shantanu
Rahul
Atul
Ankit

Practice:

Print names starting with "A".
Print names ending with "l".
Print names having length greater than 5.
Remove all names starting with "A" using Iterator.
Convert all names to uppercase while printing.
Count how many names contain the letter 'a' or 'A'.*/
package com.kodewala.collection.fw.iterator;
import java.util.*;
public class StringPractice {

	public static void main(String[] args) {
		ArrayList<String> names=new ArrayList<>();
		names.add("Aman");
		names.add("Deepak");
		names.add("Shantanu");
		names.add("Rahul");
		names.add("Atul");
		names.add("Ankit");
		//Print names starting with "A".
		Iterator<String> itr=names.iterator();
		
		while(itr.hasNext())
		{
			String name=itr.next();
			if(name.startsWith("A"))
			{
				System.out.println(name);
			}
			
			
		}
		
		
		//Print names ending with "l".
		Iterator<String> itr1=names.iterator();
		while(itr1.hasNext())
		{
			String name=itr1.next();
			if(name.endsWith("l"))
			{
				System.out.println(name);
			}
		}
		
		
		//Print names having length greater than 5.
		Iterator<String> itr2=names.iterator();
		while(itr2.hasNext())
		{
			String element=itr2.next();
			if(element.length()>5)
			{
				System.out.println(element);
			}
		}
		
		
		//Remove all names starting with "A" using Iterator.
         Iterator<String> itr3=names.iterator();
		
		while(itr3.hasNext())
		{
			String name=itr3.next();
			if(name.startsWith("A"))
			{
				itr3.remove();
			}
			
			
		}
		System.out.println("Names after removing starting with A:"+names);
		
		
		//Convert all names to uppercase while printing.
		Iterator<String> itr4=names.iterator();
		while(itr4.hasNext())
		{
			System.out.println(itr4.next().toUpperCase());
		}
		
		
		//Count how many names contain the letter 'a' or 'A'.*/
		Iterator<String> itr5 = names.iterator();
		int count=0;
		while(itr5.hasNext())
		{
			String element=itr5.next();
			if(element.toLowerCase().contains("a"))
			{
				count++;
			}
		}
		System.out.println("Count:"+count);
		
	}

}
