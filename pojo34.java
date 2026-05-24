/*Q3.Problem:
Create a POJO class Car with fields: carId, model, fuelConsumed, and distanceTravelled.
 Store details of 5 cars using an array of objects. Perform the following operations:
Calculate the mileage of each car (mileage = distanceTravelled / fuelConsumed).
Find the car with the best mileage.
Display cars whose mileage is above the average mileage of all cars.
Why?
Here you apply formula-based computation + comparison + filtering, 
just like the employee salary example, but with a different real-world scenario.*/
import java.util.*;
class Car
{
    private int carId;
    private String model;
    private double fuelConsumed;
    private double distanceTravelled;

    public void setCarId(int carId)
    {
        this.carId = carId;
    }
    public int getCarId()
    {
        return carId;
    }

    public void setModel(String model)
    {
        this.model = model;
    }
    public String getModel()
    {
        return model;
    }

    public void setFuelConsumed(double fuelConsumed)
    {
        this.fuelConsumed = fuelConsumed;
    }
    public double getFuelConsumed()
    {
        return fuelConsumed;
    }

    public void setDistanceTravelled(double distanceTravelled)
    {
        this.distanceTravelled = distanceTravelled;
    }
    public double getDistanceTravelled()
    {
        return distanceTravelled;
    }

    public double getMileage()
    {
        return distanceTravelled / fuelConsumed;
    }
}

public class pojo34
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Car[] cars = new Car[5]; // array for 5 cars

        for(int i=0; i<5; i++)
        {
            System.out.println("\nEnter details of Car ");

            System.out.print("Car ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Model: ");
            String model = sc.nextLine();

            System.out.print("Fuel Consumed: ");
            double fuel = sc.nextDouble();

            System.out.print("Distance Travelled: ");
            double dist = sc.nextDouble();

            Car c = new Car();
            c.setCarId(id);
            c.setModel(model);
            c.setFuelConsumed(fuel);
            c.setDistanceTravelled(dist);

            cars[i] = c;
        }

        // CALCULATE AVERAGE MILEAGE
        double totalMileage = 0;
        for(Car c : cars)
        {
            totalMileage += c.getMileage();
        }

        double avgMileage = totalMileage / 5;
        System.out.println("\nAverage Mileage: " + avgMileage);

        // BEST MILEAGE CAR
        Car bestCar = cars[0];
        for(Car c : cars)
        {
            if(c.getMileage() > bestCar.getMileage())
                bestCar = c;
        }

        System.out.println("\nCar with Best Mileage:");
        System.out.println(bestCar.getCarId() + "  " + bestCar.getModel() + "  Mileage: " + bestCar.getMileage());

        // CARS ABOVE AVERAGE
        System.out.println("\nCars with Mileage Above Average:");
        for(Car c : cars)
        {
            if(c.getMileage() > avgMileage)
            {
                System.out.println(c.getCarId() + "  " + c.getModel() + "  Mileage: " + c.getMileage());
            }
        }
    }
}
