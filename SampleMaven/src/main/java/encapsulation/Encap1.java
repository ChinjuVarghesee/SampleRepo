package encapsulation;

public class Encap1 
{
	private String name;
	private int age;
	
	
	public void setter(String name, int age) //set values
	{
		this.name = name;
		this.age=age;
		
	}
	
	public void getter() //to access values
	{
		
		System.out.println(name);
		System.out.println(age);
		
	}

}
