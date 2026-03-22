package kolos2_3zad;



public class Circle implements Drawable{
    double radius;


    public Circle(double radius) {
        this.radius = radius;
    }


    public void draw(){
        System.out.println("obwod: " + (2 * Math.PI * radius));
    };

}
