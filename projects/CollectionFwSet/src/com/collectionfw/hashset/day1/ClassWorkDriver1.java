package com.collectionfw.hashset.day1;

import java.util.HashSet;
import java.util.Iterator;

public class ClassWorkDriver1 {

	public static void main(String[] args) {
		HashSet<String> set=new HashSet<>();
		set.add("PTA");
		set.add("Rohtak");
		set.add("Kurukshetra");
		set.add("Nabha");
		set.add("Rajpura");
		set.add("CH");
		
		set.add("Barnala");
		set.add("Fazilka");
		set.add("Amritsar");
		
		set.add("Firozpur");
		set.add("Delhi");
		set.add("Gurugram");
		set.add("GKP");
		//System.out.println("NABHA hashCode:"+"Nabha".hashCode());
		//System.out.println("RAJPURA hashCode:"+"Rajpura".hashCode());
		//System.out.println("BARNALA hashCode:"+"Barnala".hashCode());
		System.out.println(set);
		Iterator<String> itr =set.iterator();
		int count=0;
		while(itr.hasNext())
		{
			itr.next();
			count++;
		}
		System.out.println(count);

	}

}
