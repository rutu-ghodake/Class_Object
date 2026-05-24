/*13.Find Power of a Number
Create a class PowerCalculator with a method power that calculates base raised to an exponent.
Explanation: Demonstrates looping or recursion.*/
import java.util.*;
class PowerCalculator
{
    void power(int base, int exp)
    {
        int result = 1;

        // Loop to multiply base exp times
        for(int i = 1; i <= exp; i++)
        {
            result = result * base;
        }

        System.out.println(base + " raised to " + exp + " is: " + result);
    }
}
public class class13
{

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Base: ");
        int base = sc.nextInt();

        System.out.print("Enter Exponent: ");
        int exp = sc.nextInt();

        PowerCalculator p = new PowerCalculator();
        p.power(base, exp);
    }
}
