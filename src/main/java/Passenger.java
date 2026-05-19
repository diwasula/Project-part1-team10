import java.util.ArrayList;

public class Passenger {
    private String name;
    private double balance;
    private ArrayList<TransitPass> transitPasses = new ArrayList<TransitPass>();
    private ArrayList<CreditCard> creditCard = new ArrayList<CreditCard>();
    private int points = 0;

    public Passenger(){}
    
    public Passenger (String name, double balance){
        this.name = name;
        this.balance = balance;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public int getPoints(){
        return points;
    }

    public void board(Vehicle v, Route r, int passID){
        if (v.currentCount < v.capacity){            
                for(TransitPass tp : transitPasses){
                    if(tp.getPassID() == passID){
                     double cost = v.calculateTravelCost(r.getDistance());

                        if (tp.getBalance() >= cost){
                            tp.setBalance(tp.getBalance() - cost);
                            v.currentCount+=1;
                     
                        System.out.println("boarding is success \nyour current balance is: " + tp.getBalance() );
                        points += (r.getDistance() / 10) * 5;
                      } 
                        else{
                        System.out.println("Sorry your curent balance is not enough");
                        }
                    return;
                    }
                }
        System.out.println("We cannot find your transit pass"); 
        }
        
        else{
            System.out.println("Sorry The vehicle is full");
        }
    }

    public void addPass(TransitPass t){
        transitPasses.add(t);
    }

    public void addCreditCard(CreditCard cr){
        creditCard.add(cr);
    }


    public void topUpPass (int cardIndex, int passID, double amount){
        int realIndex = cardIndex - 1;

        if(realIndex < 0 || realIndex >= creditCard.size()){
            System.out.println("Credit card is not available");
            return;
        }

        CreditCard selectedCard = creditCard.get(realIndex);

        for (TransitPass tp : transitPasses){
            if (tp.getPassID() == passID){
                if(amount <= selectedCard.getBalance()){
                    selectedCard.setBalance(selectedCard.getBalance() - amount);
                    tp.setBalance(tp.getBalance() + amount);
                    System.out.println("Top-up successful");
                    return;
                } else{
                    System.out.println("your balance is not enough");
                    return;
                }


            }
        }
        System.out.println("We cannot find your transit pass");
    }

    

    public void redeem (int passID){
        if (this.points < 50){
            System.out.println("minimum points to redeem is 50");
            return;
        }

         double reward = (points / 50) * 10;
         int remainPoints = points % 50;

         for (TransitPass tp : transitPasses){
            if (tp.getPassID() == passID){
                tp.setBalance(tp.getBalance() + reward);
                this.points = remainPoints;
                System.out.println("points redeemed successfully\nRemaining points: "+ remainPoints);
                return;
            }
         }System.out.println("We cannot find your transit pass");

    }
    
}
