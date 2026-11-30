package module1;

public class AccountDemo {
    public static void main(String[] args) {
        Account acc = new Account();

        acc.setOwner("Ankit");
        acc.deposit(5000);
        acc.withdraw(1200);
        acc.withdraw(10000);         // rejected: more than the balance
        acc.deposit(-50);            // rejected: negative

        System.out.println("Owner: " + acc.getOwner());
        System.out.println("Balance: " + acc.getBalance());

        // acc.balance = 999999;     // ERROR: balance has private access
    }
}
