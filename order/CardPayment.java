package order;

public class CardPayment implements PaymentMethod {
    private final String cardHolderName;
    private final String cardNumber;
    private double availableLimit;

    public CardPayment(String cardHolderName,String cardNumber, double availableLimit) {
        if(cardHolderName == null ||cardHolderName.isBlank())
            throw new IllegalArgumentException("must not be null or blank");
        if( cardNumber == null ||!cardNumber.matches("\\d{16}"))
            throw new IllegalArgumentException("must be exactly 16 characters all digits");
        if(availableLimit<=0)
            throw new IllegalArgumentException("must be greater than 0 when the card is created");
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.availableLimit = availableLimit;
    }


    public String getName(){
        return "Card ending " + cardNumber.substring(12);
    }
    public double calculateFee( double orderTotal){
        return orderTotal* 0.02 ;
    }
     public boolean pay(double amount){
        if(amount <= availableLimit) {
            availableLimit -= amount;
            return true;
        }
        return false;
     }
}
