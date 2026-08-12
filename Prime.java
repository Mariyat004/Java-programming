package Lab1;
import java.util.Scanner;

class Prime {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n, i;
        boolean prime = true;

        System.out.print("Enter a number: ");
        n = sc.nextInt();

        if (n <= 1) {
            prime = false;
        } else {
            for (i = 2; i <= n / 2; i++) {
                if (n % i == 0) {
                    prime = false;
                    break;
                }
            }
        }

        if (prime)
            System.out.println(n + " is Prime");
        else
            System.out.println(n + " is Not Prime");
        sc.close();
    }
}
