package superKeyword;

public class SuperMethodChild extends SuperMethodParent
{
	
	public void display()
	{
		System.out.println("inside child class");
		super.print();
	}

	public static void main(String[] args) 
	{
		
		SuperMethodChild obj = new SuperMethodChild();
		obj.display();
	
		

	}

}
