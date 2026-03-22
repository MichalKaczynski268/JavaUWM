import java.util.Objects;

public class Car  extends Vehicle{
    int numberOfDoors;

    public Car(){}

    public Car(String brand, String model, double topSpeed, int numberOfDoors){
        super(brand, model, topSpeed);
        this.numberOfDoors = (numberOfDoors < 0) ? 4 : numberOfDoors;
    }

    @Override
    public String toString() {
        return super.toString() + ", numberOfDoors [" + numberOfDoors + "]";
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Car car = (Car) o;
        return numberOfDoors == car.numberOfDoors;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numberOfDoors);
    }


    public void drive(){
        super.drive();
        System.out.println("tym pojazdem jest samochod");
    }
}
