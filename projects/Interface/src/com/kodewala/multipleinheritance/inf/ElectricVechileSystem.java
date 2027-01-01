/*3. Electric Vehicle System

Create interfaces:

IChargeable
ITrackable
Requirements
IChargeable

Method:

chargeBattery()
ITrackable

Method:

trackLocation()
Tesla class

Implement both interfaces.

Task

Access methods using:

IChargeable
ITrackable

reference variables separately.*/
package com.kodewala.multipleinheritance.inf;
interface IChargeable
{
	void chargeBattery();
}
interface ITrackable
{
	void trackLocation();
}
class Tesla implements  IChargeable,ITrackable
{

	@Override
	public void trackLocation() 
	{
		System.out.println("Tracking location successfully.");
	}

	@Override
	public void chargeBattery() 
	{
		
		System.out.println("Charging....");
	}
	
}
public class ElectricVechileSystem {

	public static void main(String[] args) {
		/*IChargeable charfun=new Tesla();
		ITrackable trackfun=new Tesla();*/
		Tesla t=new Tesla();
		t.chargeBattery();
		t.trackLocation();
		}

}
