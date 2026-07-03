package inheritance;

public class Hierarchical_Child2 extends Hierarchical_Parent 
{
	public void child2()
	{
		System.out.println("insdie child 2");
	}

	public static void main(String[] args) 
	{
		Hierarchical_Child2 obj = new Hierarchical_Child2();
		obj.child2();
		obj.parent();

	}

}
