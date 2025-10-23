package firstAndLastDigit;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = inputN(in);
        if (n <= 0) {
            System.out.println("Input error. Size <= 0");
            return;
        }
        int[] num = inputNum(in, n);
        int[] res = resArray(num);
        output(res);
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

    public static int[] inputNum(Scanner in, int n) {
        boolean validInput = false;
        int[] num = new int[n];

        while (!validInput) {
            try {
                for (int i = 0; i < n; i++) {
                    num[i] = in.nextInt();
                }
                validInput = true;
            } catch (InputMismatchException exception) {
                System.out.println("Could not parse a number. Please, try again");
                in.nextLine();
            }
        }

        return num;
    }

    public static boolean hasSameFirstAndLastDigit(int x) {
       if (x < 0) return false;
       int lastDigit = x % 10;
       int firstDigit = x;
       while (firstDigit >= 10) {
            firstDigit /= 10;
       }
       return firstDigit == lastDigit;
    }

    public static int[] resArray(int[] num) {
        int[] tempRes = new int[num.length];
        int count = 0;
        int i = 0;

        while (i < num.length) {
            if (hasSameFirstAndLastDigit(num[i])) {
                tempRes[count] = num[i];
                count++;
            }
            i++;
        }
        int[] res = new int[count];
        i = 0;
        while (i < count) {
            res[i] = tempRes[i];
            i++;
        }
        return res;
    }

    public static void output(int[] num) {
        if (num.length == 0) {
            System.out.println("There are no such elements");
        } else {
            int i = 0;
            while (i < num.length) {
                System.out.print(num[i]);
                if (i < num.length - 1) {
                    System.out.print(" ");
                }
                i++;
            }
        }
    }
}
