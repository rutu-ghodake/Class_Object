/*16.Generate Multiplication Table
Create a class MultiplicationTable with a method printTable to print the table of a given number.
Explanation: Explains nested loops and formatted printing.*/
import java.util.*;
class MultiplicationTable
{
	void printTable(int num)
	{
		for(int i=1;i<=10;i++)
		{
			int result=num*i;
			System.out.println("MultiplicationTable :"+result);
		}
	}
}
public class class16
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		 
	    MultiplicationTable m=new MultiplicationTable();
		m.printTable(num);
	}
}