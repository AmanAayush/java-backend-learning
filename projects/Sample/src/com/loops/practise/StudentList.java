/*Implement a loop that processes a list of student grades and skips those below a passing threshold(e.g.,50%)
 * Using the continue statement.*/

package com.loops.practise;

public class StudentList {

	public static void main(String[] args) {
		int studentGrades[] = {
			    72, 45, 88, 91, 33, 67, 54, 29, 76, 82,
			    41, 95, 38, 60, 47, 85, 90, 22, 73, 68,
			    49, 77, 92, 36, 81, 58, 44, 70, 87, 39,
			    93, 64, 28, 83, 75, 30, 86, 97, 48, 79
			};
		int totalCount=0;
		for (int i=0;i<studentGrades.length;i++)
		{
			if(studentGrades[i]<50)
			{
				System.out.println("Student Passing grade less than 50% found at "+i+" index.");
				continue;
			}
			System.out.println("");
			totalCount++;
			
		}
		System.out.println("\nTotal Count of (Student Grades > 50%) = "+totalCount);
	}

}
