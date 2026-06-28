import java.util.Scanner;
public class LoopOperations
{
	public static void main(String[] args)
	{
		System.out.print("\n\t 1)) Find N terms of Fibonacci series \n\t 2)) Find whether a number is Perfect or not \n\t 3)) Find whether a number is Strong or not \n\t 4)) Find HCF of two numbers \n\t 5)) Find LCM of two numbers ");
		System.out.print("\n\t\n Enter your option : ");
		int o = new Scanner(System.in).nextInt();
		if(o == 1)				 // Fibonacci
		{
			System.out.print("\n\t Enter the term till you want to print the series ");
			int a = new Scanner(System.in).nextInt();
			int b = 0;
			int c = 1;
			System.out.print("\n\t " + b + " , " + c + " , ");
			for(int i=3 ; i<=a ; i++)
			{
				int d = b + c;
				System.out.print(" " + d + " , ");
				b = c;
				c = d;
			
			}
		
		}		
		if(o == 2)				// Perfect
		{
			System.out.print("\n\t Enter your number : ");
			int n = new Scanner(System.in).nextInt();
			int k;
			int sum = 0;
			for(k=1 ; k<n ; k++)
			{
				if(n % k == 0)
				{
					sum += k ;
				}
				//System.out.print("\n\t The sum of all factors of the number is " + sum);
			}
			if(sum == n)
				{
					System.out.print("\n\n\t\t PERFECT NUMBER ");
				}
				else
				{
					System.out.print("\n\n\t\t NOT A PERFECT NUMBER ");
				}
				
		}
		
		if(o == 3)			// Strong
		{
			System.out.print("\n\t Enter your number ");
			int n = new Scanner(System.in).nextInt();
			int temp = n;
			int a = n;
			int b;
			int k , i , j ; 
 	 	 	int sum =0 , fac = 1;
			for(j=1 ; j<a ; j++)		
			{
				a /= 10;
				System.out.print("\t\t\t The number of digits are " + j);
			}
			for(k=1 ; k <= j ; k++)
			{
				b = temp%10;
				temp /= 10;
				System.out.print("\n\t The remaing digits are " + temp);
				System.out.print("\n\t The removed digit is " + b);
				System.out.print("\n\n");
				for(i=1 ; i<=b ; i++)
				{
					System.out.print("\t\t\t counter is " + i);
					fac *= i ;
					System.out.print("\n\t\t\t The factorial of " + b + " is " + fac);
				}
				sum += fac;
				fac = 1;
				System.out.print("\n\t The sum till now is " + sum);
			}
			System.out.print("\n\n\t\t The total sum of each digit's factorial is  " + sum);
			if(sum == n)		System.out.print("\n\n\t STRONG NUMBER ");
			else				System.out.print("\n\n\t\t NOT A STRONG NUMBER ");
		}
		if(o == 4)				// HCF
		{
			System.out.print("\t\t\t The HCF will be within 100 ");
			System.out.print("\n\t Enter your first number  : ");
			int a = new Scanner(System.in).nextInt();
			System.out.print("\n\t Enter your second number : ");
			int b = new Scanner(System.in).nextInt();
			
			int i;
			int max = -1;
			for(i=1 ; i<100 ; i++)
			{
				if(a%i==0 && b%i==0)
				{
					System.out.print("\n\n\t\t The CF is " + i);
					if(i > max)
					{
						max = i;
						System.out.print("\n\t\n Max factor till now is " + max);
					}
				}
			}
			System.out.print("\n\n\t\t The HCF is " + max);
		}
		if(o == 5)			// LCM
		{
			System.out.print("\n\t Enter your first number  : ");
			int a = new Scanner(System.in).nextInt();
			System.out.print("\n\t Enter your second number : ");
			int b = new Scanner(System.in).nextInt();
			
			int i;
			for(i=1 ; i<100 ; i++)
			{
				if(i%a==0 && i%b==0)
				{
					System.out.print("\n\n\t\t The CF is " + i);
					break ;
				}
			}
			System.out.print("\n\n\t\t The LCM is " + i);
		}
	}
}