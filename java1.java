import java.io.*;
import java.util.*;

public class java1 {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        /* Enter your code here. Print output to STDOUT. */
        
        int half = A.length() / 2;
        if(A.substring(0, half) == A.substring(-1, 0)) {
            System.out.println("Yes");
        }
    }
}
