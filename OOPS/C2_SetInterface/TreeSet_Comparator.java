package C2_SetInterface;
import Usage.Employe;
import java.util.Comparator;
import java.util.TreeSet;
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
public class TreeSet_Comparator {
	public static void main(String[] args) 
	{
		SortEid seid= new SortEid();
		SortName sname = new SortName();
		SortSal ssal = new SortSal();
		TreeSet<Employe> t1= new TreeSet<Employe>(ssal);
		Employe e1= new Employe(105, "Sundharesh", 5000);
		Employe e2= new Employe(102, "Ashik", 4500);
		Employe e3= new Employe(104, "Manuel", 3300);
		Employe e4= new Employe(101, "Mahesh", 4000);
		Employe e5= new Employe(103, "Khalith", 4900);
		t1.add(e1);
		t1.add(e2);
		t1.add(e3);
		t1.add(e4);
		t1.add(e5);
		System.out.println(t1);


	}

}
