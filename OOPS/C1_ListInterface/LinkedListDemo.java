package C1_ListInterface;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;

import Usage.*;;
public class LinkedListDemo {
	public static void main(String[] args) 
	{
		Stack s1= new Stack();
		s1.add(new Student(111, "ranjit", 100));
		s1.add(new Student(112, "sundu", 100));
		s1.add(new String("string object 1"));
		s1.add("string object 2");
		s1.add(111);
		s1.add(null);
		s1.add(null);
		
		LinkedList ll1= new LinkedList(s1);
		
		LinkedList ll2= new LinkedList();
		ll2.add(112);
		ll2.addAll(s1);
		
		Iterator i1=ll1.iterator();
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		System.out.println();
		
		Iterator i2=ll2.iterator();
		while(i2.hasNext())
		{
			System.out.println(i2.next());
		}
		System.out.println();
	}

}
