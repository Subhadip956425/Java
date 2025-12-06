public class Opps_Class {
    public static class student{
        String name;
        int roll;
        double percentage;
        // Creating a new data type
        public static void change(student s1) {
            s1.name = "rohan";
        }
    }
    public static void main(String[] args) {
        Getter_Setter s = new Getter_Setter();  // Declaration
        s.name = " Subhadip";       // Initialaization
        s.setRoll(25);
        s.percentage = 97;
        System.out.println(s.name);
        System.out.println(s.getRoll());
    }
}
