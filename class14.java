/*14.Check for Prime Numbers
Create a class PrimeChecker with a method isPrime to check if a number is prime.
Explanation: Introduces number theory logic.*/
import java.util.*;
class PrimeChecker
{
	void isPrime(int num)
	{
		int count=0;
		for(int i=1; i<=num;i++)
		{
			if(num%i==0)
			{
				count++;
			}
		}
		if(count==2)
		{
			System.out.println("isPrime number");
		}
		else 
		{
			System.out.println("isNotPrime number");
		}
	}
}
public class class14
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int num=sc.nextInt();
		PrimeChecker p=new PrimeChecker();
		p.isPrime(num);
	}
}
