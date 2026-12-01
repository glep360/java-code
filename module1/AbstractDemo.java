package module1;

public class AbstractDemo {
    public static void main(String[] args) {

        // Payment p = new Payment();   // ERROR: an abstract class cannot be made into an object

        CardPayment c = new CardPayment();
        c.amount = 1500;
        c.pay();
        c.receipt();                    // inherited, shared method

        UpiPayment u = new UpiPayment();
        u.amount = 300;
        u.pay();
        u.receipt();

        // Polymorphism works with abstract classes too
        Payment[] list = {c, u};
        for (Payment p : list) {
            p.pay();
        }

        System.out.println("---");

        // final variable: can be set once, never changed
        final double PI = 3.14159;
        System.out.println("PI = " + PI);
        // PI = 3.14;                   // ERROR: cannot assign a value to a final variable

        Bank b = new Bank();
        b.welcome();
        b.rules();
    }
}