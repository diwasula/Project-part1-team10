
import java.util.ArrayList;


public class TransitHub {
    private String hubName;
    private String city;
    private ArrayList<Vehicle> vehicleArrayList = new ArrayList<Vehicle>();
    private static ArrayList<String> hubNames = new ArrayList<String>();
    private ArrayList <Route> routes = new ArrayList<Route>();

    public TransitHub(){}

    public TransitHub(String hubName, String city){
        this.hubName = hubName;
        hubNames.add(hubName);
        this.city = city;
        this.routes = new ArrayList<>();
    }

    public void setHubName(String hubName){
        this.hubName = hubName;
    }

    public String getHubName(){
        return hubName;
    }

    public void setCity(String city){
        this.city = city;
    }

    public String getCity(){
        return city;
    }

   
    public String getHubNames(){
        String names ="";

        for (int i = 0; i <  hubNames.size(); i++){
            names+=hubNames.get(i) ;
            if (i < hubNames.size() - 1){
             names +=" | ";
            }
        }
    
        return names;
    }

    public void addRoute(Route r){
        routes.add(r);
    }

    public double getAverageRouteDistance(){
        double total = 0;

        if (routes.isEmpty()){
            return 0;
        }

        for (Route r : routes){
            total +=r.getDistance();
        }

        double mean = total / routes.size();
        
        return mean;

    }
}