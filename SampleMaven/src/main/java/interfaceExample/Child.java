package interfaceExample;

public class Child implements Parent //class
{

	public static void main(String[] args) 
	{
		Child obj = new Child();
		obj.display();
		obj.print();
		obj.show();
		
		//reference Creation interfacename objectname = new classname();
		Parent obj1 = new Child();
		obj1.display();
		obj1.print();
		//obj1.show()  show is not getting becz it is a child class method
		

	}
	
	public void show()
	{
		System.out.println("Child class");
	}
	

	@Override
	public void print() 
	{
		System.out.println("inside print");
		
	}

	@Override
	public void display() 
	{
		System.out.println("inside display");
		
	}

}
