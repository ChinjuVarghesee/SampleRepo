package collection;

import java.util.ArrayList;
import java.util.List;

public class NonGenericList {

	public static void main(String[] args)
	{
		List s = new ArrayList();
		s.add("Blue");
		s.add(10);
		s.add(1.2f);
		s.add('a');
		s.add(10);
		System.out.println(s);
		System.out.println(s.get(2));
		s.set(0, 20);
		System.out.println(s);
		System.out.println(s.indexOf(10));
		System.out.println(s.lastIndexOf(10));
		s.remove(1);
		System.out.println(s);
		s.remove(1.2f);
		System.out.println(s);
		System.out.println(s.contains('a'));
		System.out.println(s.isEmpty());
		System.out.println(s.size());
		

	}

}
