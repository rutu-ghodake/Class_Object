/*4.Reverse an Array
Write a class to write a method to reverse the elements of an integer array.
Explanation: Work with array indexing and swapping.*/
import java.util.*;
class ReverseArray
{
    void reverse(int a[])
    {
        int start = 0;
        int end = a.length - 1;

        while(start < end)
        {
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;

            start++;
            end--;
        }

        System.out.println("Reversed Array:");
        for(int i = 0; i < a.length; i++)
        {
            System.out.print(a[i] + " ");
        }
    }
}

public class arrayobj4
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = sc.nextInt();

        int a[] = new int[size];

        System.out.println("Enter array elements:");
        for(int i = 0; i < a.length; i++)
        {
            a[i] = sc.nextInt();
        }

        ReverseArray r= new ReverseArray();
        r.reverse(a);
    }
}

