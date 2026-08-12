package Lab1;
import java.util.Scanner;

class ReverseNumber {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n, rev = 0;

        System.out.print("Enter a number: ");
        n = sc.nextInt();

        for (; n != 0; n = n / 10) {
            int digit = n % 10;
            rev = rev * 10 + digit;
        }

        System.out.println("Reverse = " + rev);
        sc.close();
    }
}
