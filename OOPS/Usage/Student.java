package Usage;

public class Student implements Comparable
{
	int id;
	String name;
	double marks;
	public Student(int id, String name, double marks) 
	{
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	@Override
	public String toString() 
	{
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}
	@Override
	public int compareTo(Object o) 
	{
		Student s1=(Student)o;
		int val;
		val=s1.id-this.id;
		//System.out.println(val);
		return val;
	}
}