package Assignment;
import java.util.Scanner;

public class Circumference_circle {
	public static void main(String[] args)
	{
		Scanner scn=new Scanner(System.in);
		int radius=scn.nextInt();
		double circumference;
		circumference=2*3.14*radius;
		System.out.println("radius of circle is :"+radius);
		System.out.println("circumference of circle is :"+circumference);
		
	}

}
