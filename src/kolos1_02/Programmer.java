package kolos1_02;

import java.util.Objects;

public class Programmer extends Human {

    int yearsOfExpierience;

    public Programmer(){}


    public Programmer(String firstName, String lastName, int age, int yearsOfExpierience) {
        super(firstName, lastName, age);
        this.yearsOfExpierience = (yearsOfExpierience < 0) ? 0 : yearsOfExpierience;
    }

    @Override
    public String toString() {
        return "firstName: " + firstName + ", lastName: " + lastName + ", age: " + age + ", yearsOfExpierience: " + yearsOfExpierience;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Programmer that = (Programmer) o;
        return yearsOfExpierience == that.yearsOfExpierience;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), yearsOfExpierience);
    }

    public void getOlder(int newAge){
        super.getOlder(newAge);

        yearsOfExpierience+=newAge;
    }

}
