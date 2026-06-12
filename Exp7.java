import java.util.Scanner;
public class Exp7
{
	public static void main(String srgs[])
	{
		System.out.print("\n\n\t Enter the amount of units consumed ");
		int u = new Scanner(System.in).nextInt();
		int charge = 0;
		
		if(u <= 100 && u > 0)
		{
			charge = u * 5;
		}
		else if(u <=300 && u > 100)
		{
			charge = ((100 * 5) + ((u-100)*7));
		}
		else if(u >= 300)
		{
			charge = ((100*5)+(200*7)+((u-300)*10));
		}
		
		System.out.print("\n\t The bill is rupee " + charge);
		
		
	}
}