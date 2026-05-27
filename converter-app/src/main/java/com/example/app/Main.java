package com.example.app;

import com.example.core.Translator;

import java.util.Scanner;

/**
 * Постановка задачи:
 * Разработать консольное приложение для конвертации чисел
 * между различными системами счисления.
 * <p>
 * Программа должна:
 * - принимать от пользователя число в исходной системе счисления
 * - принимать исходное и целевое основание (от 2 до 16)
 * - выводить результат конвертации
 * - обрабатывать ошибки ввода (недопустимые символы, неверное основание)
 * - поддерживать повторный ввод до завершения работы пользователем
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConversionApp app = new ConversionApp(new InputHandler(scanner), new ConverterService(new Translator()));
        app.run();
        scanner.close();
    }
}
