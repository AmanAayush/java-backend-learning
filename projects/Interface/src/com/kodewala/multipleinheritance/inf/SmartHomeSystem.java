/*Smart Home System

a)Create two interfaces:

ISwitchable
ISecurable

b)Requirements:-
1)ISwitchable
Method:
turnOn()

2)ISecurable
Method:
lock()

c)SmartDevice class
Implement both interfaces.

d)Add implementations like:

"Device turned ON"
"Device locked successfully"

e)Task:-
Create object using interface references.*/
package com.kodewala.multipleinheritance.inf;

interface ISwitchable
{
	void turnON();
}
interface ISecurable
{
	void lock();
}
class SmartDevice implements ISwitchable,ISecurable
{
	@Override
	public void turnON()
	{
		System.out.println("Device turned ON");
	}
	
	@Override
	public void lock()
	{
		System.out.println("Device locked successfully");
	}
}
public class SmartHomeSystem {

	public static void main(String[] args) {
		
		ISwitchable switch1 =new SmartDevice();
		switch1.turnON();
		ISecurable switch2 =new SmartDevice();
		switch2.lock();
		
	}

}
