class Animal
{
    private int numOfLegs = 4;

    public int getNumOfLegs()
    {
        return numOfLegs;
    }

    public void setNumOfLegs(int newNumOfLegs)
    {
        numOfLegs = newNumOfLegs;
    }
}

class Bird extends Animal
{
    private String featherColor = "red";
    public void reportStats()
    {
        System.out.println("Feather Color " + featherColor);
        System.out.println("Legs: " + getNumOfLegs());
    }
}

public class GetterSetter {
    
}
