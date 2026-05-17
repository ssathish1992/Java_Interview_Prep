package L2_StringS;
//hashcode()&&toString()&&toEquals method are overrided in String class
//hashcode() will returns -> ascii values of string
//we are not changeing the original hashcode just showing the duplicate to print
//tostring() will return the object
//toEquals() will compare the object
public class String_Pools {
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		String s1="java";//const pool
		System.out.println("s1 hascode-> "+s1.hashCode()+" and s1 contains->"+s1);
		String s2="java";//const pool same object of s1
		System.out.println("s2 hascode-> "+s2.hashCode()+" and s2 contains->"+s2);
		
		String s3=new String("java");//new object created in non const pool
		System.out.println("s3 hascode-> "+s3.hashCode()+" and s3 contains->"+s3);
		String s4=new String("java");//new object created in non const pool
		System.out.println("s4 hascode-> "+s4.hashCode()+" and s4 contains->"+s4);
		
		System.out.println("s1==s2-> "+(s1==s2));
		System.out.println("s1==s3-> "+(s1==s3));
		System.out.println("s3==s4-> "+(s1==s4));		
		
		String refs2=s2;
		s2= s1+"j2ee";//new object is created in non const pool
		System.out.println("refs2==s2 -> "+(refs2==s2));//not same object
		
		String s5="j2ee";
		String s6=s1+s5;//if one reference is passed and concat object will create on non const pool
		String s7=s1+"j2ee";//created in non const pool
		System.out.println("s6==s7-> "+(s6==s7));
		
		String s8="java"+"j2ee";//created in const pool
		String s9 ="javaj2ee";
		System.out.println("s8==s9-> "+(s8==s9));
		System.out.println("s6==s8-> "+(s6==s8));
		System.out.println("s7==s8-> "+(s7==s8));
		
		System.out.println("program ends...");
	}

}
