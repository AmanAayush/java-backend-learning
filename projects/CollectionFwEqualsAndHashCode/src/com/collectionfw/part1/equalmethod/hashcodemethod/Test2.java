/*Q5 — String field comparison ⭐⭐
class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

Write equals() so that:

Employee e1 = new Employee("Aman", 101);
Employee e2 = new Employee("Aman", 101);

returns:

true

And:

Employee e3 = new Employee("Rahul", 101);

returns:

false

Important: Don't use == to compare the String.*/
package com.collectionfw.part1.equalmethod.hashcodemethod;
class Emp {
    String name;
    int id;

    Emp(String name, int id) {
        this.name = name;
        this.id = id;
    }
    public boolean equals(Object obj)
    {
    	if(this==obj)
    		return true;
    	if(obj==null)
    		return false;
    	if(getClass()!=obj.getClass())
    		return false;
    	Emp e=(Emp) obj;
    	return this.id==e.id && this.name.equals(e.name);
    	
    }
    

}
public class Test2 
{

	public static void main(String[] args) {
		Emp e1 = new Emp("Aman", 101);
		Emp e2 = new Emp("Aman", 101);
         System.out.println(e1.equals(e2));
		Emp e3 = new Emp("Rahul", 101);
		System.out.println(e1.equals(e3));
	}

}
