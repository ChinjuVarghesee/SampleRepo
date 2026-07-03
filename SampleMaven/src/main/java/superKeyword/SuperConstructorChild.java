package superKeyword;

public class SuperConstructorChild extends SuperConstructorParent
{
	public SuperConstructorChild()
	{
		super(5,6);
		System.out.println("Inside Child Constructor");
	}

	public static void main(String[] args) 
	{
		
		SuperConstructorChild obj = new SuperConstructorChild();
		
		

	}

}
