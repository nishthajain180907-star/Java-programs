import java.io.Console;
public class ArmStrong
{
	public static void main(String[] args)
	{
		Console con = System.console();
		System.out.print("\n\t Enter your number ");
		int a = Integer.parseInt(con.readLine());
		int i;
		int temp = a;
		int x = a;
		for(i=1;i<a;i++)
		{
			a /= 10;
			
			
		}
		System.out.print("\n\t The number od digits are " + i);
		int k;
		int b;
		int sum = 0;
		for(k=1;k<=i;k++)
		{
			b = temp % 10;
			System.out.print("\n\t one of the digit is " + b);
			temp /= 10;
			sum += Math.pow(b,i);
			System.out.print("\n\t The sum is " + sum);
		}
		
		if(sum == x)
		{
			System.out.print("\n\t The number is an armstrong number ");
		}
		else 
		{
			System.out.print("\n\t Not an armstrong number ");
		}
		
		
	}
}