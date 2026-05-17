package O8_B_Method_Overriding;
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
public class Hirearchy 
{
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		Animal a=new Animal();
		a.sound();
		System.out.println("called using Animal object");
		Dog d=new Dog();
		d.sound();
		System.out.println("called using Dog object");
		Snake s=new Snake();
		s.sound();
		System.out.println("called using Snake object");
		Cat c=new Cat();
		c.sound();
		System.out.println("called using Cat object");
		
		System.out.println("program ends...");
	}

}
