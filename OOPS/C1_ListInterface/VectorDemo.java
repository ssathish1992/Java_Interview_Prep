package C1_ListInterface;

import java.util.Iterator;
import java.util.Vector;

import Usage.*;;
public class VectorDemo {
	public static void main(String[] args) 
	{
		Vector v1= new  Vector<>();//<student> only student object can be added[generics]
		v1.add(new Student(111, "ranjit", 100));
		v1.add(new Student(112, "sundu", 100));
		v1.add(new String("string object 1"));
		v1.add("string object 2");
		v1.add(111);
		v1.add(null);
		v1.add(null);
		Iterator<Student> i1=v1.iterator();//it will not do ANY GENERICS
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}

	}

}
