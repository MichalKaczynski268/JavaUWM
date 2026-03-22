public class Main {
    public static void main(String[] args) {


        Vehicle v1 = new Vehicle("bmw", "a7", 240);
        Vehicle v2 = new Vehicle("bmw", "a6", 160);
        Vehicle v3 = new Vehicle("bmw", "a5", 199);


        Car car1 = new Car("bmw", "a7", 240, 4);

        System.out.println(v1);
        System.out.println(car1);

        System.out.println(v1.equals(v2));
        car1.drive();
    }
}
