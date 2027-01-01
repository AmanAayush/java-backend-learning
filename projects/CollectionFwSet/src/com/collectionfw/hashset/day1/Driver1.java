/*Create HashSet with capacity 16(default) and add 12 element and observe the size/capacity 
 using debugger.Then add 13th element once again observe.*/
package com.collectionfw.hashset.day1;

import java.util.HashSet;

public class Driver1 {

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
		//set.add("Lucknow");
		//set.add("Chennai");
		System.out.println(set);

	}

}
