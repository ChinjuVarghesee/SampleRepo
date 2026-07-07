package aggregation;

public class Strudent_Class 
{
	String name;
	int no;
	Adress_Class ref;  //Crates an has a relationship
	
	public Strudent_Class(String name,int no,Adress_Class ref)
	{
		this.name=name;
		this.no=no;
		this.ref = ref;
		
	}
	
	public void display()
	{
		System.out.println(name);
		System.out.println(no);
		System.out.println(ref.city);
		System.out.println(ref.state);
	}
	

	public static void main(String[] args)
	{
		Adress_Class obj = new Adress_Class("Cheganuur","kerala");// Create Address object
		Strudent_Class obj1 =new Strudent_Class("chinju",67,obj); //Pass Address object to Student constructor
		obj1.display(); //diaply the details

	}

}
