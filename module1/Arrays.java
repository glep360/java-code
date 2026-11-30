package module1;

public class Arrays {
    public static void main(String[] args) {

        // Create an array with values
        int[] marks = {70, 85, 90, 65, 50};

        // Access by index (starts at 0, like Python)
        System.out.println(marks[0]);          // 70
        System.out.println(marks[4]);          // 50

        // Change a value
        marks[1] = 88;

        // Length (no brackets after length, unlike Python's len())
        System.out.println("Size: " + marks.length);

        // Loop through with a for loop
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Index " + i + ": " + marks[i]);
        }

        // Enhanced for loop (like Python's for x in list)
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        System.out.println("Total: " + total);
        System.out.println("Average: " + (double) total / marks.length);

        // Create an empty array of a fixed size (fills with 0)
        int[] numbers = new int[3];
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;

        // String array
        String[] names = {"Ankit", "Rahul", "Priya"};
        for (String n : names) {
            System.out.println(n);
        }

        // 2D array (rows and columns)
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println(grid[1][2]);        // 6

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                System.out.print(grid[r][c] + " ");
            }
            System.out.println();
        }
    }
}
