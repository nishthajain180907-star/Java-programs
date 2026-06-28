import java.util.Scanner;
public class Array2
{
	public static void main(String[] args)
	{
		System.out.print("\n\t Enter any number of any digits ");
		int n = new Scanner(System.in).nextInt();				/// 1234
		
		int temp =0 ;
		temp = n;												// temp = 1234
		
		int b = 0 , count = 0;
		
		int i,k,j;
		for(k=1 ; k<10 ; k++)
		{
			b = n / 10;				// k=1 { b = 123 }	k=2 ( 12 ) k=3 { 1 } k=4 { 0 }
			n=n/10;
			if(b == 0)
			{ 
				count = k; 		// k=4  count =4 
				System.out.print("\n\t The no of digitd are " + count);
				break;
			}
		}
		int arr[] = null ;
		arr = new int[ count ];
		for(i=count ; i>0 ; i--)
		{
			arr[i-1] = temp%10;					// a[3] = 4 , i=3 { a[2] = 3}, i=2{a[1] = 2}
			temp /= 10;
		}
		System.out.print("\n\t  INDEX \t VALUES");
		for(j=0 ; j<count ; j++)
		{
			System.out.print("\n\t" + j + "\t " + arr[j]);			
		}
			
	}
}