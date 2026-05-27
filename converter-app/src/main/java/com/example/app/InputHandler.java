package com.example.app;

import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InputHandler {

    private static final Logger logger = LoggerFactory.getLogger(InputHandler.class);
    private static final int MIN_BASE = 2;
    private static final int MAX_BASE = 16;
    private final Scanner scanner;

    public InputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readNumber() {
        System.out.print("Введите число: ");
        String input = scanner.nextLine().trim().toUpperCase();
        logger.debug("User entered number: {}", input);
        return input;
    }

    public int readBase(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int base = Integer.parseInt(input);
                if (base < MIN_BASE || base > MAX_BASE) {
                    System.out.println(
                            "Основание должно быть в диапазоне " + MIN_BASE + "-" + MAX_BASE + ". Попробуйте снова.");
                    continue;
                }
                logger.debug("User entered base: {}", base);
                return base;
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число. Попробуйте снова.");
            }
        }
    }

    public boolean readContinue() {
        System.out.print("Продолжить? (да/нет): ");
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("да") || input.equals("д") || input.equals("yes") || input.equals("y");
    }
}
