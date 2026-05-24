/*Q21.WAP to create POJO class name as Book with field id,name and price and we have to
create one more class name as Library and Library class contain two methods
void setBook(Book book)
void showBook()*/
import java.util.*;
class Book
{
    private int id;
    private String name;
    private double price;

    public void setId(int id)
    {
        this.id = id;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setPrice(double price)
    {
        this.price = price;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public double getPrice()
    {
        return price;
    }
}

class Library
{
    Book book; 

    void setBook(Book book)
    {
        this.book = book;
    }

    void showBook()
    {
        System.out.println("Book Details:");
        System.out.println("ID: " + book.getId());
        System.out.println("Name: " + book.getName());
        System.out.println("Price: " + book.getPrice());
    }
}


public class pojo21
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Book b = new Book();

        System.out.print("Enter Book ID: ");
        b.setId(sc.nextInt());

        sc.nextLine();

        System.out.print("Enter Book Name: ");
        b.setName(sc.nextLine());

        System.out.print("Enter Book Price: ");
        b.setPrice(sc.nextDouble());

        Library lib = new Library();
        lib.setBook(b);

        lib.showBook();
    }
}
