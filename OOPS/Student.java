package OOPS;

public class Student {
    public static final char[] getNumberofStudents = null;
    String name;
    private int rno;
    double parcentage;
    final String collegeName = "TIB";   // use final key word can't change the variable value
    private static int nubmer_of_students;      // Create a static memory allocation



    // Constructor
    // Empty constructor or default constructor
    // Always make a empty constructor to avoid error when the main constructor is not used. So that we can initialize value without constructor
    public Student() {    

    }
    // Main constructor
    public Student(String naam, int roll, double per) {
        name = naam;
        rno = roll;
        parcentage = per;
        nubmer_of_students ++;   
    }

    // Getter function 
    public int getrno() {
        return rno;
    }
    //Getter function with static function  =>   Static function used if we want to access a function in the class through just classNmae.function without cfreating object
    public static int getNumberofStudents() {
        return nubmer_of_students;
    }
    // Stter function
    public void setrno(int Rno) {
        rno = Rno;
    }
}
