/*Wallet Recharge

Interface:

double recharge(double amount);

Add ₹50 cashback.

Example:

Recharge = 500
Final Balance = 550*/

package com.kodewala.functionalinterface.practise;

@FunctionalInterface
interface IWalletRecharge
{
	double recharge(double amount);
}
public class WalletRecharge {

	public static void main(String[] args) {
		IWalletRecharge recharge= amount -> amount+50;
		System.out.println("Final Balance=₹"+recharge.recharge(1500));
	}

}
