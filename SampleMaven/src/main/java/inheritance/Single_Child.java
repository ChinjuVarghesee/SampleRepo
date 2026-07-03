package inheritance;

public class Single_Child extends Single_Parent
{
	
	public void print()
	{
		System.out.println("This is the child class");
	}

	public static void main(String[] args) 
	{
		
		Single_Child obj = new Single_Child();
		obj.print();
		obj.display();
		Single_Parent.staticc();
		
	}

}
