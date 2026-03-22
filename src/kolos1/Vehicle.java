import java.util.Objects;

public class Vehicle {
    String brand;
    String model;
    double topSpeed;

    public Vehicle(){}

    public Vehicle(String brand, String model, double topSpeed){
        this.brand = brand;
        this.model = model;
        this.topSpeed = (topSpeed <0) ? 0 : topSpeed;
    }

    @Override
    public String toString() {
        return "brand [" + brand + "] model [" + model + "] topSpeed [" + topSpeed + "]" ;

    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return Double.compare(topSpeed, vehicle.topSpeed) == 0 && Objects.equals(brand, vehicle.brand) && Objects.equals(model, vehicle.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, topSpeed);
    }

    public void drive(){
        System.out.println("Pojazd jedzie");
    }

    public static void main(String[] args) {

    }

}
