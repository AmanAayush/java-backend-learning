/*WAP to count the number of char in given String.
 * it can perform using 2 ways:-
 * i)using length()// which also consider spaces.
 * ii)using loop //where we can ignore spaces by Proper use of charAt().*/

package com.string.kodewala;

public class CountChar {

	public static void main(String[] args) {
		
		/*String str="I am from Bangalore India";
		int count=str.length();//using length();
		System.out.println(count);*/
		
		//Using loop.
		int count=0;
		String str="I am from Bangalore India";
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch != ' ' )
			{
				count++;	
			}
			
			
		}
		System.out.println("Given String : "+str);
		System.out.println("Number of characters (excluding spaces): "+count);
		
	}

}
