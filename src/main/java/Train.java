
public class Train extends Vehicle {
    private int numberOfCarriages;
    public final double baseFare;

    public Train(int id, int capacity, int currentFuel, final double baseFare, int numberOfCarriages){
    super(id, capacity, currentFuel, 0);
        this.numberOfCarriages = numberOfCarriages;
        this.baseFare = baseFare;
        
    }

    public int getNumberOfCarriages(){
        return numberOfCarriages;
    }

    public void setNumberOfCarriages(int numberOfCarriages){
        this.numberOfCarriages = numberOfCarriages;
    }

    @Override
    public double calculateTravelCost(int distance){
        return baseFare + (distance * TRAIN_PER_KM);
    }

}
