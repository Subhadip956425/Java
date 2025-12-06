import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
     try (Scanner sc = new Scanner(System.in)) {
        int num = sc.nextInt();
         while (num > 0) {
            int rem = num % 10;
            System.out.print(rem);
            num /= 10;
         }
    }   
    }
}


// char op = sc.next().trim.charAt(0);        it's take only first index
