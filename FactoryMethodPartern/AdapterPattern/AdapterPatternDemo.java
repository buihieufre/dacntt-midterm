package AdapterPattern;

public class AdapterPatternDemo {
    public static void main(String[] args) {
        CreditCard creditCard = new BankCustomer();
        creditCard.giveBankDetails("Nguyen Van A", "Vietcombank", 1234567890L);

        System.out.println(creditCard.getCreditCard());
    }
}

