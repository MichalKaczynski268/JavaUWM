package kolos2_3zad;

public class DrawingBoard {
    private Drawable drawable;

    public void setDrawable(Drawable drawable){
        this.drawable = drawable;
    }



    public void display(){
        drawable.draw();
    }

}
