package kolos1_02;

public class Main {

    public static void main(String[] args) {
        Human h1 = new Human("fasfas", "fsaf", 12);
        Human h2 = new Human("fwqf", " rwqfq", 16);

        Programmer p1 = new Programmer("fsafasf", "sfafasf", 12, 142);
        Programmer p2 = new Programmer("fsafasf", "sfafasf", 12, 142);


        System.out.println(h1.equals(h2));
        System.out.println(h1);

        System.out.println(p1.equals(p2));
        System.out.println(p1);


    }
}
