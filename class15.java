/*15.Swap Two Numbers
Create a class Swapper with a method swap that swaps the values of two numbers without using a third variable.
Explanation: Covers mathematical operations for swapping.*/
import java.util.*;
class Swapper
{
	void swap(int a,int b)
	{
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("After swaping a:"+a);
		System.out.println("After swaping b:"+b);
	}
}
public class class15
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value of a");
		int a=sc.nextInt();
		System.out.println("Enter the value of b");
		int b=sc.nextInt();
		Swapper s=new Swapper();
		s.swap(a,b);
	}
}
