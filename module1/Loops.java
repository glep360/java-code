package module1;

public class Loops {
    public static void main(String[] args) {

        // for loop: start; condition; step
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i);
        }

        // for loop going backwards
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");   // print (no ln) stays on the same line
        }
        System.out.println();            // moves to a new line

        // while loop: checks the condition first
        int n = 1;
        while (n <= 3) {
            System.out.println("While: " + n);
            n++;                         // forget this and it runs forever (Ctrl + C to stop)
        }

        // do-while loop: runs the body once BEFORE checking
        int x = 10;
        do {
            System.out.println("Do-while: " + x);
            x++;
        } while (x < 5);                 // false at once, but it still ran one time

        // break and continue
        for (int i = 1; i <= 10; i++) {
            if (i == 3) {
                continue;                // skip 3
            }
            if (i == 6) {
                break;                   // stop the loop at 6
            }
            System.out.println("i = " + i);
        }

        // Nested loops: a loop inside a loop
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}