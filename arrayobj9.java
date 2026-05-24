/*9.Check if an Array is Sorted
Write a class to implement a method to check whether an integer array is sorted in ascending order.
Explanation: Understand conditions and comparisons in loops.*/
import java.util.*;

class sortedArray
{
    void arraysorting(int a[])
    {
        boolean sorted = true;

        for(int i = 0; i < a.length - 1; i++)
        {
            if(a[i] > a[i + 1])
            {
                sorted = false;
                break;
            }
        }

        if(sorted)
		{
            System.out.println("Array is sorted in ascending order");
		}
        else
		{
            System.out.println("Array is NOT sorted");
		}
    }
}

public class arrayobj9
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int a[] = new int[sc.nextInt()];

        System.out.println("Enter the array elements:");
        for(int i = 0; i < a.length; i++)
        {
            a[i] = sc.nextInt();
        }

        sortedArray s = new sortedArray();
        s.arraysorting(a);  
    }
}
