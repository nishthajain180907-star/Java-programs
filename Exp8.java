import java.util.Scanner;
public class Exp8
{
	public static void main(String args[])
	{
		System.out.print("\n\t\t\t Select the option from below ");
		System.out.print("\n\t 1) Check Balance \n\t 2) Deposit Money \n\t 3) Withdraw Money \n");
		int o = new Scanner(System.in).nextInt();
		if(o == 1)
		{
			System.out.print("\n\t Your balance is rupees 5000/- ");
		}
		if(o == 2)
		{
			System.out.print("\n\t Enter the amount to be deposite ");
			int amount = new Scanner(System.in).nextInt();
			int total = amount + 5000;
			System.out.print("\n\t New total balance is " + total);
			
		}
		if(o == 3)
		{
			System.out.print("\n\t Enter the amount to be deposite ");
			int depo = new Scanner(System.in).nextInt();
			if(depo > 5000)
			{
				System.out.print("\n\t INSUFFICIENT BALANCE ");
			}
			else 
			{
				int total = 5000 - depo ;
				System.out.print("\n\t The remaining balance is " + total );
			}
		}
		
	}
}