package com.practise.arrays;

public class ArrayExample {

	public static void main(String[] args) {
		
		String studentNames[]=new String[40];
		int rollNo[]=new int[40];
		studentNames[0]="Abhisheak Kumar";
		rollNo[0]=301;
		studentNames[1]="Ajay Kumar";
		rollNo[1]=302;
		studentNames[2]="Aditi Sharma";
		rollNo[2]=303;
		
		studentNames[39]="Gourav Kumar";
		rollNo[39]=349;
		
		
		
		
		
		
		System.out.println("Name: "+studentNames[0]+", Roll No: "+rollNo[0]);
		System.out.println("Name: "+studentNames[1]+", Roll No: "+rollNo[1]);
	    System.out.println("Name: "+studentNames[2]+", Roll No: "+rollNo[2]);
		
		
		System.out.println("Name: "+studentNames[39]+", Roll No: "+rollNo[39]);
		
		
		System.out.println("\n");
		
		System.out.println(studentNames.length);// Length of an arry.
	}

}
