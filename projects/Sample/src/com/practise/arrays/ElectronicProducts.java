/*Creating ,initializing and printing electronic product items using arrays.*/
package com.practise.arrays;

public class ElectronicProducts {
	
	public static void main(String[] args) {
		
		String electronicItems[];//Creating an array.
		
		electronicItems=new String[10];//Array Declarataion 
		
		electronicItems[0]="Fan";
		
		electronicItems[1]="Television";
		electronicItems[2]="Syska LED Bulb";
		electronicItems[3]="Refrigerator";
		electronicItems[4]="AC";
		electronicItems[5]="Geyser";
		electronicItems[6]="LED Mercury";
		electronicItems[7]="Mixer Grinder";
		electronicItems[8]="Juicer";
		electronicItems[9]="Cooler";
		for(int i=0;i<electronicItems.length;i++)
		{
			System.out.println("Electronic items are at ["+ i +"] : "+electronicItems[i]);
		}
		
		
	}

}
