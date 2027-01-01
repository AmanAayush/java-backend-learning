package com.sample.app;

public class AmazonInfo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("----Order Details of Customer 1----");
		
         Amazon c1=new Amazon("Order # 406-3509529-0918732","Your order Has been Placed.","TheGiftKart Flip Back Cover Case for Mi Redmi 12C | Dual-Color Leather Finish | Inbuilt Stand & Pockets | Wallet Style Flip Back Case Cover for Redmi 12C (Brown & Coffee)",1,269);
         System.out.println("Oredr ID is:- "+c1.orderID);
         System.out.println("Oredr Status :- "+c1.orderStatus);
         System.out.println("Item name:- "+c1.itemName);
         System.out.println("Item Quantity:- "+c1.qty);
         System.out.println("Item Price:-Rs."+c1.price);
         
         System.out.println("\n----Order Details of Customer 2----");
         
         Amazon c2=new Amazon("Order # 406-3781370-3416325","Your order Has been Shipped.","Redmi 12C (Lavender Purple, 4GB RAM, 64GB Storage) | High Performance Mediatek Helio G85 | Big 17cm(6.71) HD+ Display with 5000mAh(typ) Battery",1,4429);
         System.out.println("Oredr ID is:- "+c2.orderID);
         System.out.println("Oredr Status :- "+c2.orderStatus);
         System.out.println("Item name:- "+c2.itemName);
         System.out.println("Item Quantity:- "+c2.qty);
         System.out.println("Item Price:-Rs."+c2.price);
         
         System.out.println("\n----Order Details of Customer 3----");
         
         Amazon c3=new Amazon("Order # 406-9235591-4601150","Your order Has been Placed.","VASTRAMAY Men's Black Cotton Blend Pathani Style Kurta",1,1053);
         System.out.println("Oredr ID is:- "+c3.orderID);
         System.out.println("Oredr Status :- "+c3.orderStatus);
         System.out.println("Item name:- "+c3.itemName);
         System.out.println("Item Quantity:- "+c3.qty);
         System.out.println("Item Price:-Rs."+c3.price);
         
         System.out.println("\n----Order Details of Customer 4----");
         
         Amazon c4=new Amazon("Order # 406-1401041-1945119","Your order Has been Placed.","VASTRAMAY Men's White Cotton Blend Pathani Kurta Set_VASMPTWH009_38",1,2314);
         System.out.println("Oredr ID is:- "+c4.orderID);
         System.out.println("Oredr Status :- "+c4.orderStatus);
         System.out.println("Item name:- "+c4.itemName);
         System.out.println("Item Quantity:- "+c4.qty);
         System.out.println("Item Price:-Rs."+c4.price);
         
         System.out.println("\n----Order Details of Customer 5----");
         
         Amazon c5=new Amazon("Order # 406-3820825-3741953","Your order Has been Placed.","Ben Martin Dark Blue Jeans for Men || Bootcut Jeans for Men || Wide Leg Jeans Men || Bell Bottom Jeans for Men Size 32",1,699);
         System.out.println("Oredr ID is:- "+c5.orderID);
         System.out.println("Oredr Status :- "+c5.orderStatus);
         System.out.println("Item name:- "+c5.itemName);
         System.out.println("Item Quantity:- "+c5.qty);
         System.out.println("Item Price:-Rs."+c5.price);
         
	}

}
