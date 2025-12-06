import java.util.Scanner;

public class Nested_Switch {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int id = sc.nextInt();
            String name = sc.nextLine();

            switch (id) {
                case 1 -> System.out.println("Subhadip");
                case 2 -> System.out.println("Animesh");
                case 3 -> System.out.println("Suman");
                case 4 -> {
                    System.out.println("Please enter name: ");
                    switch (name) {
                        case "Subhadip" -> System.out.println("Roll 1");
                        case "Animesh" -> System.out.println("Roll 2");
                        case "Suman" -> System.out.println("Roll 3");
                        default -> System.out.println("Please enter valid name"); 
                        }
                }
                default -> System.out.println("Please enter valid id");
            }
        }
    }
    
}
