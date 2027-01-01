//Find maximun of Three Numbers.
import java.util.*;
public class MaxThreeNumbers {
	public static int findMaxThreeNumbers(int num1,int num2,int num3)
	{
		if((num1>num2)&&(num1>num3))
		{
			return num1;
		}
		else if((num2>num1)&&(num2>num3))
		{
			return num2;
		}
		else if((num3>num1)&&(num3>num2))
		{
			return num3;
		}
		else
		{
			return num1;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter yor first Number :  ");
		int num1=sc.nextInt();
		System.out.print("Enter yor Second Number :  ");
		int num2=sc.nextInt();
		System.out.print("Enter yor Third Number :  ");
		int num3=sc.nextInt();
		int maxNumber=MaxThreeNumbers.findMaxThreeNumbers(num1,num2,num3);
		System.out.println("The maximum number among THREE Numbers is =  "+maxNumber);

	}

}
