package project;

import java.util.Arrays;
import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean repeat;
        do {
            System.out.println("Age");
            int age = scanner.nextInt();

            System.out.println("Into Notes:");
            int firtsNote = scanner.nextInt();
            int secondsNote = scanner.nextInt();
            int thirdNote = scanner.nextInt();
            int sumNotes = firtsNote + secondsNote + thirdNote;
            double average = sumNotes / 3.0;
            if (average>=6) {
                System.out.println("You passed with an average of: " + average);
            } else {
                System.out.println("You failed with an average of: " + average);
            }
            System.out.println("Do you want to repeat the program? 1.Yes 2.No");
            int option = scanner.nextInt();
            repeat = option == 1;
        } while (repeat);
        System.out.println("End of the program.");
        scanner.close();
    }
}
