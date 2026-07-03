package inheritance;

public class Hierarchical_Child1 extends Hierarchical_Parent

{
	
	public void child1()
	{
		System.out.println("inside child1");
	}

	public static void main(String[] args) 
	{
		Hierarchical_Child1 obj = new Hierarchical_Child1();
		obj.child1();
		obj.parent();
				

	}

}
