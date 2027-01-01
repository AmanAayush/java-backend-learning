/*Q4 — Add type checking ⭐

Given:

class Employee {
    int id;

    Employee(int id) {
        this.id = id;
    }
}

The interviewer may test:

Employee e = new Employee(101);

System.out.println(e.equals("Hello"));

Write equals() so that it returns:

false

instead of throwing ClassCastException.*/
package com.collectionfw.part1.equalmethod.hashcodemethod;
class Employee {
    int id;

    Employee(int id) {
        this.id = id;
    }

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee e = (Employee) obj;
		return this.id==e.id;
		
		
	}


	
		
	}
   
    


public class Test1 {

	public static void main(String[] args) {
		Employee e1 = new Employee(101);

		System.out.println(e1.equals("Hello"));

	}

}
