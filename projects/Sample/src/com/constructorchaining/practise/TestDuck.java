package com.constructorchaining.practise;

class Duck {
	
int pounds = 6;
float floatability = 2.1F;
String name = "Joe Biden";
long[] feathers = {1,2,3,4,5,6,7};
boolean canFly = true;
int maxSpeed = 25;

public Duck() {
System.out.println("Type 1 duck");
}

public Duck(boolean fly) {
canFly = fly;
System.out.println("\nType 2 duck.");
}

public Duck(String n, long[] f) {
name = n;
feathers = f;
System.out.println("\nType 3 duck.");
}

public Duck(int w, float f) {
pounds = w;
floatability = f;
System.out.println("\nType 4 Duck.");
}

public Duck(float density, int max) {
floatability = density;
maxSpeed = max;
System.out.println("\nType 5 Duck.");
}
}

public class TestDuck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int weight=8;
float density=2.3F;
String name="Donald";
long[] feathers= {1,2,3,4,5,6};
boolean canFly=true;
int airSpeed=22;

Duck[] d=new Duck[7];
d[0]=new Duck();
d[1]=new Duck(density,weight);
d[2]=new Duck(name,feathers);
d[3]=new Duck(canFly);
d[4]=new Duck(3.3F,airSpeed);
d[5]=new Duck(false);
d[6]=new Duck(airSpeed,density);

	}

}
