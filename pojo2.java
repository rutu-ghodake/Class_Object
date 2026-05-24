/*Q2.WAP to create class name as Power with function 
void setNum(): this function accept two values first is base and second is index 
void showPower(): this function can calculate the power of two numbers and display it.*/
import java.util.*;

class Power
{
    int base, index;

    void setNum(int b, int i)
    {
        base = b;
        index = i;
    }

    void showPower()
    {
        int result = 1;

        for(int i = 1; i<= index; i++)
        {
            result = result * base;
        }

        System.out.println("Power = " + result);
    }
}

public class pojo2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base number: ");
        int b = sc.nextInt();

        System.out.print("Enter index number: ");
        int i = sc.nextInt();

        Power p = new Power();
        p.setNum(b, i);
        p.showPower();
    }
}

