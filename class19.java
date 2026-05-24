/*19.Find GCD of Two Numbers
Create a class GCDCalculator with a method findGCD to compute the greatest common divisor of two numbers.
Explanation: Introduces loops and mathematical relationships.*/
import java.util.*;

class GCDCalculator
{
    void findGCD(int a, int b)
    {
        int gcd = 1;

        for(int i = 1; i <= a && i <= b; i++)
        {
            if(a % i == 0 && b % i == 0)
            {
                gcd = i;
            }
        }

        System.out.println("GCD = " + gcd);
    }
}

public class class19
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        GCDCalculator g = new GCDCalculator();
        g.findGCD(a, b);
    }
}

