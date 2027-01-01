//Calculate Simple Interest
import java.util.*;
public class SimpleInterest {
	public static int calculateSimpleInterest(int p,int r,int t)
	{
		int si=(p*r*t)/100;
		return si;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Principal/p is = Rs. ");
		int p=sc.nextInt();
		System.out.println("Enter the Rate/r is = ");
		int r=sc.nextInt();
		System.out.println(r + "%");
		System.out.println("Enter the Time/t is = ");
		int t=sc.nextInt();
		int SI=SimpleInterest.calculateSimpleInterest(p, r, t);
		System.out.println("The Simple Interest for given data is = "+SI);
		int totalAmount=SI+p;
		System.out.println("The Total amount is = "+totalAmount);
		

	}

}
