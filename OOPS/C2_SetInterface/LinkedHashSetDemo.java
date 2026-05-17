package C2_SetInterface;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

import Usage.Student;
public class LinkedHashSetDemo {
	public static void main(String[] args)
	{
		Set lhs1= new LinkedHashSet();
		String s1="string";
		lhs1.add(new Student(111, "ranjit", 100));//yellow line to make type safety
		lhs1.add(new Student(112, "sundu", 100));//make generic to make type safety
		lhs1.add(new String("string object 1"));
		lhs1.add("string object 2");
		lhs1.add(111);
		lhs1.add(null);
		lhs1.add(null);//if duplicate no compile time error it will not add
		lhs1.add(s1);
		Iterator i1= lhs1.iterator();
		System.out.println("set contains");
		while (i1.hasNext()) 
		{
			System.out.println(i1.next());
		}
	}
}
