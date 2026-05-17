package C3_QueueInterface;

import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;
import Usage.*;
class SortEid implements Comparator<Employe> 
{
	@Override
	public int compare(Employe o1, Employe o2) {
		return o1.eid-o2.eid;
	}
}
class SortName implements Comparator<Employe> 
{
	@Override
	public int compare(Employe o1, Employe o2) {
		return o1.name.compareTo(o2.name);
	}
}
class SortSal implements Comparator<Employe> 
{
	@Override
	public int compare(Employe o1, Employe o2) {
		return (int)(o1.salary-o2.salary);
	}
}
public class QueueDemo {
	public static void main(String[] args)
	{
		SortEid seid= new SortEid();
		SortName sname = new SortName();
		SortSal ssal = new SortSal();
		PriorityQueue pq1 = new PriorityQueue(seid);
		Employe e1= new Employe(105, "Sundharesh", 5000);
		Employe e2= new Employe(102, "Ashik", 4500);
		Employe e3= new Employe(104, "Manuel", 3300);
		Student s1= new Student(111, "loki", 99);
		//pq1.add(s1);-> classCast exception
		pq1.add(e1);
		pq1.add(e2);
		pq1.add(e3);
		//pq1.add(null); -> null pointer exception
		System.out.println(pq1.peek());
		System.out.println(pq1.poll());
		System.out.println(pq1);
		Iterator i1=pq1.iterator();
		while (i1.hasNext()) {
				System.out.println(i1.next());			
		}
		




	}

}
