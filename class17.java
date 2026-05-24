/*17.Calculate Sum of Digits
Create a class DigitSumCalculator with a method calculateSum that computes the sum of digits of a number.
Explanation: Practices loops for digit extraction.*/
import java.util.*;

class DigitSumCalculator
{
    void calculateSum(int num)
    {
        int sum = 0;

        while(num > 0)
        {
            int digit = num % 10; // extract last digit
            sum = sum + digit;    // add to sum
            num = num / 10;       // remove last digit
        }

        System.out.println("Sum of digits = " + sum);
    }
}

public class class17
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        DigitSumCalculator d = new DigitSumCalculator();
        d.calculateSum(num);
    }
}

