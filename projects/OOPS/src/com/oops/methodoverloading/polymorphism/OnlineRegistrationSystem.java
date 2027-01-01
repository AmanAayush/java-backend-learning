package com.oops.methodoverloading.polymorphism;
class Registration
{
	public void doRegistration(String aadhar)
	{
		System.out.println("Registered Using Aadhar: "+aadhar);
	}
	public void doRegistration(String mobile,int otp)
	{
		System.out.println("Registered Using Mobile Number "+mobile+" with OTP: "+otp+".");
	}
	public void doRegistration(String email,String pass)
	{
		System.out.println("Registered Using Gmail ID: "+email+" & Password: "+pass+".");
	}
	
}
public class OnlineRegistrationSystem {

	public static void main(String[] args) {
		
Registration reg=new Registration();
reg.doRegistration("102283049");
System.out.println();
reg.doRegistration("9939749489", 1234);
System.out.println();
reg.doRegistration("punjabpb11@gmail.com", "PB11AK6016");
System.out.println();

	}
	

}
