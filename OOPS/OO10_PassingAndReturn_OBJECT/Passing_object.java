package OO10_PassingAndReturn_OBJECT;

class Accountant
{
	public void paysalary(Employee arg)
	{
		double sal=arg.salary;
		char grade=arg.grade;
		if(grade=='A')
			{
			System.out.println("old salary is-> "+sal);
			arg.salary=sal+sal*0.1;
			System.out.println("new salary is-> "+arg.salary);
			}
		else if(grade=='B')
		{
			System.out.println("old salary is-> "+sal);
			arg.salary=sal+sal*0.15;
			System.out.println("new salary is-> "+arg.salary);
		}
		else
		{
			System.out.println("old salary is-> "+sal);
			arg.salary=sal+sal*0.30;
			System.out.println("new salary is-> "+arg.salary);
		}
	}
}
class Employee
{
	int eid;
	String name;
	char grade;
	double salary;
	public Employee(int eid, String name, char grade, double salary)
	{
		super();
		this.eid = eid;
		this.name = name;
		this.grade = grade;
		this.salary = salary;
	}	
}
public class Passing_object 
{
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		Employee e1= new Employee(111, "ranjit", 'A',65400);
		Employee e2= new Employee(112, "sunil", 'B', 50000);
		Employee e3= new Employee(113, "sanga", 'A', 5500);
		Accountant a1=new Accountant();
		a1.paysalary(e1);
		a1.paysalary(e3);
		a1.paysalary(e2);

		System.out.println("program ends...");
	}

}
