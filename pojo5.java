/*Q5.WAP to create class name as Perfect with two methods 
void setNum(int no): this function can accept number as parameter 
void findPerfect(): this function can check number is perfect or not*/
import java.util.*;
class perfect
{	
	int num;
	void setNum(int n)
	{
		num=n;
	}
	void findPerfect()
	{
		 int sum = 0;

        for(int i = 1; i < num; i++)
        {
            if(num % i == 0)
            {
                sum = sum + i;
            }
        }

        if(sum == num)
        {
            System.out.println(num + " is a Perfect Number");
        }
        else
        {
            System.out.println(num + " is NOT a Perfect Number");
        }
	}
}
public class pojo5
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int num=sc.nextInt();
		
		perfect p=new perfect();
		p.setNum(num);
		p.findPerfect();
	}
}

