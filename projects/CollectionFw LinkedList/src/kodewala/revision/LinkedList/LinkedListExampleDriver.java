package kodewala.revision.LinkedList;
import java.util.*;
public class LinkedListExampleDriver {

	public static void main(String[] args) {
		LinkedList<String> electronics =new LinkedList<String>();
		electronics.add("Laptop");
		electronics.add("Smartphone");
		electronics.add("Tablet");
		electronics.add("SmartWatch");
		
		System.out.println("Electronics Product: "+electronics);

		electronics.addFirst("TV");
		electronics.addLast("Camera");
		electronics.remove("Tablet");
		System.out.println("Updated products:"+electronics);
	}

}
