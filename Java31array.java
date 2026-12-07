//Caden Kirkland
//Making a circumference finder

import java.util.Scanner;

public class Java31array {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Array to store the results for 10 inputs
        String[] results = new String[10];

        // Variable definitions with specified types
        double pi = 3.14;
        int radius;
        double circumference;
        double area;

        // Loop to repeatedly ask user for 10 inputs
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter the radius of a circle (integer) [" + (i + 1) + "/10]: ");
            radius = scanner.nextInt();

            // Perform calculations
            circumference = 2 * pi * radius;
            area = pi * radius * radius;

            // Place the formatted results into the array
            results[i] = String.format(
                    "if the radius of a circle is %d%n" +
                            "then the circumference is %.2f units%n" +
                            "and its area will be %.2f square units.",
                    radius, circumference, area
            );
        }

        // Print out the Array
        System.out.println("All Stored Results");
        for (int i = 0; i < results.length; i++) {
            System.out.println("Circle " + (i + 1) + ":\n" + results[i]);}

        scanner.close();
    }
}

