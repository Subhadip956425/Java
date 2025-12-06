package OOPS;

public class StudentClass {
    public static void main(String[] args) {
        
        // using constructor
        System.out.println(Student.getNumberofStudents());

        Student s1 = new Student("Subhadip", 25, 92.2);
        System.out.println(s1.name);
        System.out.println(s1.getrno());
        System.out.println(s1.parcentage);

        System.out.println(Student.getNumberofStudents());

        Student s2 = new Student("Subhadip", 25, 92.2);
        System.out.println(s2.name);
        System.out.println(s2.getrno());
        System.out.println(s2.parcentage);

        System.out.println(Student.getNumberofStudents());
    }
}
