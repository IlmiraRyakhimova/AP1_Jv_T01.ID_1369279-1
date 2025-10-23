package maxMin;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;
import java.io.PrintWriter;

public class Main {
    public static void main (String[] args)  {
        Scanner in = new Scanner(System.in);
        String filePath = getFilePath(in);
        in.close();
        Scanner fileReader;
        try {
            fileReader = new Scanner(new File(filePath)).useLocale(Locale.US);
        } catch (FileNotFoundException exception) {
            System.out.println("Input error. File doesn't exist");
            return;
        }
        int n = readN(fileReader);
        if (n <= 0) {
            System.out.println("Input error. Size <= 0");
            return;
        }

        float[] num = readNum(fileReader, n);
        fileReader.close();

        if (num == null) {
            return;
        }
        maxMin(num);
        output(n, num);


    }

    public static String getFilePath(Scanner in) {
        return in.nextLine();
    }

    public static int readN(Scanner fileReader) {
        return fileReader.nextInt();
    }

    public static float[] readNum(Scanner fileReader, int n) {
        float[] num = new float[n];
        int count = 0;

         while (count < n && fileReader.hasNext()) {
            if (fileReader.hasNextFloat()) {
                num[count] = fileReader.nextFloat();
                count++;
            } else {
                fileReader.next();
            }

         }
        if (count < n) {
            System.out.println("Input error. Insufficient number of elements");
            return null;
        }

        return num;
    }

    public static void maxMin(float[] num) {
        float max = num[0];
        float min = num[0];
        for (int i = 1; i < num.length; i++) {
            if (num[i] > max) {
                max = num[i];
            }
            if (num[i] < min) {
                min = num[i];
            }
        }

        try {
            PrintWriter writer = new PrintWriter("result.txt");
            writer.printf(Locale.US, "%.1f %.1f", min, max);
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("Cannot write in file");
        }

    }

    public static void output (int n, float[] num) {
        System.out.println(n);
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i]);
            if (i < num.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println("\nSaving min and max values in file");
    }

}
