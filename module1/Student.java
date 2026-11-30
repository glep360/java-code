package module1;

public class Student {
    // Fields (the data each student holds)
    String name;
    int age;
    double marks;

    // Method (what each student can do)
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
    }

    // Method that returns a value
    boolean hasPassed() {
        return marks >= 40;
    }
}
