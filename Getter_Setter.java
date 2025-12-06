public class Getter_Setter {
        String name;
        private int Rollno;
        double percentage;

        // Getter function
        public int getRoll() {
            return Rollno;
        }
        // Setter function
        public void setRoll(int x) {
            Rollno = x;
        }

        public static void main(String[] args) {
            Getter_Setter s = new Getter_Setter();  // Declaration
            System.out.println(s.getRoll());  // Getter function
            
        }
}
