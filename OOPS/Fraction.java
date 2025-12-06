package OOPS;

public class Fraction {

    //Function for addition of fraction
    public static InnerFraction add(InnerFraction f1, InnerFraction f2) {
        int numarator = f1.num*f2.den + f2.num*f1.den;
        int denamarator = f1.den * f2.den;
        InnerFraction f3 = new InnerFraction(numarator, denamarator);
        return f3;
    }

    // Function for multiplication
    public static InnerFraction mul(InnerFraction f1, InnerFraction f2) {
        int numarator = f1.num*f2.num;
        int denamarator = f2.den*f2.den;
        InnerFraction f3 = new InnerFraction(numarator, denamarator);
        return f3;
    }

    // Function for gcd
    public static int gcd(int num, int den) {
        int min = Math.min(num, den);
        for(int i=min; i>=1; i--) {
            if(num%i==0 && den%i==0) {
                return i;
            }
        }
        return min;
    }
    
    public static class InnerFraction {
        int num, den;
    // Constructor
        public InnerFraction(int num, int den) {
            this.num = num;
            this.den = den;
            simplyfy();
        }


        // Function for simplyfy
    public void simplyfy() {
        int hcf = gcd(num, den);
        num /= hcf;
        den /= hcf;
    }
    }

    

    public static void main(String[] args) {
        InnerFraction f1 = new InnerFraction(5, 3);
        System.out.println("Fraction 1 = " + f1.num + "/" + f1.den);

        InnerFraction f2 = new InnerFraction(7, 3);
        System.out.println("Fraction 2 =" +f2.num + "/" + f2.den);
        // f1.simplyfy();
        // System.out.println(f1.num + "/" + f1.den);

        InnerFraction f3 = add(f1, f2);
        System.out.println("Addition result =" + f3.num + "/" + f3.den);

        InnerFraction f4 = mul(f1, f2);
        System.out.println("Multiuplication result =" + f4.num + "/" + f4.den);

        
    }
}
