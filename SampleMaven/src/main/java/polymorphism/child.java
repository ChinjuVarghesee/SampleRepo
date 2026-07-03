package polymorphism;

public class child extends Parent
{
	public void print(int a, int b)
	{
		int sub = a-b;
		System.out.println(sub);
		super.print(10,20);
	}

	public static void main(String[] args) 
	{
		child obj = new child();
		obj.print(10,5);

	}

}
