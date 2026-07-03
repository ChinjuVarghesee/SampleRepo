package inheritance;

public class MultilevelChild extends MultilevelParent
{

	public void child()
	{
		System.out.println("this is child");
	}
	public static void main(String[] args) 
	{
		
		MultilevelChild obj = new MultilevelChild();
		obj.child();
		obj.parent();
		obj.grandparent();
				
	}

}
