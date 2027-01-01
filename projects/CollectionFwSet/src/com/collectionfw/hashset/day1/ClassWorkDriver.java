
package com.collectionfw.hashset.day1;
import java.util.*;

public class ClassWorkDriver {

	public static void main(String[] args) {
		HashSet<String> set=new HashSet<>();
		
		set.add("BLR");
		set.add("Chandigarh");
		set.add("Delhi");
		set.add("Gurugram");
		set.add("Noida");
		set.add("Pune");
		set.add("Mumbai");
		set.add("GKP");
		set.add("Ramnagar");
		set.add("Kolkata");
		set.add("Indore");
		set.add("Hyderabad");
		set.add("Lucknow");
		set.add("Chennai");
		
		Iterator<String> itr= set.iterator();
		System.out.println("Elements inside HashSet are:-");
		int count=0;
		while(itr.hasNext())
		{
			String city=itr.next();
			System.out.println(city);
			count++;
			if(city.equals("Chennai"))
			{
			itr.remove();
			count--;
			}
		}
		System.out.println("Number of elements are:-"+count);
		System.out.println(set.contains("Chennai"));

}
}