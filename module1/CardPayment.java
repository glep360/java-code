package module1;

public class CardPayment extends Payment {
    @Override
    void pay() {
        System.out.println("Paying " + amount + " by card");
    }
}