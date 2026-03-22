package kolos2_3zad;

public class Rectangle implements Drawable{

    double x, y;

    public Rectangle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void draw() {
        System.out.println("obwod: " + (2 * x + 2 * y));
    }



}
