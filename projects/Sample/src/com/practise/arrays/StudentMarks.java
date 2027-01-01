/*📝 Question

Store student names and their marks in arrays.
👉 Find:

Student with highest marks
Print name + marks*/
package com.practise.arrays;

public class StudentMarks {

	public static void main(String[] args) {
		String[] studentNames = {
			    "Aarav Sharma",
			    "Diya Patel",
			    "Vihaan Iyer",
			    "Ananya Reddy",
			    "Arjun Nair",
			    "Saanvi Kapoor",
			    "Ishaan Joshi",
			    "Priya Singh",
			    "Rohan Deshmukh",
			    "Zara Khan"
			};
		int[] marks = {85, 92, 78, 90, 65, 88, 76, 95, 89, 72};
int highestMarks=0;
for (int i =0;i<marks.length;i++)
{
	if(marks[i]>marks[highestMarks])
	{
		highestMarks=i;
	}
}
System.out.println("Student name: "+studentNames[highestMarks]+" got highest mark: "+marks[highestMarks]);

	}

}
