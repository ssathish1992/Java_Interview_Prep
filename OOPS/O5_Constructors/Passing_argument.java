package O5_Constructors;

class Employee
{
	int eid;
	String name;
	double salary;
	Employee(int a1,String a2,double a3)
	{
		eid=a1;
		name=a2;
		salary=a3;
	}
}

public class Passing_argument 
{

	public static void main(String [] args)
	{
		Employee e1=new Employee(1001,"Thala.",1000000);
		Employee e2=new Employee(1002,"vijay.",100);
		System.out.println("name is : "+e1.name+" id is : "+e1.eid+" salary is : "+e1.salary);
		System.out.println("name is : "+e2.name+" id is : "+e2.eid+" salary is : "+e2.salary);		
	}
}
