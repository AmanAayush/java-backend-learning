/*Q7 — Find the problem ⭐⭐⭐

An interviewer gives you:

class CraftoEmployee {

    int id;
    String name;

    CraftoEmployee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {

        CraftoEmployee e = (CraftoEmployee) obj;

        return this.id == e.id &&
               this.name.equals(e.name);
    }

    @Override
    public int hashCode() {
        return id;
    }
}
Question:

Is there a problem with this hashCode() implementation?
Ans:Yes because the correct way of hashCode() implementation is done in the Overridden
-method in my code below.

Remember:

equals()

uses both:

id
name

while hashCode() uses only:

id

Does this violate the contract?
No,not at all because anyways if object is going to equal according to equals() method
then even after returning one field of hashCode() will give the same hashCode.


Explain.*/
package com.collectionfw.part2.equalmethod.hashcodemethod;

class CraftoEmployee {

    int id;
    String name;

    CraftoEmployee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {

        CraftoEmployee e = (CraftoEmployee) obj;

        return this.id == e.id &&
               this.name.equals(e.name);
    }

    @Override
    public int hashCode() {
    	return id;
        //return (this.id+this.name).hashCode();
    }
}
public class Test3 {

	public static void main(String[] args) {
		CraftoEmployee e1=new CraftoEmployee(302, "Aman Aayush");
		CraftoEmployee e2=new CraftoEmployee(302, "Gaytri");
		CraftoEmployee e3=new CraftoEmployee(906, "Rudresh HJ");
		
		System.out.println(e1.equals(e2));
		
		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());
		System.out.println(e1.hashCode()==e2.hashCode());
		
		
		System.out.println(e1.equals(e3));
		
		System.out.println(e1.hashCode()==e3.hashCode());
		

	}

}
