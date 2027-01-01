/*Q3 — Collision ⭐

Consider:

class Employee {

    int id;

    Employee(int id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return 1;
    }
}
Employee e1 = new Employee(101);
Employee e2 = new Employee(102);

Both objects return:

1

from hashCode().

Questions:
Is this allowed?
Is this called a hash collision?
Does it mean e1.equals(e2) must return true?*/
package com.collectionfw.part2.equalmethod.hashcodemethod;
class Employee {

    int id;

    Employee(int id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return 1;
    }
    
    @Override
    public boolean equals(Object obj)
    {
    	Employee e=(Employee) obj;
    	return this.id==e.id;
    }
}
public class Test1 {

	public static void main(String[] args) {
		Employee e1 = new Employee(101);
		Employee e2 = new Employee(102);
		
		System.out.println(e1.equals(e2));
		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());
		System.out.println(e1.hashCode()==e2.hashCode());
	}

}
