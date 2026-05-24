/*Q24. WAP to create class name Employee with field name as Player with field id,name and run
and we have class name as Team with following methods
void setPlayer(Player player): this function is used for accept player details
void showPlayer(): this function is used for show the player details.*/
import java.util.*;

class Employee
{
    private int id;
    private String name;
    private int run;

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

    public void setrun(int run)
    {
        this.run = run;
    }
    public int getrun()
    {
        return run;
    }
}

class Team
{
    Employee player;

    void setPlayer(Employee player)
    {
        this.player = player;
    }

    void showPlayer()
    {
        System.out.println("Player Details:");
        System.out.println("ID: " + player.getid());
        System.out.println("Name: " + player.getname());
        System.out.println("Run: " + player.getrun());
    }
}

public class pojo24
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter employee id:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter employee name:");
        String name = sc.nextLine();

        System.out.println("Enter employee run:");
        int run = sc.nextInt();

        Employee e = new Employee();
        e.setid(id);
        e.setname(name);
        e.setrun(run);

        Team t = new Team();
        t.setPlayer(e);
        t.showPlayer();
    }
}
