package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface IMax
{
	int findMax(int a, int b);
}
public class MaximumNumber {

	public static void main(String[] args) {
		IMax max=(a,b) ->
		{
			if(a>b)
			{
				return a;
			}
			else
			{
				return b;
			}
			
			
		};
		System.out.println("Maximum is : "+max.findMax(99, 298));
	}

}
