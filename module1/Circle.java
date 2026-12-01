package module1;

public class Circle extends Shape {
    double radius;

    @Override
    void draw() {
        System.out.println("Drawing a circle");
    }

    @Override
    double area() {
        return 3.14159 * radius * radius;
    }
}