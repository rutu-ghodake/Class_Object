/*9.Convert Celsius to Fahrenheit
Create a class TemperatureConverter with a method convertToFahrenheit that converts a Celsius value to Fahrenheit.
Explanation: Demonstrates unit conversion logic.*/
import java.util.*;

class TemperatureConverter
{
    void convertToFahrenheit(double celsius)
    {
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println(celsius + "°C = " + fahrenheit + "°F");
    }
}

public class class9
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double c = sc.nextDouble();

        TemperatureConverter t = new TemperatureConverter();
        t.convertToFahrenheit(c);
    }
}
