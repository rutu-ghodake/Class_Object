/*Q3.WAP to create class name as Factorial with two functions 
void setNum(): this function can accept number as parameter 
void showFactorial(): this function is used for calculate factorial of number and  display it*/
import java.util.*;
class factorial
{
	int num;
	void setNum(int n)
	{
		num=n;
	}
	void showFactorial()
	{
		int fact=1;
		
		for(int i=1;i<=num;i++)
		{
			fact=fact*i;
		}
		System.out.println("Factorial of number is:"+fact);
	}
}
public class pojo3
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number:");
		int num=sc.nextInt();
		
		factorial f=new factorial();
		f.setNum(num);
		f.showFactorial();
	}
}
