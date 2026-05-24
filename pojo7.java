/*Q7.WAP to create class name as Prime with two functions 
void setValue(int no): this function is used for accept number as parameter 
void checkPrime(): this function can check number is prime or not*/
import java.util.*;
class prime
{
	int num;
	void setValue(int n)
	{
		num=n;
	}
	void checkPrime()
	{
		int count=0;
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
			{
				count++;
			}
		}
		if(count==2)
		{
			System.out.println(num + "Number is prime");
		}
		else
		{
			System.out.println(num + "number is not prime");
		}
	}
} 
public class pojo7
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int num=sc.nextInt();
		
		prime p=new prime();
		p.setValue(num);
		p.checkPrime();
	}
}
