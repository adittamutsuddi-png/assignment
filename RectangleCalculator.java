import java.util.Scanner;

public class RectangleCalculator {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt user for length and width
        System.out.print("Enter the length of the rectangle: ");
        double length = scanner.nextDouble();

        System.out.print("Enter the width of the rectangle: ");
        double width = scanner.nextDouble();

        // Calculations
        double area = length * width;
        double perimeter = 2 * (length + width);

        // Display results
        System.out.printf("Area of the rectangle: %.2f%n", area);
        System.out.printf("Perimeter of the rectangle: %.2f%n", perimeter);

        // Close the scanner
        scanner.close();
    }
}
