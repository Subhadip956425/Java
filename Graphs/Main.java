import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter first number:");
            int num1 = scanner.nextInt();

            System.out.println("Enter second number:");
            int num2 = scanner.nextInt();

            System.out.println("Enter third number:");
            int num3 = scanner.nextInt();

            // Ensure the numbers are unequal
            while (num1 == num2 || num2 == num3 || num1 == num3) {
                System.out.println("Numbers cannot be equal. Please re-enter the numbers.");
                System.out.println("Enter first number:");
                num1 = scanner.nextInt();

                System.out.println("Enter second number:");
                num2 = scanner.nextInt();

                System.out.println("Enter third number:");
                num3 = scanner.nextInt();
            }

            // Find the greatest and smallest numbers
            int greatest = Math.max(Math.max(num1, num2), num3);
            int smallest = Math.min(Math.min(num1, num2), num3);

            System.out.println("Greatest Number: " + greatest);
            System.out.println("Smallest Number: " + smallest);
        }
    }
}