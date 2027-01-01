package com.collectionfw.hashset.day1;
//Index=(Capacity-1) & hash;  & is Bitwise AND opeartor
import java.util.HashSet;

public class TestDriver {

	public static void main(String[] args) {
		/*HashSet<String> names =new HashSet<>();
		names.add("Aman");
		names.add("Gaytri");
		System.out.println(names);
		System.out.println("Aman".hashCode());
		System.out.println("Gaytri".hashCode());*/
		HashSet<Integer> set =new HashSet<>();
		set.add(55);
		set.add(555);
		set.add(2001);
		Integer x=55;
		Integer y=555;
		Integer z=2001;
		System.out.println(x.hashCode());
		System.out.println(y.hashCode());
		System.out.println(z.hashCode());
	}

}
