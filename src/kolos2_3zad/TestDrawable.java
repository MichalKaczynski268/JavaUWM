package kolos2_3zad;

public class TestDrawable {


    public static void main(String[] args) {

        DrawingBoard board = new DrawingBoard();


        board.setDrawable(new Circle(5));
        board.display();
        
        board.setDrawable(new Rectangle(5, 5));
        board.display();

    }
}
