/*printing numbers from 1 to 10 ,but skipping multiples of 3 using the continue statement.*/

package com.loops.practise;

public class ContinueClassWork {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num[]= {1,2,3,4,5,6,7,8,9,10};
		
for(int i=0;i<num.length;i++)
{
	//System.out.println("Loop executing "+i+" Time.");
	if(num[i]%3==0)
	{
		continue;
	}

	System.out.println(num[i]);
}

	}

}
