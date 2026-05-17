package O5_Constructors;

class Employee2
{
	int eid;
	String name;
	double salary;
	Employee2(int eid,String name,double salary)
	{
		this.eid=eid;//this act as current object we are using that reference
		this.name=name;
		this.salary=salary;
	}
}

public class This 
{

	public static void main(String [] args)
	{
		Employee2 e1=new Employee2(1001,"Thala.",1000000);
		Employee2 e2=new Employee2(1002,"vijay.",100);
		System.out.println("name is : "+e1.name+" id is : "+e1.eid+" salary is : "+e1.salary);
		System.out.println("name is : "+e2.name+" id is : "+e2.eid+" salary is : "+e2.salary);		
	}
}
