import java.util.Scanner;
public class Array1
{
	public static void main(String[] args)
	{
		int a[];
		System.out.print("\n\t Enter number of elements for array");
		int asize = new Scanner(System.in).nextInt();
		a = new int[asize];
		for(int k=0 ; k<asize ; k++)
		{
			System.out.print("\n Enter your " + (k+1) + " element : ");
			a[k] = new Scanner(System.in).nextInt();
		}
		System.out.print("\n\t\t DISPLAY ");
		System.out.print("\n INDEX\t VARIABLE");
		for(int i=0 ; i<asize ; i++)
		{
			System.out.print("\n\t" + i + "\t" + a[i]);
		}
	}
}