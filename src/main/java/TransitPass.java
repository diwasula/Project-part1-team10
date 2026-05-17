public class TransitPass {
    private int passID;
    private double balance;
    private String expiryDate;

    public TransitPass(){ }

    public TransitPass(int passID, double balance, String expiryDate){
        this.passID = passID;
        this.balance = balance;
        this.expiryDate = expiryDate;
    }

    public void setPassID(int passID){
        this.passID = passID;
    }

    public int getPassID(){
        return passID;
    }

    public void setBalance(double balance){
        this.balance = balance;

    }

    public double getBalance(){
        return balance;
    }

    public void setExpiryDate(String expiryDate){
        this.expiryDate = expiryDate;
    }

    public String getExpiryDate(){
        return expiryDate;
    }

    

    
}
