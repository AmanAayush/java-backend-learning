package com.constructorchaining.practise;

public class ClassXB {
int x;
ClassXB(int x)
{
	
	x=x+5;
}
public static void main(String[] args) {
	ClassXB obj=new ClassXB(10);
	
	System.out.println(obj.x);
}
}
