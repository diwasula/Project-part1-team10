
public class Vehicle{
    protected final static double EBUS_PER_KM= 0.2;
    protected final static double BUS_PER_KM= 0.7;
    protected final static double TRAIN_PER_KM= 0.5;

    private int id;
    public int capacity;
    public int currentFuel;
    public double baseFare;
    public int currentCount;

    public Vehicle(){}

    public Vehicle(int id, int capacity, int currentFuel, double baseFare){
        this.id = id;
        this.capacity = capacity;
        this.currentFuel = currentFuel;
        this.baseFare = baseFare;
        this.currentCount = 0;
    }

    public double calculateTravelCost(int distance){
 
        return baseFare;
    }

    
   


    


}