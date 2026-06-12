import java.util.Scanner;
public class Exp4
{
	public static void main(String args[])
	{
		System.out.print("\n\t\nEnter a four digit number");
		int n = new Scanner(System.in).nextInt();
		
		int a = n / 1000;
		int b = (n % 1000) / 100;
		int c = (n % 100) / 10;
		int d = n%10;
		
		System.out.print("\n\tFirst digit is " + a);
		System.out.print("\n\tSecond digit is " + b);
		System.out.print("\n\tThird digit is " + c);
		System.out.print("\n\tFourth digit is " + d);
		
		System.out.print("\n\t To find specific operated results ");
		System.out.print("\n\n\t\t1) To find the sum of all numbers \n\t\t2) To find the greatest amoung four \n\t\t3) To find the multiple product of all\n ");
		System.out.print("\n\tEnter which numer of operator you want : ");
		int o = new Scanner(System.in).nextInt();
		
		if(o == 1)
		{
			int res = a + b + c + d;
			System.out.print("\n\t\tThe sum of all digits in a numbers is " + res);
		}
		if(o == 2)
		{
			if(a > b && a > c && a > d)
			{
				System.out.print("\n\t The greatest is " + a);
			}
			if(b > a && b > c && b > d)
			{
				System.out.print("\n\t The greatest is " + b);
			}
			if(c > a && c > b && c > d)
			{
				System.out.print("\n\t The greatest is " + c);
			}
			if(d > a && d > b && d > c)
			{
				System.out.print("\n\t The greatest is " + d);
			}
		}
		if(o == 3)
		{
			int res = (a*b*c*d);
			System.out.print("\n\t The multiplicative product is " + res);
		}
		
	}
}