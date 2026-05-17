package C2_SetInterface;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

import Usage.Student;
public class TreeSetDemo {
	public static void main(String[] args) 
	{
		TreeSet<Student>  t1= new TreeSet<Student>();
		t1.add(new Student(111, "ranjit", 100));
		t1.add(new Student(112, "sundu", 90));
		t1.add(new Student(110, "loki", 80));
		t1.add(new Student(100, "thas", 70));
		//t1.add(new String("string object 1"));//gives classCast execption
		System.out.println(t1);

	}

}
