/*11.Reverse a Number
Create a class NumberReverser with a method reverse that reverses a given integer number.
Explanation: Covers basic loops for number manipulation.*/
import java.util.*;

class NumberReverser
{
    void reverseNumber(int n)
    {
        int rev = 0;

        while(n > 0)
        {
            int digit = n % 10;     // extract last digit
            rev = rev * 10 + digit; // build reversed number
            n = n / 10;             // remove last digit
        }

        System.out.println("Reversed Number = " + rev);
    }
}

public class class11
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        NumberReverser n = new NumberReverser();
        n.reverseNumber(num);
    }
}

