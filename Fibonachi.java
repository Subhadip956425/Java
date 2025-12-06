public class Fibonachi {
    public static void main(String[] args) {
        System.out.println(fibo(4));
    }

    // Function for fibonachi number
    static int fibo(int n)
    {
        // Base of recursion
        if (n < 2) {
            return n;
        }

        return fibo(n-1) + fibo(n-2);  // This is tail recursion
    }
    
}
