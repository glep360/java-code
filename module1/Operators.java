package module1;

public class Operators {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;

        // Arithmetic
        System.out.println(a + b);   // 13
        System.out.println(a - b);   // 7
        System.out.println(a * b);   // 30
        System.out.println(a / b);   // 3  (int divided by int stays int!)
        System.out.println(a % b);   // 1  (remainder)
        System.out.println(10.0 / 3); // 3.3333333333333335

        // Comparison (give true or false)
        System.out.println(a > b);   // true
        System.out.println(a == b);  // false
        System.out.println(a != b);  // true

        // Logical
        System.out.println(a > 5 && b < 5);  // and -> true
        System.out.println(a < 5 || b < 5);  // or  -> true
        System.out.println(!(a > b));        // not -> false

        // Increment and decrement
        int c = 5;
        c++;                         // c is now 6
        System.out.println(c);
        c--;                         // c is now 5 again
        System.out.println(c);

        // Shortcut assignment
        c += 10;                     // same as c = c + 10
        System.out.println(c);       // 15
    }
}
