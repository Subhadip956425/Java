import java.util.Scanner;

public class Switch2 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int day = sc.nextInt();

            switch (day) {
                case 1 -> System.out.println("Sunday");
                case 2 -> System.out.println("Monday");
                case 3 -> System.out.println("Tuesday");
                case 7 -> System.out.println("Wednesday");
                case 4 -> System.out.println("Thirsday");
                case 5 -> System.out.println("Friday");
                case 6 -> System.out.println("Saturday");
                default -> System.out.println("Please enter a valid day");
            }
            switch (day) {
                case 2,3,4,5 -> System.out.println("Week day");
                case 1,6 -> System.out.println("WEkwnd day");
                default -> System.out.println("Please enter a valid day");
            }
        }
    }
    
}
