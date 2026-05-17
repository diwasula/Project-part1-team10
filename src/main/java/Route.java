
public class Route {
   private String destination;
   private int distance;

   public Route(){}

   public Route(String destination, int distance){
      this.destination = destination;
      this.distance = distance;
   }

   public String getDestination(){
      return destination;
   }

   public void setDestination (String destination){
      this.destination = destination;
   }

   public int getDistance(){
      return distance;
   }

   public void setDistance (int distance){
      this.distance = distance;
   }
   
}
