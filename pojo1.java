/*Q1.WAP to create class name as Table with functions 
void setValue():  this function is used for accept the number as input parameter 
void showTable(): this function can display the table of numbers.*/
import java.util.*;
class Table
{
    int num;
	
    void setValue(int n)
    {
        num = n;
    }
    void showTable()
    {
        for(int i = 1; i <= 10; i++)
        {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }
}

public class pojo1
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        Table t = new Table();
        t.setValue(n);   // set the number
        t.showTable();   // show the table
    }
}
