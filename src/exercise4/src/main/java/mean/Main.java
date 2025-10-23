package mean;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = inputN(in);
        if (n <= 0) {
            System.out.println("Input error. Size <= 0");
            return;
        }
        int[] num = inputNum(in, n);
        in.close();
        boolean hasNegative = false;
        for (int i = 0; i < n; i++) {
            if (num[i] < 0) {
                hasNegative = true;
                break;
            }
        }
        if (hasNegative) {
            float mean = countMean(num);
            output(mean);
        } else {
            System.out.println("There are no negative elements");
        }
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

    public static float countMean(int[] num) {
        int sum = 0;
        int count = 0;
        for (int j : num) {
            if (j < 0) {
                sum += j;
                count++;
            }
        }
        return (float) sum / count;
    }

    public static void output(float res) {
        if (res  == (int)res) {
            System.out.println((int)res);
        } else {
            System.out.println(res);
        }
    }
}
