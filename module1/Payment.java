package module1;

public abstract class Payment {
    double amount;

    // abstract method: no body, every child MUST write its own version
    abstract void pay();

    // normal method: shared by all children
    void receipt() {
        System.out.println("Receipt: paid " + amount);
    }
}