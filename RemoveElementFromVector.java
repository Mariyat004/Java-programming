package tutorial5;
import java.util.Vector;
class RemoveElementFromVector {
    public static void main(String[] args) {
        Vector<String> colors = new Vector<String>();

        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");

        colors.remove("Green");

        System.out.println("Vector after removing Green:");
        System.out.println(colors);
    }
}