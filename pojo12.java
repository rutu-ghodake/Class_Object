/*Q12. WAP to create class name as Rev with two functions 
void setValue(int …x): this function can accept infinite values from calling 
void rev(): this function can reverse the array and display it*/
import java.util.*;
class Rev
{
    int a[];

    void setValue(int... x)
    {
        a = x;
    }

    void rev()
    {
        System.out.println("Original Array:");
        for(int i = 0; i < a.length; i++)
        {
            System.out.print(a[i] + " ");
        }

        int start = 0, end = a.length - 1;
        while(start < end)
        {
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;

            start++;
            end--;
        }

        System.out.println("\nReversed Array:");
        for(int i = 0; i < a.length; i++)
        {
            System.out.print(a[i] + " ");
        }
    }
}

public class pojo12
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers you want: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter " + n + " numbers:");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        Rev r = new Rev();

        // Pass user array to varargs method
        r.setValue(arr);  

        r.rev();
    }
}
