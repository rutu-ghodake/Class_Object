/*Q11. WAP to create class name as Sort with two functions 
void setValue(int …x): this function can accept infinite value 
void sort(): this function can perform sorting on variable argument array
void display(): this function can display the data of array before sorting and aftern sorting*/
import java.util.*;

class as_sort
 {
    int a[];

    void setValue(int... x)
	{
        a = x;
    }

    void sort() 
	{
        for (int i = 0; i < a.length; i++)
			{
            for (int j = i + 1; j < a.length; j++)
				{
                if (a[i] > a[j]) 
				{
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
    }

    void display()
	{
        System.out.println("Sorted array:");
        for (int i = 0; i < a.length; i++)
		{
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
}

public class pojo11
 {
    public static void main(String x[]) 
	{
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int a[] = new int[sc.nextInt()];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < a.length; i++)
		{
            a[i] = sc.nextInt();
        }
        as_sort s = new as_sort();
        s.setValue(a);  // Correct
        s.sort();
        s.display();
    }
}
