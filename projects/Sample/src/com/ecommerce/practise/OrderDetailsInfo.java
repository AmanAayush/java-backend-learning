package com.ecommerce.practise;

public class OrderDetailsInfo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("----Order Details of Customer 1----");
		OrderDetails customer1 = new OrderDetails("Order # 406-9178807-8475569","Aman-CUST101","Aman Aayush","iphone 16 Pro",1,75000.00,"Delivered.");
		System.out.println("Order ID: "+customer1.orderID);
		System.out.println("Customer ID: "+customer1.customerID);
		System.out.println("Customer Name: "+customer1.customerName);
		System.out.println("Product Name: "+customer1.productName);
		System.out.println("Quantity: "+customer1.quantity);
		System.out.println("Price:Rs."+customer1.price);
		System.out.println("Order Status: "+customer1.orderStatus);
		
		System.out.println("\n----Order Details of Customer 2----");
		OrderDetails customer2 = new OrderDetails("Order # 406-9178807-9939786","HP-CUST1989","Hemant Prakash","Seiko Analog Wrist Watch",1,55000,"Shipped to Pune.");
		System.out.println("Order ID: "+customer2.orderID);
		System.out.println("Customer ID: "+customer2.customerID);
		System.out.println("Customer Name: "+customer2.customerName);
		System.out.println("Product Name: "+customer2.productName);
		System.out.println("Quantity: "+customer2.quantity);
		System.out.println("Price:Rs."+customer2.price);
		System.out.println("Order Status: "+customer2.orderStatus);
		
		System.out.println("\n----Order Details of Customer 3----");
		OrderDetails customer3 = new OrderDetails("Order # 406-9178807-9470029","Kodewala-CUST004","Kodewala Academy","Core Java Books",126,50400,"Order Placed.");
		System.out.println("Order ID: "+customer3.orderID);
		System.out.println("Customer ID: "+customer3.customerID);
		System.out.println("Customer Name: "+customer3.customerName);
		System.out.println("Product Name: "+customer3.productName);
		System.out.println("Quantity: "+customer3.quantity);
		System.out.println("Price:Rs."+customer3.price);
		System.out.println("Order Status: "+customer3.orderStatus);
		
		System.out.println("\n----Order Details of Customer 4----");
		OrderDetails customer4 = new OrderDetails("Order # 406-9178807-8900236","Abhay-CUST102","Abhay Kishore Dwivedi","Men's Woodland Woolen Jacket ",1,5067,"Delivered.");
		System.out.println("Order ID: "+customer4.orderID);
		System.out.println("Customer ID: "+customer4.customerID);
		System.out.println("Customer Name: "+customer4.customerName);
		System.out.println("Product Name: "+customer4.productName);
		System.out.println("Quantity: "+customer4.quantity);
		System.out.println("Price:Rs."+customer4.price);
		System.out.println("Order Status: "+customer4.orderStatus);
		
		System.out.println("\n----Order Details of Customer 5----");
		OrderDetails customer5 = new OrderDetails("Order # 406-9178807-2243970","manya@sahu-CUST100","Manya Sahu","Vanarasi Saree",4,35000,"Order Placed.");
		System.out.println("Order ID: "+customer5.orderID);
		System.out.println("Customer ID: "+customer5.customerID);
		System.out.println("Customer Name: "+customer5.customerName);
		System.out.println("Product Name: "+customer5.productName);
		System.out.println("Quantity: "+customer5.quantity);
		System.out.println("Price:Rs."+customer5.price);
		System.out.println("Order Status: "+customer5.orderStatus);
		
		System.out.println("\n----Order Details of Customer 6----");
		OrderDetails customer6 = new OrderDetails("Order # 406-9178807-2365987","Baby-CUST099","Arpana Dwivedi","Water Purifier",1,2600,"Delivered.");
		System.out.println("Order ID: "+customer6.orderID);
		System.out.println("Customer ID: "+customer6.customerID);
		System.out.println("Customer Name: "+customer6.customerName);
		System.out.println("Product Name: "+customer6.productName);
		System.out.println("Quantity: "+customer6.quantity);
		System.out.println("Price:Rs."+customer6.price);
		System.out.println("Order Status: "+customer6.orderStatus);
		
		System.out.println("\n----Order Details of Customer 7----");
		OrderDetails customer7 = new OrderDetails("Order # 406-9178807-5236987","Hari-CUST085","Pt.Harishankar Dwivedi","Yoga Mat",1,699,"Delivered.");
		System.out.println("Order ID: "+customer7.orderID);
		System.out.println("Customer ID: "+customer7.customerID);
		System.out.println("Customer Name: "+customer7.customerName);
		System.out.println("Product Name: "+customer7.productName);
		System.out.println("Quantity: "+customer7.quantity);
		System.out.println("Price:Rs."+customer7.price);
		System.out.println("Order Status: "+customer7.orderStatus);
		
		System.out.println("\n----Order Details of Customer 8----");
		OrderDetails customer8 = new OrderDetails("Order # 406-9178807-0000123","Shankar-CUST084","Shankar Badhai","Hammer",2,1000,"Cancelled.");
		System.out.println("Order ID: "+customer8.orderID);
		System.out.println("Customer ID: "+customer8.customerID);
		System.out.println("Customer Name: "+customer8.customerName);
		System.out.println("Product Name: "+customer8.productName);
		System.out.println("Quantity: "+customer8.quantity);
		System.out.println("Price:Rs."+customer8.price);
		System.out.println("Order Status: "+customer8.orderStatus);
		
		System.out.println("\n----Order Details of Customer 9----");
		OrderDetails customer9 = new OrderDetails("Order # 406-9178807-0000321","Sumitra-CUST090","Sumitra Devi","Book-TulsiDasRamayan",1,1299,"Delivered");
		System.out.println("Order ID: "+customer9.orderID);
		System.out.println("Customer ID: "+customer9.customerID);
		System.out.println("Customer Name: "+customer9.customerName);
		System.out.println("Product Name: "+customer9.productName);
		System.out.println("Quantity: "+customer9.quantity);
		System.out.println("Price:Rs."+customer9.price);
		System.out.println("Order Status: "+customer9.orderStatus);
		
		System.out.println("\n----Order Details of Customer 10----");
		OrderDetails customer10 = new OrderDetails("Order# 406-9178807-0625622","Shantanu-CUST1983","Shantanu Kumar Dwivedi","Adidas Sport Shoes",1,3699,"Delivered.");	
		System.out.println("Order ID: "+customer10.orderID);
		System.out.println("Customer ID: "+customer10.customerID);
		System.out.println("Customer Name: "+customer10.customerName);
		System.out.println("Product Name: "+customer10.productName);
		System.out.println("Quantity: "+customer10.quantity);
		System.out.println("Price:Rs."+customer10.price);
		System.out.println("Order Status: "+customer10.orderStatus);
	}

}
