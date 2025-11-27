class Vehicle 
{
    private String color = "green";
    private int vin;

    public Vehicle()
    {
        super();
    }

    public Vehicle(String newColor)
    {
        this();
        color = newColor;
    }
    public Vehicle(String newColor, int newVin)
    {
        color = newColor;
        vin = newVin;
    }
}

public class SuperConstructor 
{
    public static void main(String[] args) 
    {
        System.out.println("hello");    
    }
}

