package com.studentmanagementsystem.iterator.miniproject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class StudentDriver {

	public static void main(String[] args) {
		Student student1=new Student("Ama102283049","Aman Aayush",62);
		Student student2=new Student("Ggay102297019","Gaytri",79);
		Student student3=new Student("Deep102283022","Deepak Yadav",64);
		ArrayList<Student> students =new ArrayList<>();
		students.add(student1);
		students.add(student2);
		students.add(student3);
		
		
		Iterator<Student> itr=students.iterator();
		while(itr.hasNext())
		{
			Student s=itr.next();
			System.out.println("Student Name:"+s.studentName);
			System.out.println("Student ID  :"+s.studentID);
			System.out.println("Marks       :"+s.marks);
			System.out.println("------------------------------------");
		}
		
		Iterator<Student> itr2=students.iterator();
		Scanner sc =new Scanner(System.in);
		System.out.println("Please enter the ID you want to search:");
		String searchId=sc.nextLine();
		boolean isAvail=false;
		while(itr2.hasNext())
		{
			Student s=itr2.next();
			if(s.studentID.equalsIgnoreCase(searchId))
			{
				isAvail=true;
				System.out.println("Student ID found.");
				System.out.println("Student Name:"+s.studentName);
				System.out.println("Student ID  :"+s.studentID);
				System.out.println("Marks       :"+s.marks);
				break;
			}
			
		}
		if(!isAvail)
		{
			System.err.println("Student ID not found.");
		}
		
		
		Iterator<Student> itr3=students.iterator();
		System.out.println("Please enter the student ID you want to remove:");
		String iD=sc.nextLine();
		while(itr3.hasNext())
		{
			Student s=itr3.next();
			if(s.studentID.equalsIgnoreCase(iD))
			{
			itr3.remove();
			}
		
		}
		
		
		Iterator<Student> itr4=students.iterator();
		System.out.println("-----Remaining Student-----");
		while(itr4.hasNext())
		{
			Student s=itr4.next();
			System.out.println("Student Name:"+s.studentName);
			System.out.println("Student ID  :"+s.studentID);
			System.out.println("Marks       :"+s.marks);
			System.out.println("------------------------------------");
		}
		
		
		
		//Update Student
		
		Iterator<Student> itr5=students.iterator();
		System.out.println("Enter Student Name:");
		String enteredName=sc.nextLine();
		
		System.out.println("----Updated New List----");
		
		while(itr5.hasNext())
		{
			Student s=itr5.next();
			if(s.studentName.equalsIgnoreCase(enteredName))
			{
			s.studentID="Gay@Ama2903";
			s.marks=82;
			}
			System.out.println("Student Name:"+s.studentName);
			System.out.println("Student ID  :"+s.studentID);
			System.out.println("Marks       :"+s.marks);
			System.out.println("------------------------------------");
			
		}
			
	}

}
