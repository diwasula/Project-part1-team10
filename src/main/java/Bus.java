
public class Bus extends Vehicle {
    private boolean isElectric;
    
    public Bus(){}

    public Bus(int id, int capacity, int currentFuel, double baseFare, boolean isElectric){
    super(id, capacity, currentFuel, baseFare);
    this.isElectric = isElectric;     
    }

    @Override
     public double calculateTravelCost(int distance){
        double costPerKm;
        if (this.isElectric){
            costPerKm = EBUS_PER_KM;
        }
        else{
            costPerKm = BUS_PER_KM;
        }

        return baseFare + (distance * costPerKm);
    }

}
