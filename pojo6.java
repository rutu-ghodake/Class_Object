/*Q6.WAP to create class name Armstrong with two methods 
void setNum(int no): this function can accept number as parameter 
void checkArm(): this function can check number is armstrong or not*/
import java.util.*;
class Armstrong
{
    int num;

    void setNum(int n)
    {
        num = n;
    }

    void checkArm()
    {
        int sum = 0;
        int temp = num;

        while(temp > 0)
        {
            int digit = temp % 10;         // get last digit
            sum = sum + (digit * digit * digit);  // cube and add
            temp = temp / 10;              // remove last digit
        }

        if(sum == num)
        {
            System.out.println(num + " is an Armstrong Number");
        }
        else
        {
            System.out.println(num + " is NOT an Armstrong Number");
        }
    }
}

public class pojo6
{
    public static void main(String x[])
    {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        Armstrong a = new Armstrong();
        a.setNum(n);
        a.checkArm();
    }
}

