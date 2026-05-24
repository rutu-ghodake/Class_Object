/*Q10.WAP to create class name as FindMax with two functions 
void setValue(int …x): this function accept infinite parameter from calling
int  getMax(): this function can find the value from the function and return it.*/
import java.util.*;
class FindMax
{	
	int a[];
	void setValue(int...x)
	{
		a=x;
	}
	int  getMax()
	{
		int max=a[0];
		for(int i=0;i<a.length;i++)
		{
			if(max<a[i])
			{
				max=a[i];
			}
		}
		return max;
	}
}
public class pojo10
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int a[]=new int[sc.nextInt()];
		System.out.println("Enter array element:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		FindMax f=new FindMax();
		f.setValue(a);
		System.out.println("max:"+f.getMax());
		
	}
}
