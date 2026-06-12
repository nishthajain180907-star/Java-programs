import java.util.Scanner;
public class Exp9
{
	public static void main(String args[])
	{
		System.out.print("\n\t Enter your basic salary ");
		int s = new Scanner(System.in).nextInt();
		System.out.print("\n\t Your salary is " + s);
		int hra = (s*20)/100;
		int da = (s*10)/100;
		int pf = ( s*12)/100;
		
		int gs = s + hra + da - pf ;
		System.out.print("\n\t The net salary is : " + s);
		System.out.print("\n\t The HRA added is " + hra);
		System.out.print("\n\t The DA added is " + da);
		System.out.print("\n\t The PF deducted is " + pf);
		System.out.print("\n\t\t\t\n The gross salary to be recieved is " + gs);
		
	}
}