package kolos2_2zad;

import java.util.ArrayList;
import java.util.Collections;

public class TestPerson {


    public static void main(String[] args) {
        ArrayList<Person>  people= new ArrayList<>();

        people.add(new Person("antek", 18));
        people.add(new Person("lubomira", 66));
        people.add(new Person("michal", 41));

        Collections.sort(people);


        for(Person p: people) {
            System.out.println(p);
        }



    }
}
