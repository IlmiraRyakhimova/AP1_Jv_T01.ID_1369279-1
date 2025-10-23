package user;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<User> users = new ArrayList<>();

        int n = inputN(scanner);
        for (int i = 0; i < n; i++) {
            String name = scanner.nextLine();
            Integer age = inputAge(scanner);
            if (age != null) {
                users.add(new User(name, age));
            }
        }
        scanner.close();
        String result = users.stream()
                .filter(user -> user.getAge() >= 18)
                .map(User::getName)
                .collect(Collectors.joining(", "));

        System.out.println(result);

    }
    
    public static int inputN(Scanner in) {
        while (true) {
            try {
                return Integer.parseInt(in.nextLine());
            } catch (NumberFormatException exception) {
                System.out.println("Could not parse a number. Please, try again");
            }
        }
    }

    public static Integer inputAge(Scanner in) {
        while (true) {
            try {
                int age = Integer.parseInt(in.nextLine());
                if (age <= 0) {
                    System.out.println("Incorrect input. Age <= 0");
                    return null;
                } else {
                    return age;
                }

            } catch (NumberFormatException exception) {
                System.out.println("Could not parse a number. Please, try again");
            }
        }

    }
}
