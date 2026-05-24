/*Q4.WAP to create  class name as Rev with two functions 
void setValue(): this function is used for accept number 
void showRev(): this function is used for reverse the number*/
import java.util.*;
class Rev
{  
	int num;
	void setValue(int n)
	{
		num=n;
	}
	void showRev()
	{
		int rev=0;
		while(num>0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		System.out.println("Reverse number:"+rev);
	}
}
public class pojo4
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the numbers:");
		int num=sc.nextInt();
		
		Rev r=new Rev();
		r.setValue(num);
		r.showRev();
	}
}
