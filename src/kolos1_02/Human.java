package kolos1_02;

import java.util.Objects;

public class Human {

    String firstName;
    String lastName;
    int age;

    public Human(){}

    public Human(String firstName, String lastName, int age){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = (age < 0) ? 0 : age;
    }

    @Override
    public String toString() {
        return "firstName: [" + firstName + "], lastName: [" + lastName + "], age: [" + age + "] ";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Human human = (Human) o;
        return age == human.age && Objects.equals(firstName, human.firstName) && Objects.equals(lastName, human.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, age);
    }

    public void getOlder(int newAge){
        age += newAge;
        System.out.println("new Age: " + age);
    }


}
