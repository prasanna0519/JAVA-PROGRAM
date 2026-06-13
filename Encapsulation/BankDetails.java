package Encapsulation;
import java.util.*;

class BankAccount
{
	private double balance;
	
	public void deposit(double amount)
	{
		if(amount>0) {
			balance=balance+amount;
		}
		
	}
	public void withdraw(double amount)
	{
		if(amount > 0 && amount<=balance)
		{
			balance=balance-amount;
		}
	}
	public double getBalance()
	{
		return balance;
	}
}



public class BankDetails {

	public static void main(String[] args) {
		BankAccount ba = new BankAccount();
		ba.deposit(100);
		ba.withdraw(50);
		
		System.out.println(ba.getBalance());
		
		
	}

}
