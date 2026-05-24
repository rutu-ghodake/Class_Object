/*8.Find Square of a Number
Create a class SquareFinder with a method square that calculates the square of a number.
Explanation: Covers single-parameter logic in methods.*/
import java.util.*;
class SquareFinder
{
	void square(int a)
	{
		int result=a*a;
		System.out.println("Square:"+result);
	}
}
public class class8
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int a=sc.nextInt();
		SquareFinder s=new SquareFinder();
		s.square(a);
	}
}
