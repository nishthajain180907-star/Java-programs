import java.util.Scanner;
public class Exp2
{
	public static void main(String args[])
	{
		System.out.print("\n\tEnter first number");
		int a = new Scanner(System.in).nextInt();

		System.out.print("\n\tEnter second number");
		int b = new Scanner(System.in).nextInt();
		
		System.out.print("\n\tThe numbers are " + a  + " and " + b);
		int res = a & b;
		System.out.print("\n\tbitwise and is "+ res);
		res = a | b;
		System.out.print("\n\tBitwise or is "+ res);
		res = a ^ b;
		System.out.print("\n\t Bitwise nor is "+ res);
			
	} 
}