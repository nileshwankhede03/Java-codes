import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    public static void main(String[] args) {
        List<String> cart = new ArrayList<>();

        cart.add("NoteBook");
        cart.add("Pen");
        cart.add("NoteBook"); // buying two notebooks, duplicates are fine

        cart.remove("Pen");

        for (String item : cart) {
            System.out.println("In cart : " + item);
        }

        System.out.println("Total items : " + cart.size());
    }
}
