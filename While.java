import java.util.Scanner;

public class While {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int num = sc.nextInt();
            int n = 1;
            while (n <= num) {
                System.out.print(n + " ");
                n += 1;
            }
        }

    }
    
}
