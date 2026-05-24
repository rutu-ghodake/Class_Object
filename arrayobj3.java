/*3.Count Even and Odd Numbers in an Array
Write a class to implement a method to count how many numbers are even and odd in an integer array.
Explanation: Learn conditional checks and iteration in arrays.*/
import java.util.*;
class evenodd_count
{
	void evenodd(int a[])
	{
		int evencount=0;
		int oddcount=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2==0)
			{
				evencount++;
			}
			else
			{
				oddcount++;
			}
		}
		System.out.println("Evencount:"+evencount);
		System.out.println("oddcount:"+oddcount);
	}
}
public class arrayobj3
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the array size: ");
        int size = sc.nextInt();

        int a[] = new int[size];

        System.out.println("Enter the array elements:");
        for(int i = 0; i < a.length; i++)
        {
            a[i] = sc.nextInt();
        }

        evenodd_count evod = new evenodd_count();
        evod.evenodd(a);
    }
}
