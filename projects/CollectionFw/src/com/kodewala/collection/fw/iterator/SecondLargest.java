/*Q2. Find the Second Largest Element

Example

10 40 60 20 30

Output

Second Largest = 40

⭐ Very common interview question.*/
package com.kodewala.collection.fw.iterator;
import java.util.*;

public class SecondLargest {

	public static void main(String[] args) {
	ArrayList<Integer> nums=new ArrayList<>();
	nums.add(10);
	nums.add(40);
	nums.add(60);
	nums.add(20);
	nums.add(30);
	
	Iterator<Integer> itr=nums.iterator();
	int largest=itr.next();
	int secondLargest=Integer.MIN_VALUE;
	while(itr.hasNext())
	{
		int element=itr.next();
		
		if(element>largest)
		{
			secondLargest=largest;
			largest=element;
		}
		else if(element > secondLargest)
		{
			secondLargest=element;
		}
		
				
	}
	System.out.println("Largest element:"+largest);
	System.out.println("\nSecond largest element:"+secondLargest);

	}

}
//Aman Aayush