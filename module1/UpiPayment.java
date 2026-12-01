package module1;

public class UpiPayment extends Payment {
    @Override
    void pay() {
        System.out.println("Paying " + amount + " by UPI");
    }
}