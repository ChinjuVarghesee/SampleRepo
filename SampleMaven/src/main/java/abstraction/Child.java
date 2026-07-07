package abstraction;

public class Child extends Parent
{

	public static void main(String[] args) 
	{
		
		Child obj = new Child();
		obj.display();
		obj.print();
		obj.display1();

	}

	@Override
	public void display() 
	{
		System.out.println("abstarct method");
		
	}

	@Override
	public void display1() 
	{
		System.out.println("secondabstarct method");
		
	}

}
