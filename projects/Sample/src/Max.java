//Find Maximum of Two Numbers.
import java.util.*;

public class Max {
	public static int findMaxTwoNumbers(int num1 , int num2 )
	{
		if(num1>num2)
			
		{
			System.out.println("MAXIMUN number is Num 1.");
			return num1;
		}
		else if(num2 > num1)
		{
			System.out.println("MAXIMUM number is NUM 2.");
			return num2;
		}
		else 
		{
			System.out.println("Both Numbers are Equal.");
			return num1;
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter the First Number : ");
		int num1 =sc.nextInt();
		System.out.println("Please enter the Second Number : ");
		int num2= sc.nextInt();
		int maxValue=Max.findMaxTwoNumbers(num1,num2);
		System.out.println("Maximum Number is : "+maxValue);
	}

}
