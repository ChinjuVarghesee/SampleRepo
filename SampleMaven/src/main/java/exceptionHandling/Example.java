package exceptionHandling;

public class Example 
{

	public static void main(String[] args) 
	{
		
		int a =10,b= 0;
		try
		{
			int c =a/b; 
			//System.out.println(c); run this will get error as exception as ithmeticException
		}
		
		 catch(ArithmeticException e) //e hold the deatils of exectpiton in try block
		{
		b=2;
			int d =a/b;
			System.out.println(d);
			System.out.println(e); //not necessary this step
		}
		
		finally { // if exepction also there code in fianlly block shouwld execute
			System.out.println("Mandatory code");
		}
	
		
	
	}

}
