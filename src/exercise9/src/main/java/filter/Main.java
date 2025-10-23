package filter;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = inputN(in);
        ArrayList<String> list = inputList(in, n);
        String subString = inputSubString(in);
        in.close();
        filter(list, subString);
    }

    public static int inputN(Scanner in) {
        int n = in.nextInt();
        in.nextLine();
        return n;

    }

    public static ArrayList<String> inputList(Scanner in, int n) {
        ArrayList<String> list = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            String input = in.nextLine();
            list.add(input);
        }
        return list;
    }

    public static String inputSubString(Scanner in) {
        return in.nextLine();
    }

    public static void filter(ArrayList<String> list, String subString) {

        list.removeIf(s -> !s.contains(subString));
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
            if (i < list.size() - 1) {
                System.out.print(", ");
            }
        }
    }



}
