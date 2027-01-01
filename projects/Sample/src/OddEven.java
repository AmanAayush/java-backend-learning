//Check Even or Odd
import java.util.*;
public class OddEven {
	public static void checkOddEven(int num) {
		if(num%2==0) {
			System.out.println("Given number is EVEN.");
		}
		else {
			System.out.println("Given number is ODD.");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter a number: ");
		int num=sc.nextInt();
		OddEven.checkOddEven(num);
		

	}

}
