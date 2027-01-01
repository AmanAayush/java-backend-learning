/*StringBuilder example classwork .
 * Feb 06,2026*/

package com.string.kodewala;

public class StringBuilderExample {

	public static void main(String[] args) {
		
		String firstName="Aman Aayush";
		String orderNumber="OD435979854164077100";
		String status="Shipped";
		String companyName= "Flipkart";
		
		StringBuilder sb=new StringBuilder("Dear ");
		sb.append(firstName);
		sb.append(",");
		sb.append("\n\n");
		sb.append("Thank You for reaching out.");
		sb.append("Your order(");
		sb.append(orderNumber);
		sb.append(")has been successfully placed and current status is:");
		sb.append(status);
		sb.append(".");
		sb.append("\n\n");
		sb.append("Regards,");
		sb.append("\n");
		sb.append(companyName);
		
		System.out.println(sb);
	}

}
