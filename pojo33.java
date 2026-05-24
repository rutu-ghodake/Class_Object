/*Q2. Problem:
Create a POJO class Employee with fields: empId, name, basicSalary, hra, and da. Store details of 5 employees using an array of objects. Perform the following operations:
Calculate the gross salary for each employee (gross = basic + hra + da).
Find and display the employee with the maximum salary.
Print the details of employees whose salary is greater than the average salary of all employees.
Explanation:
This covers aggregation + comparison + filtering. 
You’ll work with numerical calculations and finding max/average values.*/
import java.util.*;
class Employee
{
    private int empid;
    private String name;
    private double basicSalary;
    private double hra;
    private double da;

    public void setid(int empid)
    {
        this.empid = empid;
    }
    public int getid()
    {
        return empid;
    }

    public void setname(String name)
    {
        this.name = name;
    }
    public String getname()
    {
        return name;
    }

    public void setbasicSalary(double basicSalary)
    {
        this.basicSalary = basicSalary;
    }
    public double getbasicSalary()
    {
        return basicSalary;
    }

    public void sethra(double hra)
    {
        this.hra = hra;
    }
    public double gethra()
    {
        return hra;
    }

    public void setda(double da)
    {
        this.da = da;
    }
    public double getda()
    {
        return da;
    }

    public double getgrosssalary()
    {
        return basicSalary + hra + da;
    }
}

class pojo33
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        Employee[] emp = new Employee[n];

        // -------- INPUT SECTION --------
        for(int i = 0; i < n; i++)
        {
            emp[i] = new Employee();

            System.out.println("\nEnter details for Employee " + (i+1));

            System.out.print("Emp ID: ");
            emp[i].setid(sc.nextInt());
            sc.nextLine();

            System.out.print("Name: ");
            emp[i].setname(sc.nextLine());

            System.out.print("Basic Salary: ");
            emp[i].setbasicSalary(sc.nextDouble());

            System.out.print("HRA: ");
            emp[i].sethra(sc.nextDouble());

            System.out.print("DA: ");
            emp[i].setda(sc.nextDouble());
        }

        // -------- GROSS SALARY --------
        System.out.println("\n----- Gross Salary of Each Employee -----");
        for(Employee e : emp)
        {
            System.out.println(e.getname() + " (ID: " + e.getid() + ") = " + e.getgrosssalary());
        }

        // -------- MAXIMUM SALARY --------
        Employee maxEmp = emp[0];

        for(Employee e : emp)
        {
            if(e.getgrosssalary() > maxEmp.getgrosssalary())
            {
                maxEmp = e;
            }
        }

        System.out.println("\n----- Employee with Maximum Salary -----");
        System.out.println("Name: " + maxEmp.getname());
        System.out.println("ID: " + maxEmp.getid());
        System.out.println("Gross Salary: " + maxEmp.getgrosssalary());

        // -------- AVERAGE SALARY --------
        double total = 0;
        for(Employee e : emp)
        {
            total += e.getgrosssalary();
        }

        double avgSalary = total / n;

        // -------- ABOVE AVERAGE --------
        System.out.println("\n----- Employees with Salary > Average Salary (" + avgSalary + ") -----");
        boolean found = false;

        for(Employee e : emp)
        {
            if(e.getgrosssalary() > avgSalary)
            {
                System.out.println(e.getname() + " (ID: " + e.getid() + ") = " + e.getgrosssalary());
                found = true;
            }
        }

        if(!found)
        {
            System.out.println("No employee has salary above average.");
        }
    }
}
