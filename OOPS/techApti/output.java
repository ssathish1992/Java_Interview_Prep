package techApti;

import java.util.Scanner;

public class output {

	public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("================================");
        for(int i=0;i<3;i++)
        {
            String s1=sc.next();
            int x=sc.nextInt();
            //Complete this line
            
            String s2 = Integer.toString(x);
            int y=s1.length();
            int z=s2.length();
            
            
             System.out.print(s1);
             
            for(int j=0;j<15-y;j++)
            {
              System.out.print(" ");  
            }
            
            while(z!=3)
            {System.out.print("0");
            z++;
            }
            
             System.out.print(s2);
            
            System.out.println();
        

}
System.out.println("================================");
}
}
