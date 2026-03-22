package kolos2_zad5;

public class TestGuitar {


    public static <T extends Guitar> boolean compareObjects(Object o1, Object o2) {
        return o1.getClass() == o2.getClass();
    }


    public static void main(String[] args) {
        Guitar g1 = new Guitar();
        Guitar g2 = new Guitar();

        ElectricGuitar e1 = new ElectricGuitar();


        System.out.println(compareObjects(g1, g2));
        System.out.println(compareObjects(e1, g2));
    }

}
