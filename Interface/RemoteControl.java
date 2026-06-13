package Interface;

interface Remote
{
	void turnOn();
}
class TV implements Remote
{
	public void turnOn()
	{
		System.out.println("this is TV");
	}
}
public class RemoteControl {

	public static void main(String[] args) {
		Remote re = new TV();
		re.turnOn();

	}

}
