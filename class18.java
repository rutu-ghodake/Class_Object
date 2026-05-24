/*18.Check Leap Year
Create a class LeapYearChecker with a method isLeapYear to check if a year is a leap year.
Explanation: Implements logical conditions for leap year calculation.*/
import java.util.*;
class LeapYearChecker
{
	void isLeapYear(int num)
	{
		if(num%4==0)
		{
			System.out.println(" Leap year");
		}
		else
		{
			System.out.println("not leap year");
		}
	}
}
public class class18
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int num=sc.nextInt();
		LeapYearChecker l=new LeapYearChecker();
		l.isLeapYear(num);
	}
}
