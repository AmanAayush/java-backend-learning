
public class Addition {
	
	public static int addTwoNumbers(int a,int b)
	{
		System.out.println("\n-----addTwoNumbers() METHOD Starts------");
		int total;
		total=a+b;
		System.out.println("-----addTwoNumbers() METHOD Ends-----");
		return total;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("-----main() METHOD Starts-----");
int totalSum=Addition.addTwoNumbers(100,100);
System.out.println("Sum of two numbers 'a' and 'b' is :"+totalSum);
System.out.println("\n-----main() METHOD Ends-----");
	}

}
