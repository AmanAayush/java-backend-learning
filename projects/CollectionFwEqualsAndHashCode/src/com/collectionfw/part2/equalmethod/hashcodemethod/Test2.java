/*Q6 — The broken contract ⭐⭐⭐

Consider:

class Employee {

    int id;

    Employee(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        Employee e = (Employee) obj;
        return this.id == e.id;
    }

    @Override
    public int hashCode() {
        return id + 10;
    }
}

Now:

Employee e1 = new Employee(101);
Employee e2 = new Employee(101);
Questions:
What does e1.equals(e2) return?
True
What does e1.hashCode() == e2.hashCode() return?
True
Does this satisfy the contract?
Ans-Yes, it satisfies the contract because if two objects are equal according to equals(),
 -their hash codes must be the same. Here both objects have the same id, so equals() 
 -returns true and both produce the same hash code, 111.*/
package com.collectionfw.part2.equalmethod.hashcodemethod;
class Emp {

    int id;

    Emp(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        Emp e = (Emp) obj;
        return this.id == e.id;
    }

    @Override
    public int hashCode() {
        return id + 10;
    }
}
public class Test2 {

	public static void main(String[] args) {
		Emp e1 = new Emp(101);
		Emp e2 = new Emp(101);
		
			System.out.println(e1.equals(e2));
			System.out.println(e1.hashCode() == e2.hashCode());

	}

}
