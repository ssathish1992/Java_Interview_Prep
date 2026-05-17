package L1_ObjectClass;
class Student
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
	public int hashCode() 
	{
		return id;
	}

}
public class Overriding_object_methods
{
	public static void main(String[] args) 
	{
		Student s1=new Student(111, "ranjit", 100);
		Student s2=new Student(111, "sundu", 100);
		Student s3=new Student(112, "sunil", 10);
		Student s4=new Student(113, "sanga", 85);
		System.out.println(s1.toString());
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s4);
		
		System.out.println("hascode of s1 "+s1.hashCode());
		System.out.println("hascode of s2 "+s2.hashCode());
		System.out.println("hascode of s3 "+s3.hashCode());
		System.out.println("hascode of s4 "+s4.hashCode());
		
		System.out.println("s1.equlas(s2) "+s1.equals(s2));
		//if equals method not overrided it will always compare the original hascode
		//every time == willalways compare hascode
	}
}
