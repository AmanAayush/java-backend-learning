/*Q7 — Why this == obj first? ⭐⭐

Write a proper equals() method for:

class Product {
    int productId;
    String productName;

    Product(int productId, String productName) {
        this.productId = productId;
        this.productName = productName;
    }
}

Your implementation should first handle:

p1.equals(p1)

using a reference check.

Interview follow-up:

Why is this == obj checked before comparing the fields?*/
package com.collectionfw.part1.equalmethod.hashcodemethod;
class Product {
    int productId;
    String productName;

    Product(int productId, String productName) {
        this.productId = productId;
        this.productName = productName;
    }
    
    @Override
    public boolean equals(Object obj)
    {
    	if(this==obj)
    		return true;
    	if(obj==null)
    	return false;
    	if(getClass()!=obj.getClass())
    		return false;
    	Product p=(Product) obj;
    	return this.productId==p.productId && this.productName.equals(p.productName);
    	
    }
    
}

public class Test3 {

	public static void main(String[] args) {
		Product p1=new Product(302,"Iphone 15");
		Product p2=new Product(302,"Iphone 15");
		
		System.out.println(p1.equals(p2));

	}

}
