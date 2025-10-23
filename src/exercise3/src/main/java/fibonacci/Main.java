package fibonacci;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = input(in);
        in.close();
        if (n < 0) {
            System.out.println("n should be positive");
            return;
        } else if (n > 48) {
            System.out.println("Too large n");
            return;
        }
        int res = fib(n);
        output(res);

    }

    public static int input(Scanner in) {
        while (true) {
            try {
                return in.nextInt();
            } catch (InputMismatchException exception) {
                System.out.println("Could not parse a number. Please, try again");
                in.nextLine();
            }
        }
    }

    public static int fib(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        return fib(n - 1) + fib(n - 2);
    }

    public static void output(int n) {
        System.out.println(n);
    }
}





