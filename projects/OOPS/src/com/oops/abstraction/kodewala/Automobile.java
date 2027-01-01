/*Implement an abstract class Vechile with an abstract method startEngine() and create 
 subclasses like Car and Bike that provide their own implementations.
 */
package com.oops.abstraction.kodewala;

abstract class Vechile
{
	public abstract void startEngine();
}
class CarJeep extends Vechile
{

	@Override
	public void startEngine() {
		System.out.println("Car engine started using key/push button.");
		
	}
	
}
class Bikes extends Vechile
{

	@Override
	public void startEngine() {
		System.out.println("Bike engine started using self-start/kick-start.");
		
	}
	
}
public class Automobile {

	public static void main(String[] args) {
		Vechile car=new CarJeep();
		Vechile bike=new Bikes();
		car.startEngine();
		System.out.println();
		bike.startEngine();

	}

}
