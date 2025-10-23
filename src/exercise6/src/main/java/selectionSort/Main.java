package selectionSort;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in).useLocale(Locale.US);
        int n = inputN(in);
        if (n <= 0) {
            System.out.println("Input error. Size <= 0");
            return;
        }
        float[] num = inputNum(in, n);
        float[] sorted = selectionSort(num);
        output(sorted);

    }


    public static int inputN(Scanner in) {
        boolean validInput = false;
        int n = 0;

        while (!validInput) {
            try {
                n = in.nextInt();
                validInput = true;
            } catch (InputMismatchException exception) {
                System.out.println("Could not parse a number. Please, try again");
                in.nextLine();
            }
        }
        return n;
    }

    public static float[] inputNum(Scanner in, int n) {
        boolean validInput = false;
        float[] num = new float[n];

        while (!validInput) {
            try {
                for (int i = 0; i < n; i++) {
                    num[i] = in.nextFloat();
                }
                validInput = true;
            } catch (InputMismatchException exception) {
                System.out.println("Could not parse a number. Please, try again");
                in.nextLine();
            }
        }

        return num;
    }

    public static float[] selectionSort(float[] num) {
        for (int i = 0; i < num.length; i++) {
            int pos = i;
            float min = num[i];
            for (int j = i + 1; j < num.length; j++) {
                if (num[j] < min) {
                    pos = j;
                    min = num[j];
                }
            }
            num[pos] = num[i];
            num[i] = min;
        }
        return num;
    }

    public static void output(float[] num) {
        for (int i = 0; i < num.length; i++) {
            System.out.printf(Locale.US, "%.1f", num[i]);
            if (i < num.length - 1) {
                System.out.print(" ");
            }
        }
    }
}
