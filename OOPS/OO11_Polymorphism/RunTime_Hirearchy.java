package OO11_Polymorphism;

class Animal
{
	void sound()
	{
		System.out.println("animals make sound");
	}
}
class Dog extends Animal
{
	void sound()
	{
		System.out.println("bow bow bow");
	}
}
class Snake extends Animal
{
	void sound()
	{
		System.out.println("issss issss issss");
	}
}
class Cat extends Animal
{
	void sound()
	{
		System.out.println("meow meow meeow");
	}
}
public class RunTime_Hirearchy 
{
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		Animal d=new Dog();
		d.sound();
		System.out.println("called using animal(upcasted) from Dog object");
		Animal s=new Snake();
		s.sound();
		System.out.println("called using animal(upcasted) from Snake object");
		Animal c=new Cat();
		c.sound();
		System.out.println("called using animal(upcasted) from Cat object");
		
		System.out.println("program ends...");
	}

}