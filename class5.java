/*5. 5. Calculate Simple Interest
Create a class SimpleInterest with a method calculate that computes simple interest given principal, rate, and time.
Explanation: Demonstrates mathematical formula implementation.*/

import java.util.*;

class SimpleInterest
{
    void calculate(int p, float r, int t)
    {
        float si = (p * r * t) / 100;
        System.out.println("Simple Interest = " + si);
    }
}

public class class5
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Principal amount:");
        int p = sc.nextInt();

        System.out.println("Enter Rate of interest:");
        float r = sc.nextFloat();

        System.out.println("Enter Time:");
        int t = sc.nextInt();

        SimpleInterest s = new SimpleInterest();

        s.calculate(p, r, t);
    }
}
