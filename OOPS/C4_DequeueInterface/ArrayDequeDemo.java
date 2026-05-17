package C4_DequeueInterface;

import java.util.ArrayDeque;
import java.util.Iterator;

import Usage.Employe;
import Usage.Student;

public class ArrayDequeDemo {
	public static void main(String[] args) 
	{
		ArrayDeque adq1= new ArrayDeque();
		Employe e1= new Employe(105, "Sundharesh", 5000);
		Employe e2= new Employe(102, "Ashik", 4500);
		Employe e3= new Employe(104, "Manuel", 3300);
		Student s1= new Student(111, "loki", 99);

		adq1.add(s1);
		adq1.add(e1);
		adq1.add(e2);
		adq1.add(e3);
		adq1.add(e1);
		//adq1.add(null); // -> null pointer exception
		Iterator i1=adq1.iterator();
		while (i1.hasNext()) {
				System.out.println(i1.next());			
		}
		
		System.out.println(adq1.peek());
		System.out.println(adq1.getLast());
		System.out.println(adq1.getLast());
		
	}

}
