/*10.Merge Two Integer Arrays
Write a class to write a method to merge two integer arrays into a single array.
Explanation: Practice combining arrays and managing their sizes.*/
import java.util.*;
class mergeArray
{
	void arraymerge(int a[], int b[])
{
    int c[] = new int[a.length + b.length];

    // copy array a
    for(int i=0; i<a.length; i++)
    {
        c[i] = a[i];
    }

    // copy array b
    for(int i=0; i<b.length; i++)
    {
        c[a.length + i] = b[i];
    }

    // print merged array
    System.out.println("Merged Array:");
    for(int i=0; i<c.length; i++)
    {
        System.out.print(c[i] + " ");
    }
}

}
public class arrayobj10
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter first array size:");
		int a[]=new int[sc.nextInt()];
		System.out.println("Enter second array size:");
		int b[]=new int[sc.nextInt()];
		System.out.println("Enter first array element:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter second array element:");
		for(int i=0;i<b.length;i++)
		{
			b[i]=sc.nextInt();
		}
		mergeArray m=new mergeArray();
		m.arraymerge(a,b);
	}
}
