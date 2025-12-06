
import java.util.Scanner;

public class Function {
    public static void main(String[] args) {

        //Output for function sum
        //int ans = sum();
        //System.out.println(sum);

        // Output for fuinction sum2
        int ans = sum2(5, 10);
        System.out.println(ans);
    }

    //Create sum function
    static int sum() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter number a: ");
            int a = sc.nextInt();
            System.out.println("Enter number b: ");
            int b = sc.nextInt();
            int sum = a + b;
            return sum;
        }                                                                  
    }

    // Function with arguments
    static int sum2(int c, int d) {
        int sum2 = c + d;
        return sum2;
    }
    
}

// In java only call by value
                                         // SCOPE
//A variable is access in only this function where it is only initialize.    When value is initialize scope will begin 


                                         // BLOCK SCOPE
//When a value is initialized in the main function it can't be initialize again in block scope it only can be modified only i.e anything initialize outside the block can't initialize inside the block only can use inside the block
//When a value is initialize in block scope it only access in block scope only not in main function i.e anything initialize inside the block can't use outside the block, it can be initialize outside