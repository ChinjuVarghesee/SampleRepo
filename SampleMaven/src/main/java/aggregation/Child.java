package aggregation;

public class Child 
{
	
	String city,state;
	Parent ref;
	
	public Child(String city, String state, Parent ref) // parent ref is a non premitive data type we already learend class is anon premitive data type
	{
		this.city = city;
		this.state = state;
		this.ref=ref;
	}
	
	public void print()
	{
		System.out.println(ref.name);
		System.out.println(ref.rollno);
		System.out.println(ref.address);
		System.out.println(city);
		System.out.println(state);
	}

	public static void main(String[] args)
	
	{
		Parent obj = new Parent("chinju", 25, "ABCD");
		Child obj1 = new Child("TVM","KERALA",obj);
		obj1.print();

	}

}
