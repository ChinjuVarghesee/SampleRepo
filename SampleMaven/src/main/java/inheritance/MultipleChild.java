package inheritance;

public class MultipleChild implements MultipleParent1,MultipleParent2 //create child class
{
	
	public void show()
	{
		System.out.println("child class");
	}

	public static void main(String[] args)
	{
		
		MultipleChild obj = new MultipleChild();
		obj.print();
		obj.display();
		obj.show();

	}

	@Override
	public void print() 
	{
		System.out.println("inside print method");
		
	}

	@Override
	public void display() 
	{
		System.out.println("inside display method");
		
	}

}
