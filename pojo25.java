import java.util.*;

class Product
{
    private int id;
    private String name;
    private double price;

    public void setId(int id)
    {
        this.id = id;
    }
    public int getId()
    {
        return id;
    }

    public void setName(String name)
    {
        this.name = name;
    }
    public String getName()
    {
        return name;
    }

    public void setPrice(double price)
    {
        this.price = price;
    }
    public double getPrice()
    {
        return price;
    }
}

class Customer
{
    private int id;
    private String name;
    private String address;
    private String email;
    private int contact;

    public void setId(int id)
    {
        this.id = id;
    }
    public int getId()
    {
        return id;
    }

    public void setName(String name)
    {
        this.name = name;
    }
    public String getName()
    {
        return name;
    }

    public void setAddress(String address)
    {
        this.address = address;
    }
    public String getAddress()
    {
        return address;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }
    public String getEmail()
    {
        return email;
    }

    public void setContact(int contact)
    {
        this.contact = contact;
    }
    public int getContact()
    {
        return contact;
    }
}

class Shop
{
    Customer customer;
    Product[] product;

    void storeProducts(Customer c, Product... p)
    {
        this.customer = c;
        this.product = p;
    }

    void calBill()
    {
        double total = 0;

        System.out.println("----- BILL DETAILS -----");
        System.out.println("Customer ID: " + customer.getId());
        System.out.println("Name: " + customer.getName());
        System.out.println("Address: " + customer.getAddress());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Contact: " + customer.getContact());

        System.out.println("\nProducts Purchased:");
        for (Product pr : product)
        {
            System.out.println("Product ID: " + pr.getId());
            System.out.println("Product Name: " + pr.getName());
            System.out.println("Price: " + pr.getPrice());
            total += pr.getPrice();
        }

        System.out.println("Grand Total = " + total);
    }
}

public class pojo25
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Customer ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Customer Name:");
        String name = sc.nextLine();

        System.out.println("Enter Customer Address:");
        String address = sc.nextLine();

        System.out.println("Enter Customer Email:");
        String email = sc.nextLine();

        System.out.println("Enter Customer Contact:");
        int contact = sc.nextInt();

        System.out.println("Enter Product ID:");
        int pid = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Product Name:");
        String pname = sc.nextLine();

        System.out.println("Enter Product Price:");
        double pprice = sc.nextDouble();

        Customer c = new Customer();
        c.setId(id);
        c.setName(name);
        c.setAddress(address);
        c.setEmail(email);
        c.setContact(contact);

        Product p = new Product();
        p.setId(pid);
        p.setName(pname);
        p.setPrice(pprice);

        Shop s = new Shop();
        s.storeProducts(c, p);
        s.calBill();
    }
}
