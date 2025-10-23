package triangle;
import java.util.Scanner;
import java.util.Locale;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in).useLocale(Locale.US);
        boolean validInput = false;
        float[] p = new float[6];
        while(!validInput) {
            try {
                for (int i = 0; i < 6; i++) {
                    p[i] = in.nextFloat();
                }
                validInput = true;
            } catch (InputMismatchException exception) {
                System.out.println("Could not parse a number. Please, try again");
                in.nextLine();
            }
        }
        in.close();

        double AB = Math.sqrt(Math.pow(p[2] - p[0], 2) + Math.pow(p[3] - p[1], 2));
        double AC =  Math.sqrt(Math.pow(p[4] - p[0], 2) + Math.pow(p[5] - p[1], 2));
        double BC = Math.sqrt(Math.pow(p[4] - p[2], 2) + Math.pow(p[5] - p[3], 2));


        double areaValue = (p[2] - p[0]) * (p[5] - p[1]) - (p[3] - p[1]) * (p[4] - p[0]);
        boolean isDegenerate = Math.abs(areaValue) < 1e-10;
        double max = Math.max(AB, Math.max(AC, BC));
        double sumOfTwo = (AB + AC + BC) - max;
        boolean isTriangle = !isDegenerate && sumOfTwo > max - 1e-10;

        if (isTriangle) {
            System.out.printf(Locale.US, "Perimeter: %.3f", AB + AC + BC);
        } else {
            System.out.println("It's not a triangle");
        }
    }
}
