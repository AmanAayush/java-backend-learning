package com.collectionfw.list.arraylist.revision.kodewala;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class FrequencyNumber {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(4);
		list.add(14);
		list.add(4);
		list.add(44);
		list.add(40);
		list.add(14);
		list.add(4);
		for(int i=0;i<list.size();i++)
			
			
		{
			int count=1;
			for(int j=i+1;j<list.size();j++)
			{
				if(list.get(i).equals(list.get(j)))
				{
					list.remove(j);
					count++;
					j--;
				}
			}
			System.out.println(list.get(i)+"------> "+ count + "times.");
		}

	}

}
