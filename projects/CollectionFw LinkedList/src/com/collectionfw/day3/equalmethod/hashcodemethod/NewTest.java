/*Q1 — Basic equals() ⭐

Create an Student class:

class Student {
    String name;
    int id;

   Student(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

Override equals() so that two students are considered equal when:

name is the same
id is the same

Task: Write only the equals() method.

*/
package com.collectionfw.day3.equalmethod.hashcodemethod;
class Student 
{
    String name;
    int id;

   Student(String name, int id) 
   {
        this.name = name;
        this.id = id;
        
    }

   @Override
   public boolean equals(Object obj)
   {
	   Student student=(Student) obj;
   	return this.id==student.id && this.name.equals(student.name);
   }
}
public class NewTest {

	public static void main(String[] args) {
		
Student student1=new Student("Aman Aayush",102283049);
Student student2=new Student("Aman Aayush",102283049);
System.out.println(student1==student2);
System.out.println(student1.equals(student2));
	}

}
