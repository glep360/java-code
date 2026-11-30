package module1;

public class Variables {
    public static void main(String[] args) {
        // Whole numbers
        int age = 20;
        long population = 1400000000L;   // long needs L at the end

        // Decimal numbers
        double price = 99.5;
        float temperature = 36.6f;       // float needs f at the end

        // Single character (single quotes)
        char grade = 'A';
        // True or false
        boolean isStudent = true;
        // Text (String is a class, not a basic type)
        String name = "Ankit";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Price: " + price);
        System.out.println("Grade: " + grade);
        System.out.println("Student: " + isStudent);
        System.out.println("Population: " + population);
        System.out.println("Temperature: " + temperature);
    }
}