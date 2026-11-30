package module1;

public class StudentDemo {
    public static void main(String[] args) {

        // Create an object with 'new'
        Student s1 = new Student();
        s1.name = "Ankit";
        s1.age = 20;
        s1.marks = 72.5;

        // Create a second object from the same class
        Student s2 = new Student();
        s2.name = "Rahul";
        s2.age = 21;
        s2.marks = 35;

        // Call methods on each object
        s1.display();
        System.out.println("Passed: " + s1.hasPassed());

        s2.display();
        System.out.println("Passed: " + s2.hasPassed());
    }
}