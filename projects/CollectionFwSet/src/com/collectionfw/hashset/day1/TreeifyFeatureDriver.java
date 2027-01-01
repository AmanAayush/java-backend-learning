package com.collectionfw.hashset.day1;
import java.util.*;
import java.util.HashSet;

class PrimeTraceEmployee
{
	String name;
	int empId;
	public PrimeTraceEmployee(String name,int empId)
	{
		this.name=name;
		this.empId=empId;
		
	}
	/*@Override
	public int hashCode()
	{
		return this.empId + this.name.hashCode();
	}*/
	//we can manually set the hashCode for n number of elements using Hard Coding:- 
	@Override
	public int hashCode()
	{
		return 102297019;
	}
	@Override
	public boolean equals(Object obj)
	{
		PrimeTraceEmployee emp=(PrimeTraceEmployee) obj;
		return this.empId==emp.empId && this.name.equals(emp.name);
	}
	 @Override
     public String toString() 
     {
         return "PrimeTraceEmployee : Employee Name=" + name + ", Employee Id=" + empId;
     }
}
public class TreeifyFeatureDriver {

	public static void main(String[] args) {
		HashSet<PrimeTraceEmployee> set = new HashSet<>(64);
        set.add(new PrimeTraceEmployee("Aman Aayush", 224397));
        set.add(new PrimeTraceEmployee("Gaytri", 98156));
        set.add(new PrimeTraceEmployee("Aman", 99397));
        set.add(new PrimeTraceEmployee("Rudresh HJ", 9066));
        set.add(new PrimeTraceEmployee("Shantanu", 1983));
        set.add(new PrimeTraceEmployee("Deepak Yadav", 102283022));
        set.add(new PrimeTraceEmployee("Md Aamir", 560068));
        set.add(new PrimeTraceEmployee("Keshav 786", 147001));
        set.add(new PrimeTraceEmployee("Prachi Kumar", 06256));
       Iterator<PrimeTraceEmployee> itr= set.iterator();
        while(itr.hasNext())
        {
        	
        	    System.out.println(itr.next());
        }
       
	}

}
