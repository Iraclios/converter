package com.example.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Translator {

    private static final Logger logger = LoggerFactory.getLogger(Translator.class);
    private static final int MIN_BASE = 2;
    private static final int MAX_BASE = 16;
    private static final char[] DIGITS = "0123456789ABCDEF".toCharArray();

    public String translate(String number, int fromBase, int toBase) {
        logger.debug("Translating {} from base {} to base {}", number, fromBase, toBase);
        validateBase(fromBase);
        validateBase(toBase);
        int decimal = toDecimal(number.toUpperCase(), fromBase);
        return fromDecimal(decimal, toBase);
    }

    private void validateBase(int base) {
        if (base < MIN_BASE || base > MAX_BASE) {
            logger.warn("Invalid base: {}", base);
            throw new IllegalArgumentException(
                    "Основание должно быть в диапазоне " + MIN_BASE + "-" + MAX_BASE + ", получено: " + base);
        }
    }

    private int toDecimal(String number, int base) {
        int result = 0;
        for (int i = 0; i < number.length(); i++) {
            char ch = number.charAt(i);
            int digit = digitValue(ch, base);
            result = result * base + digit;
        }
        return result;
    }

    private int digitValue(char ch, int base) {
        int value;
        if (ch >= '0' && ch <= '9') {
            value = ch - '0';
        } else if (ch >= 'A' && ch <= 'F') {
            value = ch - 'A' + 10;
        } else {
            throw new NumberFormatException("Недопустимый символ: " + ch);
        }
        if (value >= base) {
            throw new NumberFormatException(
                    "Символ '" + ch + "' недопустим для системы счисления с основанием " + base);
        }
        return value;
    }

    private String fromDecimal(int number, int base) {
        if (number == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        while (number > 0) {
            sb.append(DIGITS[number % base]);
            number /= base;
        }
        return sb.reverse().toString();
    }
}
