import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String fruit = sc.next();

            switch (fruit) {
                case "Mango":
                System.out.println("King of Fruits");
                break;
                case "Grapes":
                System.out.println("Small fruits");
                break;
                case "Orange":
                System.out.println("Round fruits");
                break;
                default:
                System.out.println("Please enter a valid fruit");
            }
        }
    }
    
}
