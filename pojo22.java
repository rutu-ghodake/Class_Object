/*Q22.WAP to create POJO class name as Vehicle with field id, name and price and we have one
more class name as ShowRoom with two methods 
void setVehicle(Vehicle vehicle): this method can accept Vehicle as parameter
void showVehicle(): this method can show the vehicle details*/
import java.util.*;

class Vehicle
{
    private int id;
    private String name;
    private double price;

    public void setid(int id)
    {
        this.id = id;
    }

    public int getid()
    {
        return id;
    }

    public void setname(String name)
    {
        this.name = name;
    }

    public String getname()
    {
        return name;
    }

    public void setprice(double price)
    {
        this.price = price;
    }

    public double getprice()
    {
        return price;
    }
}

class ShowRoom
{
    Vehicle vehicle;

    void setVehicle(Vehicle vehicle)
    {
        this.vehicle = vehicle;
    }

    void showVehicle()
    {
        System.out.println("Vehicle Details:");
        System.out.println("ID: " + vehicle.getid());
        System.out.println("Name: " + vehicle.getname());
        System.out.println("Price: " + vehicle.getprice());
    }
}

public class pojo22
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the vehicle id: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter the vehicle name: ");
        String name = sc.nextLine();

        System.out.print("Enter the vehicle price: ");
        double price = sc.nextDouble();

        Vehicle v = new Vehicle();
        v.setid(id);
        v.setname(name);
        v.setprice(price);

        ShowRoom s = new ShowRoom();
        s.setVehicle(v);
        s.showVehicle();
    }
}
