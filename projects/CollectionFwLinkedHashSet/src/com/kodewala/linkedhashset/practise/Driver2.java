/*Challenge 2

Insert null twice into LinkedHashSet. Print the collection and explain the output.
Ans-Allowed only one null,ignored the other than One null and ignored the 
-logically duplicate element  and maintain the insertion order.
Understand null handling and duplicate prevention.*/
package com.kodewala.linkedhashset.practise;

import java.util.LinkedHashSet;

public class Driver2 {

	public static void main(String[] args) {
		LinkedHashSet<String> set=new LinkedHashSet<>();
		set.add("Core Java");
		set.add("C language");
		set.add("C++");
		set.add("Python");
		set.add("HTML");
		set.add(null);
		set.add(null);
		set.add("Operating System");
		set.add("Core Java");
		
		System.out.println(" CSE Subject Names:-"+set);

	}

}
