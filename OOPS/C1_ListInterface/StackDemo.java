package C1_ListInterface;

import java.util.Stack;

import Usage.*;;
public class StackDemo {
	public static void main(String[] args) 
	{
		Stack s1= new Stack();
		s1.add(new Student(111, "ranjit", 100));
		s1.add(new Student(112, "sundu", 100));
		s1.add(new String("string object 1"));
		s1.add("string object 2");
		s1.add(111);
		s1.add(null);
		System.out.println(s1);
		System.out.println(s1.add(null));
		System.out.println(s1.get(1));
		System.out.println(s1.peek());
		System.out.println(s1.pop());
		System.out.println(s1.peek());
		System.out.println(s1.push(112));
		System.out.println(s1.peek());
	}

}
