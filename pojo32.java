/*Q1.Problem:
Create a POJO class Student with fields: rollNo, name, marks[] (array of 3 subjects).
 Store data for 5 students using an array of objects. Perform the following operations:
Calculate the total marks of each student.
Find the student with the highest average marks.
Display the list of students who have failed in any subject (marks < 35).
Explanation:
This problem tests array of objects, iteration inside objects, and conditional checks.
 You practice object encapsulation (POJO) and multiple computations.*/
import java.util.*;
class Student
{
    private int rollno;
    private String name;
    private double marks[] = new double[3];

    public void setRollno(int rollno)
    {
        this.rollno = rollno;
    }

    public int getRollno()
    {
        return rollno;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    public void setMarks(double[] marks)
    {
        this.marks = marks;
    }

    public double[] getMarks()
    {
        return marks;
    }

    // Calculate total marks
    public double getTotal()
    {
        double sum = 0;
        for(double m : marks)
        {
            sum += m;
        }
        return sum;
    }

    // Calculate average
    public double getAverage()
    {
        return getTotal() / 3.0;
    }

    // Failed condition (any subject < 35)
    public boolean isFailed()
    {
        for(double m : marks)
        {
            if(m < 35)
                return true;
        }
        return false;
    }
}

class pojo32
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Student[] stu = new Student[5];

        // Input for 5 students
        for(int i = 0; i < 5; i++)
        {
            stu[i] = new Student();

            System.out.println("\nEnter details for Student ");

            System.out.print("Roll No: ");
            stu[i].setRollno(sc.nextInt());
            sc.nextLine();  // clear buffer

            System.out.print("Name: ");
            stu[i].setName(sc.nextLine());

            double marks[] = new double[3];
            System.out.println("Enter 3 subject marks:");

            for(int j = 0; j < 3; j++)
            {
                System.out.print("Subject: ");
                marks[j] = sc.nextDouble();
            }

            stu[i].setMarks(marks);
        }

        // 1. Total marks of each student
        System.out.println("\n----- Total Marks of Each Student -----");
        for(Student s : stu)
        {
            System.out.println(s.getName() + " (" + s.getRollno() + ") = " + s.getTotal());
        }

        // 2. Find student with highest average
        Student topper = stu[0];

        for(Student s : stu)
        {
            if(s.getAverage() > topper.getAverage())
            {
                topper = s;
            }
        }

        System.out.println("\n----- Student With Highest Average -----");
        System.out.println("Name: " + topper.getName());
        System.out.println("Roll No: " + topper.getRollno());
        System.out.println("Average Marks: " + topper.getAverage());

        // 3. Students who failed
        System.out.println("\n----- Students Failed in Any Subject (<35) -----");
        boolean foundFail = false;

        for(Student s : stu)
        {
            if(s.isFailed())
            {
                System.out.println(s.getName() + " (Roll No: " + s.getRollno() + ")");
                foundFail = true;
            }
        }

        if(!foundFail)
        {
            System.out.println("No student has failed.");
        }
    }
}
