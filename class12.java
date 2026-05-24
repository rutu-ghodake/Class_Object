/*12. Find Factorial of a Number
 Create a class FactorialCalculator with a method findFactorial
 to compute the factorial of a number.*/
import java.util.*;
class FactorialCalculator
{
    void findFactorial(int n)
    {
        int fact = 1;

        for(int i = 1; i <= n; i++)
        {
            fact = fact * i;
        }

        System.out.println("Factorial = " + fact);
    }
}

public class class12
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        FactorialCalculator f = new FactorialCalculator();
        f.findFactorial(num);
    }
}
