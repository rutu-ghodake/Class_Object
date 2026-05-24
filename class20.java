/*20.Calculate Sum of 1 to Nth Natural Numbers
Create a class NaturalNumberSum with a method calculateSum that computes the sum of the 1 to Nth natural numbers.
Explanation: Reinforces loops and arithmetic series formula.*/
import java.util.*;
class NaturalNumberSum
{
    void calculateSum(int num)
    {
        int sum = 0;

        for(int i = 1; i <= num; i++)
        {
            sum = sum + i;
        }

        System.out.println("Sum of 1 to " + num + " natural numbers = " + sum);
    }
}

public class class20
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int num = sc.nextInt();

        NaturalNumberSum n= new NaturalNumberSum();
        n.calculateSum(num);
    }
}
