package collection;

import java.util.ArrayList;
import java.util.List;

public class GenericListMethods 
{

	public static void main(String[] args)
	{
		List<String> s= new ArrayList<String>();
		s.add("Red");
		s.add("Blue");
		s.add("Green");
		s.add("Red");
		s.add("Yellow");
		System.out.println(s);
		System.out.println(s.get(1));
		s.set(1,"Indigo");
		System.out.println(s);
		System.out.println(s.indexOf("Red"));
		System.out.println(s.lastIndexOf("Red"));
		s.remove("Red");
		System.out.println(s);
		s.remove(0);
		System.out.println(s);
		System.out.println(s.contains("Yellow"));
		System.out.println(s.isEmpty());
		System.out.println(s.size());
		
		
		

	}

}
