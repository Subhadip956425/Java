import java.util.Scanner;
import java.lang.Math;

public class ScientificCalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double num1, num2, result;
            System.out.println("Scientific Calculator");
            System.out.println("---------------------");
            System.out.println("Available operations:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Power of");
            System.out.println("6. Square root");
            System.out.println("7. Logarithm");
            System.out.println("8. Sine");
            System.out.println("9. Cosine");
            System.out.println("10. Tangent");

            System.out.print("Enter operation (1-10): ");
            int operation = scanner.nextInt();

            switch(operation) {
                case 1:
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    result = num1 + num2;
                    System.out.println(num1 + " + " + num2 + " = " + result);
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    result = num1 - num2;
                    System.out.println(num1 + " - " + num2 + " = " + result);
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    result = num1 * num2;
                    System.out.println(num1 + " * " + num2 + " = " + result);
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    if (num2 == 0) {
                        System.out.println("Error: division by zero");
                        return;
                    } else {
                        result = num1 / num2;
                        System.out.println(num1 + " / " + num2 + " = " + result);
                        break;
                    }

                case 5:
                    System.out.print("Enter base: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter exponent: ");
                    num2 = scanner.nextDouble();
                    result = Math.pow(num1, num2);
                    System.out.println(num1 + " ^ " + num2 + " = " + result);
                    break;

                case 6:
                    System.out.print("Enter number: ");
                    num1 = scanner.nextDouble();
                    result = Math.sqrt(num1);
                    System.out.println("Square root of " + num1 + " = " + result);
                    break;

                case 7:
                    System.out.print("Enter number: ");
                    num1 = scanner.nextDouble();
                    result = Math.log10(num1);
                    System.out.println("Logarithm of " + num1 + " = " + result);
                    break;

                case 8:
                    System.out.print("Enter angle in degrees: ");
                    num1 = scanner.nextDouble();
                    result = Math.sin(Math.toRadians(num1));
                    System.out.println("Sine of " + num1 + " degrees = " + result);
                    break;

                case 9:
            }
        }
    }
}

