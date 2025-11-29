package edu.istad.program.stock.util;

import java.math.BigDecimal;
import java.util.Scanner;

public class InputUtil {

    private static final Scanner scanner = new Scanner(System.in);

    // Read text input
    public static String getText(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine();
    }

    public static BigDecimal getPrice(String prompt) {
        BigDecimal price = new BigDecimal(getText(prompt));
        return price;
    }

    // Read integer safely
    public static int getInt(String prompt) {
        while (true) {
            try {
                ViewUtil.print(prompt + ": ", false);
                String input = scanner.nextLine();
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println("⚠ Invalid number. Try again.");
            }
        }
    }
}
