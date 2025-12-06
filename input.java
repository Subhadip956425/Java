import java.util.*;

public class input{
public static void main(String[] args) {
 try (Scanner s1 = new Scanner(System.in)) {
    int num = s1.nextInt();
     String ans;
     ans = (num % 2 == 0) ? "even" : "odd";
     System.out.println(ans);
}  
}
}