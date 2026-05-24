/*10.Find the Area of a Circle
Create a class CircleArea with a method findArea that calculates the area given the radius.*/
import java.util.*;
class CircleArea 
{
    void findArea(double r)
    {
        double area = 3.14 * r * r;  // formula: πr²
        System.out.println("Area of Circle = " + area);
    }
}

public class class10
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        CircleArea c = new CircleArea();
        c.findArea(radius);
    }
}
