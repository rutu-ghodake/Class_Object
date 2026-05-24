/*Q23.WAP to create POJO class name as Student with field name, id and per and we have class
name as Dept with two methods
void setStudent(Student student): this method is used for accept student as parameter
void showStudent(): this method is used for show the student details.*/
import java.util.*;
class student
{
	private int id;
	private String name;
	private double percentage;
	
public void setid(int id)
{
	this.id=id;
}
public int getid()
{
	return id;
}
public void setname(String name)
{
	this.name=name;
}
public String getname()
{
	return name;
}
public void setpercentage(double percentage)
{
	this.percentage=percentage;
}
public double getpercentage()
{
	return percentage;
}
}
class dept
{
	student student;
	void setStudent(student student)
	{
		this.student=student;
	}
	void showStudent()
	{
		System.out.println("Student details");
		System.out.println("Student id:"+student.getid());
		System.out.println("Student name:"+student.getname());
		System.out.println("Student percentage:"+student.getpercentage());
	}
}
public class pojo23
{
  public static void main(String x[])
 {
	Scanner sc=new Scanner (System.in);
	System.out.println("Enter the student id:");
	int id=sc.nextInt();
	
	sc.nextLine();
	
	System.out.println("Enter the student name:");
	String name=sc.nextLine();
	
	System.out.println("Enter the student percentage:");
	double percentage=sc.nextDouble();
	
	student s=new student();
	s.setid(id);
	s.setname(name);
	s.setpercentage(percentage);
	
	
	dept d=new dept();
	d.setStudent(s);
	d.showStudent();
  }
}