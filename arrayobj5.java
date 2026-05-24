/*5.Find Duplicates in an Array
Write a class to create a method to identify and display duplicate elements in an integer array.
Explanation: Practice nested loops to compare elements.*/
import java.util.*;
class DuplicateFinder
{
    void findDuplicates(int a[])
    {
        System.out.println("Duplicate elements:");

        boolean found = false;

        for(int i = 0; i < a.length; i++)
        {
            for(int j = i + 1; j < a.length; j++)
            {
                if(a[i] == a[j])
                {
                    System.out.println(a[i]);
                    found = true;
                    break;  
                }
            }
        }

        if(!found)
        {
            System.out.println("No duplicates found.");
        }
    }
}

public class arrayobj5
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

        DuplicateFinder d = new DuplicateFinder();
        d.findDuplicates(a);
    }
}
