import java.io.Console;
public class ProfitLoss 
{
	public static void main(String args[])
	{
		Console con = System.console();
		
		System.out.print("\n\t Enter the cost price and selling price of products ");
		System.out.print("\n\t Product 1--> Cost price : ");
		float a = Float.parseFloat(con.readLine());
		System.out.print("\t Product 1--> Selling price : ");
		float b = Float.parseFloat(con.readLine());
		
		System.out.print("\n\t Product 2--> Cost price : ");
		float c = Float.parseFloat(con.readLine());
		System.out.print("\t Product 2--> Selling price : ");
		float d = Float.parseFloat(con.readLine());
		
		System.out.print("\n\t Product 3--> Cost price : ");
		float e = Float.parseFloat(con.readLine());
		System.out.print("\t Product 3--> Selling price : ");
		float f = Float.parseFloat(con.readLine());
		
		System.out.print("\n\t Product 4--> Cost price : ");
		float g = Float.parseFloat(con.readLine());
		System.out.print("\t Product 4--> Selling price : ");
		float h = Float.parseFloat(con.readLine());
		
		float totalCP = a + c + e + g ;
		float totalSP = b + d + f + h ;
		
		System.out.print("\n\t\n\t The total cost price of all products is    " + totalCP);
		System.out.print("\n\t\n\t The total selling price of all products is " + totalSP);
		
		if(totalCP < totalSP)
		{
			float profit = totalSP - totalCP ;
			float per = (profit/totalCP)*100;
			System.out.print("\n\t The amount of profit is " + profit);
			System.out.print("\n\t The percentage of profit is " + per + "%");
			
		}
		else
		{
			float loss = totalCP - totalSP ;
			float per = (loss/totalCP)*100;
			System.out.print("\n\t The amount of loss is " + loss);
			System.out.print("\n\t The percentage of loss is " + per + "%");
			
		}
		
	}
}