package com.practise.arrays;
import java.util.*;
public class EmployeeSearch {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		String employeeNames[]=new String[5];
		employeeNames[0]="Aman Aayush";
				employeeNames[1]="Shahrukh Khan";						
				employeeNames[2]="Amitabh Bachchan";
								employeeNames[3]="Dilip Kumar";
										employeeNames[4]="Ranveer Singh";
										
			System.out.println("Enter the name of the Employee: ");
			String searchedName=sc.nextLine();
			for(int i=0;i<employeeNames.length;i++)
			{
				if(searchedName.equalsIgnoreCase(employeeNames[i]))
				{
					System.out.println("Employee found at ["+i+"] index : "+employeeNames[i]);
					//break;
				
					return;
					
				
				}
				
			}
			System.out.println("NOT FOUND!");
			
	}		

}
