package com.sample.practise;

public class Practise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name="Hemant Praksh";
	   int  accInfo=102297019;
	   System.out.println("Nmae: "+name+"\nAccountInformation : "+accInfo);
		PractiseInfo sc=new PractiseInfo();//Creating object for another class in the same package for the demonstration of DEFAULT acess modifier.
		System.out.println("Name: " + sc.name);
        System.out.println("Account Info: " + sc.accInfo);
		int divResult=sc.div(8,2);
		System.out.println("The answer for the DIVIOSN method generated in 'PRACTISEINFO' class (a demonstration of DEFAULT method) is =\n "+divResult);
	}
	
}
