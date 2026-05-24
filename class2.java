/*2.Implement a Calculator
Create a class Calculator with methods add, subtract, multiply, and divide for two numbers. Call them from the main method and print results.
Explanation: Teaches basic arithmetic operations using methods.*/
import java.util.*;
class Calculator
{
	void add(int a,int b)
	{
		int result=a+b;
		System.out.println("Add:"+result);
	}
	void sub(int a,int b)
	{
		int result=a-b;
		System.out.println("sub:"+result);
	}
	void mul(int a,int b)
	{
		int result=a*b;
		System.out.println("mul:"+result);
	}
	void div(int a,int b)
	{
		int result=a/b;
		System.out.println("div:"+result);
	}
	
}

public class class2
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the two number:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		Calculator c=new Calculator();
		c.add(a, b);
        c.sub(a, b);
        c.mul(a, b);
        c.div(a, b);
	}
}

