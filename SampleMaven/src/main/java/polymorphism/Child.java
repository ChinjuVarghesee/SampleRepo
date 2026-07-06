package polymorphism;

public class Child extends Parent
{
	public void print(int a, int b)
	{
		int sub = a-b;
		System.out.println(sub);
		super.print(10,20);
	}

	public static void main(String[] args) 
	{
		Child obj = new Child();
		obj.print(10,5);

	}

}
