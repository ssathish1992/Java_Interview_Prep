package O7_A_Composition;

import java.util.Scanner;

public class Sample 
{
    static Scanner scn = new Scanner(System.in);
	static String mftr;
	static double power;
	static String engtype;
	
	static Engine e;
	static	double price;
	static	String brand;
	static	String color;
	static	String model;
	static int noeng=1;static int nocar=1;
	public static void getEngineDetails()
	{
		System.out.println("enter eng details of engine :"+noeng);
		System.out.println("enter the manufacture of engine->");
		mftr=scn.next();
		System.out.println("enter the power of engine->");
		power=scn.nextDouble();
		System.out.println("enter the engtype of engine->");
		engtype=scn.next();	
		noeng++;
	}
	public static void getCarDetails()
	{
		System.out.println("enter car details of car :"+nocar);
		System.out.println("enter the price of the car->");
		price=scn.nextDouble();
		System.out.println("enter the brand of the car->");
		brand=scn.next();
		System.out.println("enter the color of the car-> ");
		color=scn.next();
		System.out.println("enter the model of the car-> ");
		model=scn.next();
		nocar++;
	}
	public static car addCar()
	{
		getEngineDetails();
		Engine e1= new Engine(mftr, power, engtype);
		getCarDetails();
		car c1=new car(e1, price, brand, color, model);
		return c1;
	}

	public static void main(String [] a)
	{
		System.out.println("how many cars you need to add");
		int cars=scn.nextInt();
		car c[]=new car[cars];
		for (int i = 0; i < cars; i++) 
		{	
			c[i]=addCar();
		}
		System.out.println("enter which car details you want");
		int choice=scn.nextInt();
		Example.displaydetails(c[choice-1]);
		}
	
}
