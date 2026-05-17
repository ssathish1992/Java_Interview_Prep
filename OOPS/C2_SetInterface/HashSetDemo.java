package C2_SetInterface;

import java.util.HashSet;

import Usage.*;
public class HashSetDemo {
	public static void main(String[] args) 
	{
		HashSet hs1= new HashSet();
		String s1="string";
		hs1.add(new Student(111, "ranjit", 100));//yellow line to make type safety
		hs1.add(new Student(112, "sundu", 100));//make generic to make type safety
		hs1.add(new String("string object 1"));
		hs1.add("string object 2");
		hs1.add(111);
		hs1.add(null);
		hs1.add(null);//if duplicate no compile time error it will not add
		hs1.add(s1);
		System.out.println(hs1.contains(s1));
		System.out.println("set contains");
		for (Object object : hs1) {
			System.out.println(object);
			
		}
	}

}
