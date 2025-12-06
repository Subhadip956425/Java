import java.util.Scanner;

public class For {
    public static void main(String[] args) {
        
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int num;
            for(num = 0; num <=n; num++)
            {
                System.out.print(num + " ");
            }
        }
    }
    
}
