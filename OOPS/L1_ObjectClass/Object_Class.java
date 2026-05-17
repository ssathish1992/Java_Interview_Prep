package L1_ObjectClass;
//hashcode() will returns -> the original hashcode of the object
//every object have their own and differnt hashcode
//tostring() will return the String representation
//toEquals() will compare the hashcode
public class Object_Class {
	public static void main(String[] args) 
	{
		Object_Class obc1= new Object_Class();
		System.out.println("hashcode obc1 -> "+obc1.hashCode());
		System.out.println("string representation ->"+obc1.toString());
		System.out.println(obc1);//compiler write implicitily to string()
		Object_Class obc2= obc1;
		System.out.println("hashcode obc2 -> "+obc2.hashCode());
		Object_Class obc3= new Object_Class();
		System.out.println("hashcode obc3 -> "+obc3.hashCode());
		System.out.println(obc1.equals(obc2));//compare hascodes
		System.out.println(obc1==obc2);
		System.out.println(obc1.equals(obc3));
		System.out.println(obc1==obc3);
	}

}
