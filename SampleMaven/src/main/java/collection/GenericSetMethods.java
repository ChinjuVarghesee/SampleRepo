package collection;

import java.util.HashSet;
import java.util.Set;

public class GenericSetMethods 
{

	public static void main(String[] args) 
	{
		Set <String> a = new HashSet <String>();
		a.add("apple");
		a.add("banana");
		a.add("orange");
		System.out.println("set a is: " +a);
		
		Set <String> b = new HashSet <String>();
		
		b.add("grapes");
		b.add("watermelon");
		System.out.println("set b is:" +b);
		a.addAll(b);
		System.out.println(a);
		System.out.println(a.contains("banana"));
		System.out.println(a.containsAll(b));
		System.out.println(a.isEmpty());
		a.remove("banana");
		System.out.println(a);
		a.removeAll(b);
		System.out.println(a);
		System.out.println(a.size());
		a.clear();
		System.out.println("clear the set a:" +a);

	}

}
