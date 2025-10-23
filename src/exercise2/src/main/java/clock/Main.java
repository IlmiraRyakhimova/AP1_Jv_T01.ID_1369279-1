package clock;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
       int n = input(in);
       if (n < 0) {
           System.out.println("Incorrect time");
           return;
       }
       int[] time = hms(n);
       output(time);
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

    public static int[] hms(int totalSec) {
        int hours = totalSec / 3600;
        int min = (totalSec / 60) % 60;
        int sec = totalSec % 60;
        return new int[]{hours, min, sec};
    }

    public static void output (int[] time) {
        System.out.printf("%02d:%02d:%02d", time[0], time[1], time[2]);
    }
}
