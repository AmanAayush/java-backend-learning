package com.kodewala.collectionfw.treeset;

import java.util.Set;
import java.util.TreeSet;

public class BasicExample {

	public static void main(String[] args) {
		Set<String> treeset=new TreeSet<>();//String Class already implemented Comparable Inteface inside it's declaration.
		treeset.add("Patiala");
		treeset.add("Delhi");
		treeset.add("Noida");
		treeset.add("Gurugram");
		/*treeset.add(null);//Null are not allowed in TreeSet;
		 * -it gives java.lang.NullPointerException
		 */
		treeset.add("Pune");
		treeset.add("BLR");
		System.out.println(treeset);
		

	}

}
