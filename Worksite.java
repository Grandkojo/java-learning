class Worker{
    
    public void doWork()
    {
        System.out.println("Does unskilled work");
        earnMinimumWage();
    }

    private void earnMinimumWage()
    {
        System.out.println("Earns minimum wage");
    }
}

class Tradesperson extends Worker 
{
    @Override
    public void doWork()
    {
        System.out.println("Does skilled work");
        earnUnionWage();
    }
    private void earnUnionWage()
    {
        System.out.println("Earns union wage");
    }
    // public void doSkilledWork()
    // {
    //     System.out.println("Does skilled work");
    // }
}

class Carpenter extends Tradesperson {
    @Override
    public void doWork()
    {
        System.out.println("Does woodwork");
        earnCarpentersWage();
    }
    private void earnCarpentersWage()
    {
        System.out.println("Earns carpenter's wage");
    }
    // public void doWoodWork() {
    //     System.out.println("Does woodwork");
    // }
}

class Worksite1
{
    public static void main(String[] args)
    {
        Worker alex = new Worker();
        //alex.earnMinimumWage() //not visible cos it's private
        alex.doWork();
    }
}

class Worksite2 {
    public static void main(String[] args) {
        Worker alex = new Worker();
        Tradesperson barbara = new Tradesperson();
        Carpenter carol = new Carpenter();

        alex.doWork();
        barbara.doWork();
        carol.doWork();
    }
    
}

public class Worksite {
    public static void main(String[] args) {
        Worker alex = new Worker();
        Tradesperson barbara = new Tradesperson();
        Carpenter carol = new Carpenter();

        // alex.doWoodWork(); //can't inherit from subclass
        // barbara.doWoodWork(); //can't inherit from subclass
        // carol.doWoodWork(); //valid
    }
}