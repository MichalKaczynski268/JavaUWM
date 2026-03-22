package kolos2_zad4;

import java.util.Random;

public class NewExceptionTest {

    public static void tryYourLuck() {
        Random random = new Random();
        if (random.nextBoolean()) {
            System.out.println("Udało się!");
        } else {
            throw new BadLuckException();
        }
    }

    public static void main(String[] args) {
        try {
            tryYourLuck();
        } catch (BadLuckException e) {
            System.out.println("lalalla");
        }
    }
}
