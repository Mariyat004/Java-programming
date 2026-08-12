package Lab1;
import java.util.Scanner;

class Fibonacci {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int limit;
        int a = 0, b = 1, c;

        System.out.print("Enter the limit: ");
        limit = sc.nextInt();

        while (a <= limit) {
            System.out.print(a + " ");
            c = a + b;
            a = b;
            b = c;
        }
        sc.close(); 
        }
}