
public class CreditCard {
    private double balance;
    private String cardNumber;
    private String expiryDate;
    private int pin;
    private String cardHolderName;

    public CreditCard(){}

    public CreditCard(double balance, String cardNumber, String expiryDate, int pin, String cardHolderName){
        this.balance = balance;
        setCardNumber(cardNumber);
        setExpiryDate(expiryDate);
        setPin(pin);
        this.cardHolderName = cardHolderName;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public String getCardNumber(){
        return cardNumber;
    }

    public void setCardNumber (String cardNumber){
        if (cardNumber.length() == 16){
            this.cardNumber = cardNumber;
        }
        else{
            System.out.println("card number should be 16 digits");
        }
    }

    public String getExpiryDate (){
        return expiryDate;
    }

    public void setExpiryDate(String expirydate){
        this.expiryDate = expirydate;
    }

    public int getPin (){
        return pin;
    }

    public void setPin (int pin){
        if (String.valueOf(pin).length() == 3){
            this.pin = pin;
        }
        else {
            System.out.println("Pin should be 3 digits");
        }
    }

    public String getCardHolderName(){
        return cardHolderName;
    }

    public void setCardHolderName(String cardHolderName){
        this.cardHolderName = cardHolderName;
    }
}
