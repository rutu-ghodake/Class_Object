/*7.Find the Second Largest Element in an Array
Write a class to write a method to find the second largest element in an integer array.
Explanation: Practice logic building and conditional checks.*/
import java.util.*;

class SecondLargestFinder
{
    void secondLargest(int arr[])
    {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        
        for(int i = 0; i < arr.length; i++)
        {
           
            if(arr[i] > max)
            {
                secondMax = max;   
                max = arr[i];      
            }
            else if(arr[i] > secondMax && arr[i] != max)
            {
                secondMax = arr[i];
            }
        }

        System.out.println("Second Largest Element: " + secondMax);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        
        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        SecondLargestFinder s= new SecondLargestFinder();
        s.secondLargest(arr);
    }
}
