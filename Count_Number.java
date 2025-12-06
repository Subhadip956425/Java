import java.util.Scanner;

public class Count_Number {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int num = sc.nextInt();
            int count = 0;
            while (num > 0) {
                int rem = num % 10;
                if (rem == 5) {
                    count++;
                }
                num /= 10;
            }
            System.out.println("The no of 5 is:" + count);
        }
    }
    
}
