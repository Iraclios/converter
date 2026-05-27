package com.example.app;

public class ConversionApp {
    private final InputHandler inputHandler;
    private final ConverterService service;

    public ConversionApp(InputHandler inputHandler, ConverterService service) {
        this.inputHandler = inputHandler;
        this.service = service;
    }

    public void run() {
        System.out.println("=== Конвертер систем счисления (основания 2-16) ===");

        do {
            String number = inputHandler.readNumber();
            int fromBase = inputHandler.readBase("Введите исходную систему счисления (2-16): ");
            int toBase = inputHandler.readBase("Введите целевую систему счисления (2-16): ");
            ConversionResult result = service.convert(number, fromBase, toBase);
            System.out.println("Результат: " + result);
        } while (inputHandler.readContinue());

        System.out.println("До свидания!");
    }
}
