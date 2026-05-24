/*Q28. WAP to create POJO class name as Product with field id, name and price and create 5
product objects using array of objects and search product using its id 
Means you have to input id from keyboard and search product present in array of object or not
using its id.*/
import java.util.*;

class Product
{
    private int id;
    private String name;
    private double price;

    Product(int id, String name, double price)
    {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId()
    {
        return id;
    }

    public void showProduct()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}

class pojo28
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        // Create array of 5 products
        Product[] products = new Product[5];

        System.out.println("Enter 5 Product Details:");

        for(int i = 0; i < products.length; i++)
        {
            System.out.println("\nEnter details for Product " + (i+1));

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // clear buffer

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            products[i] = new Product(id, name, price);
        }

        // Search product
        System.out.print("\nEnter Product ID to Search: ");
        int searchId = sc.nextInt();

        boolean found = false;

        for(Product p : products)
        {
            if(p.getId() == searchId)
            {
                System.out.println("\nProduct Found:");
                p.showProduct();
                found = true;
                break;
            }
        }

        if(!found)
        {
            System.out.println("Product with ID " + searchId + " not found.");
        }
    }
}
