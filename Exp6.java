import java.util.Scanner;
public class Exp6
{
	public static void main(String args[])
	{
		System.out.print("\n\n\n\t\t Please enter your marks recieved in specific subjects :\n");
		System.out.print("\n\t Mathematics : ");
		int m = new Scanner(System.in).nextInt();
		System.out.print("\n\t Physics : ");
		int p = new Scanner(System.in).nextInt();
		System.out.print("\n\t Chemistry : ");
		int c = new Scanner(System.in).nextInt();
		if(m >= 35 && p >= 35 && c >= 35)
		{
			int total = (m + p + c);
			int per = total/3;
			
			System.out.printf("\n\t Total marks are %d out of 300 ",total);
			System.out.print("\n\t Your percentage is "+ per);
			
			
			if(per >= 90)
			{
				System.out.print("\n\t Congratulations..!!  You have achieved A+ grade ");
				
			}
			else if(per >= 75 && per <= 89)
			{
				System.out.print("\n\tCongratulation..!!  You have achieved A grade ");
				
			}
			else if(per >= 60 && per <= 74)
			{
				System.out.print("\n\tCongratulation..!!  You have achieved B grade ");
				
			}
			else if(per >= 40 && per <= 59)
			{
				System.out.print("\n\tCongratulation..!!  You have achieved C grade ");
				
			}
			else if(per <= 40)
			{
				System.out.print("\n\tCongratulation..!!  You have achieved F grade ");
				
			}
		}
		else 
		{
			System.out.print("\n\t FAIL....!!!!");
			
		}
		
		
	}
}