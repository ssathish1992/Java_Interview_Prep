package ExecutionMock;
import java.util.Scanner;

public class Matrix_multiply {
	 static Scanner s= new Scanner(System.in);
	public static int[][] multiply(int a[][],int b[][])
	{
		int mul[][]=new int[a.length][b[0].length];
		for (int i = 0; i < a.length; i++) 
		{
			for (int j = 0; j < b[i].length; j++)
			{
				mul[i][j]=0;
				for (int k = 0; k < b[i].length; k++) 
				{
					mul[i][j]=mul[i][j]+(a[j][k]*b[k][j]);
				}
			}
		}
		return mul;
	}
	
		public static void main(String[] args) 
		{
			System.out.println("enter the number of rows and columns for matrix 1");
			int n=s.nextInt();
			int m=s.nextInt();
			int a[][]= new int[n][m];
			read(a);
			disp(a);
			System.out.println(a.length+"  "+a[1].length);
			System.out.println("enter the number of rows and columns for matrix 2");
			int n2=s.nextInt();
			int m2=s.nextInt();
			int a2[][]= new int[n2][m2];
			read(a2);
			disp(a2);
			int mul[][] =multiply(a, a2);
			System.out.println("multiplied array is");
			disp(mul);
			
	}
		public static void read(int a[][])
		{
			System.out.println("enter array elements ");
			for (int i = 0; i < a.length; i++) 
			{
				for (int j = 0; j < a[i].length; j++)
				{
					a[i][j]=s.nextInt();
				}
			}
		}
		public static void disp(int a[][])
		{
			for (int i = 0; i < a.length; i++) {
				for (int j = 0; j < a[j].length; j++) {
					System.out.print(a[i][j]+" ");
				}
				System.out.println();
			}
		}


}
