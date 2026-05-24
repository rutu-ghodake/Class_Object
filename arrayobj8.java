/*8.Shift Array Elements to the Left
Write a class to create a method to shift all elements in an array one position to the left.
Explanation: Work with array indexes and element reassignment*/
import java.util.*;

class LeftShiftArray
{
    void leftShift(int arr[])
    {
        int first = arr[0];   // store first element

        // Shift elements to the left
        for(int i = 0; i < arr.length - 1; i++)
        {
            arr[i] = arr[i + 1];
        }

        // Last position gets the first element
        arr[arr.length - 1] = first;

        // Print result
        System.out.println("Array after left shift:");
        for(int x : arr)
        {
            System.out.print(x + " ");
        }
    }
}
public class arrayobj8
{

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

        LeftShiftArray l = new LeftShiftArray();
        l.leftShift(arr);
    }
}
