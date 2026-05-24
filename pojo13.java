/*Q13.WAP to create class name as Search with two functions 
boolean isPresent(int  key,int …value): this function can search the key present in an
array or not if present returns true otherwise return false.*/
import java.util.*;
class Search
{
    boolean isPresent(int key, int... value)
    {
        for(int x : value)
        {
            if(x == key)
            {
                return true;  
            }
        }
        return false; 
    }
}

public class pojo13
{
    public static void main(String[] args)
    {
        Search s = new Search();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter " + n + " elements:");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

       
        if(s.isPresent(key, arr))
        {
            System.out.println("Element found!");
        }
        else
        {
            System.out.println("Element not found.");
        }
    }
}

