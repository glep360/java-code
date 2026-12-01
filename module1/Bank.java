
package module1;

public class Bank {
    // final method: children cannot override it
    final void rules() {
        System.out.println("Rule: every account needs ID proof");
    }

    void welcome() {
        System.out.println("Welcome to the bank");
    }
}