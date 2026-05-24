/*1.Find the Maximum Value in an Array
Write a class with a method to find and return the maximum value in an integer array.
Explanation: Learn how to traverse an array and find the largest element using methods.*/
import java.util.*;
class Maximum
{
    int findMax(int arr[])
    {
        int max = arr[0];   // assume first element is max

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > max)
            {
                max = arr[i];
            }
        }

        return max;
    }
}

public class arrayobj1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter " + n + " elements:");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        Maximum m = new Maximum();
        int max = m.findMax(arr);

        System.out.println("Maximum value in array = " + max);
    }
}
