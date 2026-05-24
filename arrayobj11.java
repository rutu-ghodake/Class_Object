/*Q1. Problem:
Exam class with marks of 5 subjects.
 Rules:
Pass only if each subject ≥ 40
Division based on percentage:
≥ 75 → Distinction
≥ 60 → First
≥ 45 → Second
Else → Pass
Functions:
isPass()
calculatePercentage()
getDivision()*/
import java.util.*;
class Exam
{
    int m1, m2, m3, m4, m5;

    void setMarks(int a, int b, int c, int d, int e)
    {
        m1 = a;
        m2 = b;
        m3 = c;
        m4 = d;
        m5 = e;
    }

    void isPass()
    {
        if(m1>=40 && m2>=40 && m3>=40 && m4>=40 && m5>=40)
        {
            System.out.println("Student Passed");
            calculatePercentage();
        }
        else
        {
            System.out.println("Student Failed");
        }
    }

    void calculatePercentage()
    {
        float per = (m1 + m2 + m3 + m4 + m5) / 5.0f;
        System.out.println("Percentage: " + per);
        getDivision(per);
    }

    void getDivision(float per)
    {
        if(per >= 75)
		{
            System.out.println("Division: Distinction");
		}
        else if(per >= 60)
		{
            System.out.println("Division: First");
		}
        else if(per >= 45)
		{
            System.out.println("Division: Second");
		}
        else
		{
            System.out.println("Division: Pass");
		}
    }
}

public class arrayobj11
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks of 5 subjects:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();

        Exam ex = new Exam();
        ex.setMarks(a,b,c,d,e);
		ex.isPass();
    }
}

