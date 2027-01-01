package com.kodewala.userdefined.exception;
class OutOfStock extends Exception
{
	OutOfStock(String message)
	{
		super(message);
	}
}
public class ItemStatus {
 boolean isAvail;
 ItemStatus( boolean isAvail)
 {
	 this.isAvail=isAvail;
 }
	public static void main(String[] args) {
		ItemStatus item=new  ItemStatus(false);
		if(item.isAvail==false)
		{
			try {
				throw new  OutOfStock("Item is Currently Out of Stock.");
			}
			catch ( OutOfStock e) {
				System.err.println(e.getMessage());
				e.printStackTrace();
			}
		}
		else
		{
			System.out.println("Place Order.");
		}
		

	}

}
