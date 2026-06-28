import java.io.Console;
public class RoomBooking 
{
	public static void main(String args[])
	{
		Console con = System.console();
		System.out.print("\n\t\t\t WELCOME TO OUR HOTEL ");
		System.out.print("\n\t Please select the room type ");
		System.out.print("\n\t\t 1)Standard 2000/- \n\t\t 2)Deluxe 3500/- \n\t\t 3)Suite 6000/- ");
		int o = Integer.parseInt(con.readLine());
		System.out.print("\n\n\t Please enter the number of days you will be staying ");
		int n = Integer.parseInt(con.readLine());
		int bill = 0;
		if(o == 1)
		{
			bill = n * 2000 ;
		}
		else if(o == 2)
		{
			bill = n * 3500 ;
		}
		else if(o == 3)
		{
			bill = n * 6000 ;
		}
		System.out.print("\n\t\t Your bill amount is " + bill);
		if(n > 5)
		{
			int dis = (bill *10)/100;
			int finalBill = bill - dis ;
			System.out.print("\n\t Since your duration of wisit was more then 5 days \n\t\t The total bill is " + finalBill);
			
		}
		
	}
}