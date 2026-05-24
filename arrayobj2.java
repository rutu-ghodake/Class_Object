/*2.Calculate the Average of an Array
Write a class to create a method to calculate the average of elements in an integer array.
Explanation: Practice basic arithmetic operations and array traversal.*/
import java.util.*;
class Average
{
    int averagesum(int a[])
    {
        int sum = 0;

        for(int i = 0; i < a.length; i++)
        {
            sum = sum + a[i];   
        }

        int avg = sum / a.length; // calculate average
        return avg;
    }
}

public class arrayobj2
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the array size: ");
        int size = sc.nextInt();

        int a[] = new int[size];

        System.out.println("Enter the array elements:");
        for(int i = 0; i < a.length; i++)
        {
            a[i] = sc.nextInt();
        }

        Average avg = new Average();
        int result = avg.averagesum(a);

        System.out.println("Average = " + result);
    }
}
