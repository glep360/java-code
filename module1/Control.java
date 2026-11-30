package module1;

public class Control {
    public static void main(String[] args) {
        int marks = 72;

        // if / else if / else (conditions go in brackets, code goes in braces)
        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 60) {
            System.out.println("Grade B");
        } else if (marks >= 40) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }

        // Combining conditions
        int age = 20;
        boolean hasId = true;
        if (age >= 18 && hasId) {
            System.out.println("Allowed");
        }

        // switch: pick one case based on a value
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;              // without break, it falls into the next case!
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:                // like else
                System.out.println("Other day");
        }

        // switch with strings
        String color = "red";
        switch (color) {
            case "red":
                System.out.println("Stop");
                break;
            case "green":
                System.out.println("Go");
                break;
            default:
                System.out.println("Unknown");
        }

        // Ternary: a short if/else in one line
        String result = (marks >= 40) ? "Pass" : "Fail";
        System.out.println(result);
    }
}
