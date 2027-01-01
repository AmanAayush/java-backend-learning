/*Write a program that accepts command-line arguments and 
-prints the order information like item name , order id etc..
Run the program in Eclipse.*/
public class OrderInfo {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		String itemName=args[0];
		String orderID=args[1];
		int orderQuantity=Integer.parseInt(args[2]);
		int itemPrice=Integer.parseInt(args[3]);
		String customerName=args[4];
		String address=args[5];
		long contactNo=Long.parseLong(args[6]);
		System.out.println("Item Name: "+itemName+
				           ",\nOrder ID: "+orderID+
				           ",\nQuantity: "+orderQuantity+
				           ",\nTotal Price:Rs. "+itemPrice+
				           ",\nCustomer Name: "+customerName+
				           ",\nDelivery Address: "+address+
				           ",\nContact Details: "+contactNo);

	}

}
