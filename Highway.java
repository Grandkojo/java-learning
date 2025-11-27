class Car
{
    public void applyBrakes()
    {
        System.out.println("Driver applies brakes");
        checkSurroundings();
    }
    public void checkSurroundings()
    {
        System.out.println("Driver checks surroundings");
    }
}

class SelfDrivingCar extends Car
{
    @Override
    public void applyBrakes()
    {
        System.out.println("Computer applies brakes");
        checkSurroundings();
    }

    @Override
    public void checkSurroundings()
    {
        System.out.println("Computer checks surroundings");
    }

    public void emergencyOverride()
    {
        System.out.println("Driver takes control");
        super.applyBrakes();
    }
}

public class Highway {
    public static void main(String[] args) {
        Car fordMustang = new Car();
        SelfDrivingCar kitt = new SelfDrivingCar();
        // fordMustang.applyBrakes();
        // kitt.applyBrakes();
        kitt.emergencyOverride();
        // Math.random() * 3 + 1
    }
}


//create a class called family, should have father, mother, son, daughter - an instance of nkontomire family
// The Nkontomire Family- with Mr. and Mrs Nkont, a son and daughter Nkont and grandma Nkont. Is this family a class or and object?