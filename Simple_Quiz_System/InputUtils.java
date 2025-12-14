package Simple_Quiz_System;

import java.util.Scanner;

public class InputUtils {

    // handles invalid integer input
    public static int readIntSafely(Scanner sc) {
        while (true) {
            try {
                String line = sc.nextLine();
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please enter again: ");
            }
        }
    }
}
