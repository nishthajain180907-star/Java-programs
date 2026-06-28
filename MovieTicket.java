import java.util.Scanner;
public class MovieTicket
{
	public static void main(String args[])
	{
		System.out.print("\n\t\t Welcome to movie ticket booking both \n\t Please enter your age : ");
		int age = new Scanner(System.in).nextInt();
		// If age<12 --> 50% discount and if age>= 60 --> 30% discount  otherwise the fair is 200/-
		int d = 0;
		if(age < 12)
		{
			d = (200*50)/100;
		}
		else if( age >= 60)
		{
			d = (200*30)/100;
		}
		else 
		{
			d = 0;
		}
		int price = 200 - d;
		System.out.print("\n\t The amount to be paid is " + price);
	}
}