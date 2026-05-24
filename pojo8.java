/*Q8.WAP to create class name as Duck with two functions 
void setValue(int no): this function is used for accept number as parameter 
void checkDuck(): this function is used for check number is duck or not*/
import java.util.*;
class Duck
{
    int num;

    void setValue(int n)
    {
        num = n;
    }

    void checkDuck()
    {
        int temp = num;
        boolean flag = false;

        while(temp > 0)
        {
            int digit = temp % 10;

            if(digit == 0)   // found 0
            {
                flag = true;
                break;
            }

            temp = temp / 10;
        }

        if(flag)
        {
            System.out.println(num + " is a Duck Number");
        }
        else
        {
            System.out.println(num + " is NOT a Duck Number");
        }
    }
}

public class pojo8
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = sc.nextInt();

        Duck d = new Duck();
        d.setValue(num);
        d.checkDuck();
    }
}
