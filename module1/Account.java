package module1;

public class Account {
    // private: only code inside this class can touch these directly
    private String owner;
    private double balance;

    // Getter: lets others READ the value
    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    // Setter: lets others CHANGE the value, but with rules
    public void setOwner(String owner) {
        this.owner = owner;          // this.owner = the field, owner = the parameter
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Deposit must be positive");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Invalid withdrawal");
        }
    }
}