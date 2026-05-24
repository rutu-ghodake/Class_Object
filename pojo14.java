/*Q14. Given two arrays, our task is to find their common elements. 
 Input:  Array1 = [“a”, “b”, “c”, “d”, “e”, “f”],
         Array2 = [“b”, “d”, “e”, “h”, “g”, “c”]
Output: [b, c, d, e]
Your Task :-
You have to create class names s FindCommonElements with following methods 
void setArray(int a[],int b[]); this function can accept two array as parameter 
Int [] getCommonElements(): you have to create a new third array and find the common element and return it.*/
import java.util.*;
class FindCommonElements
{
    int a[];
    int b[];

    void setArray(int x[], int y[])
    {
        a = x;
        b = y;
    }

    int[] getCommonElements()
    {
        int temp[] = new int[a.length];
        int k = 0;

        for(int i = 0; i < a.length; i++)
        {
            for(int j = 0; j < b.length; j++)
            {
                if(a[i] == b[j])
                {
                    temp[k] = a[i];
                    k++;
                    break;     // Stop to avoid duplicate counting
                }
            }
        }

        // Create result array with exact size k
        int result[] = new int[k];
        for(int i = 0; i < k; i++)
        {
            result[i] = temp[i];
        }

        return result;
    }
}

public class pojo14
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of Array 1: ");
        int n1 = sc.nextInt();
        int arr1[] = new int[n1];

        System.out.println("Enter elements of Array 1:");
        for(int i = 0; i < n1; i++)
        {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter size of Array 2: ");
        int n2 = sc.nextInt();
        int arr2[] = new int[n2];

        System.out.println("Enter elements of Array 2:");
        for(int i = 0; i < n2; i++)
        {
            arr2[i] = sc.nextInt();
        }

        FindCommonElements f = new FindCommonElements();
        f.setArray(arr1, arr2);

        int common[] = f.getCommonElements();

        System.out.print("Common Elements: ");
        for(int x : common)
        {
            System.out.print(x + " ");
        }
    }
}
