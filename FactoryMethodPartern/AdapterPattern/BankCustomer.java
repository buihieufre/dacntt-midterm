package AdapterPattern;

public class BankCustomer extends BankDetails implements CreditCard {

    @Override
    public void giveBankDetails(String accountHolderName, String bankName, long accountNumber) {
        setAccountHolderName(accountHolderName);
        setBankName(bankName);
        setAccountNumber(accountNumber);
    }

    @Override
    public String getCreditCard() {
        return "Card issued for " + getAccountHolderName()
                + " with account number " + getAccountNumber()
                + " at " + getBankName();
    }
}

