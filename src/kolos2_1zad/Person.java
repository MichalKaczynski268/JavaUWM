package kolos2_1zad;

public class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = (age < 0) ? 0 : age;
    }

    public boolean isAdult(){
        return age>= 18;
    }
}
