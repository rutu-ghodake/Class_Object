/*3.Compare Two Numbers
Create a class NumberComparison with a method compare that checks if two numbers are equal, greater, or less.
Explanation: Introduces conditional statements in a method.*/
import java.util.*;
class NumberComparison
{
	void compare(int a,int b)
	{
		if(a==b)
		{
			System.out.println("Two numbers are equal");
		}
		else if(a>b)
		{
			System.out.println("a is greater");
		}
		else
		{
			System.out.println(" a is less:");
		}
	}
}
public class class3
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the two number:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		NumberComparison n=new NumberComparison();
		n.compare(a,b);
	}
}
