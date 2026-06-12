import java.util.Scanner;
public class Exp3
{
public static void main(String args[])
{
	System.out.print("\n\tEnter a three digit number");
	int n = new Scanner(System.in).nextInt();
	
	int a = n / 100;
	int b = (n % 100) / 10;
	int c = n % 10;
	
	System.out.print("\n\tFirst digit is " + a);
	System.out.print("\n\tSecond digit is " + b);
	System.out.print("\n\tThird digit is " + c);
	
}
}