package L4_ArrayObjects;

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
}
public class Homogenous {
	public static void main(String[] args) 
	{
		Student s[] = new Student[5];
		s[0]=new Student(111, "ranjit", 100);
		s[1]=new Student(111, "sundu", 100);
		s[2]=new Student(112, "sunil", 10);
		s[3]=new Student(113, "sanga", 85);
		s[4]= new Student(114, "loki", 92);
		for(int i=0; i<s.length;i++)
		{
			System.out.println(s[i]);
		}
		
	}

}
