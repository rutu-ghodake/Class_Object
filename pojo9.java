/*Q9.WAP to create class name as Fibo with two functions 
void setLimit(int limit): this function is used for set the limit for fibonacci series 
void checkFibo(): this function can print the fibonacci series*/
import java.util.*;

class Fibo 
{
    int limit;
	
    void setLimit(int limit)
	{
        this.limit = limit;
    }

    // Function to print Fibonacci series up to the limit
    void checkFibo() 
	{
        int a = 0, b = 1;
        System.out.print("Fibonacci series up to " + limit + ": ");
        for (int i = 0; i < limit; i++)
		{
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }
}

public class pojo9
 {
    public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
        Fibo fib = new Fibo();

        System.out.print("Enter the limit for Fibonacci series: ");
        int n = sc.nextInt();

        fib.setLimit(n);
        fib.checkFibo();
    }
}
 
























