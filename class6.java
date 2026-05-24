/*6. Find the Maximum of Three Numbers
Create a class MaxFinder with a method findMax that returns the largest of three numbers.
Explanation: Enhances problem-solving using conditional statements. */

import java.util.*;

class MaxFinder
{
    int findMax(int a, int b, int c)
    {
        if(a >= b && a >= c)
        {
            return a;
        }
        else if(b >= a && b >= c)
        {
            return b;
        }
        else
        {
            return c;
        }
    }
}

public class class6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter three numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        MaxFinder mf = new MaxFinder();

        int max = mf.findMax(a, b, c);

        System.out.println("Maximum number is: " + max);
    }
}
