package order;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextInt()) {
            System.out.println("Input error");
            return;
        }
        int count = 1;
        int prev = in.nextInt();

        while (in.hasNext()) {
            if (!in.hasNextInt()) {
                break;
            }
            int current = in.nextInt();
            count++;
            if (current <= prev) {
                System.out.println("The sequence is not ordered from the ordinal number of the number " + count);
                return;
            }
            prev = current;
        }
        System.out.println("The sequence is ordered in ascending order");
    }
}
