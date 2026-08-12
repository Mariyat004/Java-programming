package tutorial5;
import java.util.Vector;
class FindLargestNumber {
    public static void main(String[] args) {
        Vector<Integer> values = new Vector<Integer>();

        values.add(25);
        values.add(60);
        values.add(15);
        values.add(80);
        values.add(45);

        int max = values.get(0);

        for (int value : values) {
            if (value > max) {
                max = value;
            }
        }

        System.out.println("Largest number = " + max);
    }
}
