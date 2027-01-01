package kodewala.revision.LinkedList;

import java.util.LinkedList;

public class Driver {

	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<>();
		list.add("Aman");
		list.add("Shyam");
		list.add("Ravi");
		list.add("Kumar");
		list.add("Deepak");
		list.add("Gurnaaz");
		list.add("Atul");
		list.add("Lovish Monga");
		System.out.println("Old List:"+list);
		
		list.set(6, "Gurjot");
		
		

	}

}
