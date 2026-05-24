/*Q16. Binary search in a sorted array
Your Task
You have to create class name as BinarySearch with two methods 
void setArray(int a[]): this function is used for accept array as parameter 
int getIndex(int key): this function accepts a key for search and return index of search element and
returns -1 when the element is not found and show the element at function calling point using index if
index is not -1*/
import java.util.*;
class BinarySearch
{
    int a[];

    void setArray(int a[])
    {
        this.a = a;
    }

    int getIndex(int key)
    {
        int low = 0;
        int high = a.length - 1;

        while(low <= high)
        {
            int mid = (low + high) / 2;

            if(a[mid] == key)
            {
                return mid;   
            }
            else if(a[mid] < key)
            {
                low = mid + 1;  
            }
            else
            {
                high = mid - 1;  
            }
        }
        return -1;  
    }
}

public class pojo16
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter " + n + " sorted elements:");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        BinarySearch bs= new BinarySearch();
        bs.setArray(arr);

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        int index = bs.getIndex(key);

        if(index != -1)
		{
            System.out.println("Element found at index: " + index);
		}
        else
		{
            System.out.println("Element not found!");
		}
    }
}

