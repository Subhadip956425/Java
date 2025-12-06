
public class Constructor {

    public class cons {
        private String name;
        private int roll;
        private double percentage;
    // Constructor
    public void _constructor(String name, int roll, double percentage) {
        this.name = name;
        this.roll = roll;
        this.percentage = percentage;
    }
    // Getter method to access the properties of the constructor
    public String getName() {
        return name;
    }
    public int getRoll() {
        return roll;
    }
    public double getPer() {
        return percentage;
    }
}

    // Constructor
    public static void main(String[] args) {
        _constructor s = new _constructor("Subhadip", 99, 25.2);
        System.out.println(s.name);
        System.out.println(s.roll);
        System.out.println(s.percentage);
    }
}
