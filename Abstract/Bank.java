package Abstract;

abstract class Bank1{
	abstract void getInterestRate();
}
class SBI extends Bank1
{
	int rate=7;
	void getInterestRate()
	{
		System.out.println(rate);
	}
}
class HDFC extends Bank1
{
	int rate=5;
	void getInterestRate()
	{
		System.out.println(rate);
	}
}


public class Bank {

	public static void main(String[] args) {
		Bank1 b = new SBI();
		Bank1 b1 = new HDFC();
		b.getInterestRate();
		b1.getInterestRate();
		
		
		
		

	}

}
