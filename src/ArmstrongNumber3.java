import java.util.Scanner;

public class ArmstrongNumber3 {


		 public static void main(String[] args) {

		        int num = 1634, ogNum, remainder, finalValue = 0, h = 0;

		        ogNum = num;

		        for (;ogNum != 0; ogNum /= 10, ++h);

		        ogNum = num;

		        for (;ogNum != 0; ogNum /= 10)
		        {
		            remainder = ogNum % 10;
		            finalValue += Math.pow(remainder, h);
		        }

		        if(finalValue == num)
		            System.out.println(num + " is an Armstrong number.");
		        else
		            System.out.println(num + " is not an Armstrong number.");
		    }
		}