package com.example.app;

/**
 * DTO — результат конвертации числа.
 */
public class ConversionResult {

    private final String inputNumber;
    private final int fromBase;
    private final int toBase;
    private final String result;
    private final boolean success;
    private final String errorMessage;

    private ConversionResult(
            String inputNumber, int fromBase, int toBase, String result, boolean success, String errorMessage) {
        this.inputNumber = inputNumber;
        this.fromBase = fromBase;
        this.toBase = toBase;
        this.result = result;
        this.success = success;
        this.errorMessage = errorMessage;
    }

    public static ConversionResult success(String inputNumber, int fromBase, int toBase, String result) {
        return new ConversionResult(inputNumber, fromBase, toBase, result, true, null);
    }

    public static ConversionResult failure(String inputNumber, int fromBase, int toBase, String errorMessage) {
        return new ConversionResult(inputNumber, fromBase, toBase, null, false, errorMessage);
    }

    public String getInputNumber() {
        return inputNumber;
    }

    public int getFromBase() {
        return fromBase;
    }

    public int getToBase() {
        return toBase;
    }

    public String getResult() {
        return result;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    @Override
    public String toString() {
        if (success) {
            return inputNumber + " (основание " + fromBase + ") = " + result + " (основание " + toBase + ")";
        } else {
            return "Ошибка: " + errorMessage;
        }
    }
}
