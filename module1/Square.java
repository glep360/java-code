package module1;

public class Square extends Shape {
    double side;

    @Override
    void draw() {
        super.draw();    // runs the PARENT's version first
        System.out.println("...and it is a square");
    }

    @Override
    double area() {
        return side * side;
    }
}