import java.util.Scanner;

public class MultiDim_Array {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // Accepting row and column size
            System.out.print("Enter the number of rows: ");
            int rows = scanner.nextInt();

            System.out.print("Enter the number of columns: ");
            int columns = scanner.nextInt();

            // Creating a 2D array
            int[][] array = new int[rows][columns];

            // Accepting values for the 2D array
            System.out.println("Enter the values for the 2D array:");



            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    System.out.print("Enter value for position [" + i + "][" + j + "]: ");
                    array[i][j] = scanner.nextInt();
                }
            }

            // Printing the 2D array
            System.out.println("The 2D array is:");

      /*for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    System.out.print(array[i][j] + " ");
                }
                System.out.println(); // Move to the next line for the next row
            }

            scanner.close(); */

            // Output using Enhanced for loop

            for (int[] a : array) {
                System.out.println(java.util.Arrays.toString(a));
            }
        }
    }
}
