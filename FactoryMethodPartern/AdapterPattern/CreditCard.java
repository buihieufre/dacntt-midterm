package AdapterPattern;

public interface CreditCard {
    void giveBankDetails(String accountHolderName, String bankName, long accountNumber);
    String getCreditCard();
}

