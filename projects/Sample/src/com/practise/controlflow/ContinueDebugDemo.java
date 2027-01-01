package com.practise.controlflow;
import java.util.Scanner;
public class ContinueDebugDemo {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int totalMarks = 0;

        for(int i = 1; i <= 10; i++)
        {
            System.out.println("Enter marks for student " + i);
            int marks = sc.nextInt();

            if(marks <= 0)
            {
                System.out.println("Student absent. Skipping...");
                continue;
            }

            totalMarks = totalMarks + marks;
        }

        System.out.println("Total Marks = " + totalMarks);
    }
}
