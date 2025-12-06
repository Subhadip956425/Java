public class Opps {
    public static void main(String[] args) {
        Pen p1 = new Pen(); // Created a new Pen object called p1
        p1.setColour("Blue");
        System.out.println(p1.colour);
        p1.setTip("5");
        System.out.println(p1.tip);

    }
}

class Pen {
    String colour;
    int tip;
    void setColour(String newColour) {
        colour = newColour;
    }

    void setTip(String string) {

    }

}

