/*Calculate Employee Bonus

Interface:

double calculateBonus(double salary);

Requirement:

Bonus = 10% of salary

Example:

Salary = 50000
Bonus = 5000
*/
package com.kodewala.functionalinterface.practise;

interface IEmp
{
	double calculateBonus(double salary);
}
public class EmployeeManagementSystem {

	public static void main(String[] args) {
		IEmp empbonus=salary -> salary*0.1;
		System.out.println("Employee Bonus Based on 10% of Salary is :Rs."+empbonus.calculateBonus(115000));
	}

}
