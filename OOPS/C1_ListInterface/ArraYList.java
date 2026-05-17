package C1_ListInterface;

import java.util.ArrayList;

import Usage.*;;
public class ArraYList {
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		ArrayList list1= new ArrayList();
		list1.add(new Student(111, "ranjit", 100));//yellow line to make type safety
		list1.add(new Student(112, "sundu", 100));//make generic to make type safety
		list1.add(new String("string object 1"));
		list1.add("string object 2");
		list1.add(111);
		list1.add(null);
		list1.add(null);
		System.out.println(list1);
		for (int i = 0; i < list1.size(); i++) 
		{
			System.out.println(list1.get(i));
		}
		ArrayList<Student> list2= new ArrayList<Student>();//becomes type safety
		list2.add(new Student(111, "ranjit", 100));//yellow line to make type safety
		list2.add(new Student(112, "sundu", 100));//make generic to make type safety
		//list2.add(new String("string object 1"));//-> can't add hetrogenous object
		System.out.println("program ends...");
	}

}
