package module1;

public class PolymorphismDemo {
    public static void main(String[] args) {
        Circle c = new Circle();
        c.radius = 5;

        Square s = new Square();
        s.side = 4;

        // Overriding: each class has its own version
        c.draw();
        System.out.println("Area: " + c.area());
        s.draw();
        System.out.println("Area: " + s.area());

        System.out.println("---");

        // Polymorphism: a Shape variable can hold ANY child object
        Shape[] shapes = new Shape[2];
        shapes[0] = c;
        shapes[1] = s;

        for (Shape sh : shapes) {
            sh.draw();                              // Java picks the right version
            System.out.println("Area: " + sh.area());
        }

        System.out.println("---");

        // Overloading: same method name, different parameters
        System.out.println(add(2, 3));
        System.out.println(add(2.5, 3.5));
        System.out.println(add(1, 2, 3));
    }

    // static: you can call these without making an object (explained later)
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }
}
