package com.example.app;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class InputHandlerTest {

    @Mock
    private Scanner scanner;

    private InputHandler handler;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(OutputStream.nullOutputStream()));
        handler = new InputHandler(scanner);
    }

    @AfterEach
    void clear() {
        System.setOut(System.out);
    }

    @Test
    @DisplayName("readNumber возвращает строку в верхнем регистре")
    void readNumberConvertsToUpperCase() {
        when(scanner.nextLine()).thenReturn("ff");

        assertThat(handler.readNumber()).isEqualTo("FF");
    }

    @Test
    @DisplayName("readNumber обрезает пробелы")
    void readNumberTrimsWhitespace() {
        when(scanner.nextLine()).thenReturn("  1010  ");

        assertThat(handler.readNumber()).isEqualTo("1010");
    }

    @Test
    @DisplayName("readBase возвращает корректное основание с первого раза")
    void readBaseReturnsValidBaseImmediately() {
        when(scanner.nextLine()).thenReturn("10");

        int base = handler.readBase("Введите основание: ");

        assertThat(base).isEqualTo(10);
        verify(scanner, times(1)).nextLine();
    }

    @Test
    @DisplayName("readBase повторяет запрос при вводе нечислового значения")
    void readBaseRetriesOnNonNumericInput() {
        when(scanner.nextLine()).thenReturn("abc", "8");

        int base = handler.readBase("Введите основание: ");

        assertThat(base).isEqualTo(8);
        verify(scanner, times(2)).nextLine();
    }

    @Test
    @DisplayName("readBase повторяет запрос если основание меньше 2")
    void readBaseRetriesWhenBaseTooSmall() {
        when(scanner.nextLine()).thenReturn("1", "2");

        int base = handler.readBase("Введите основание: ");

        assertThat(base).isEqualTo(2);
        verify(scanner, times(2)).nextLine();
    }

    @Test
    @DisplayName("readBase повторяет запрос если основание больше 16")
    void readBaseRetriesWhenBaseTooLarge() {
        when(scanner.nextLine()).thenReturn("17", "16");

        int base = handler.readBase("Введите основание: ");

        assertThat(base).isEqualTo(16);
        verify(scanner, times(2)).nextLine();
    }

    @Test
    @DisplayName("readBase принимает граничные значения 2 и 16")
    void readBaseAcceptsBoundaryValues() {
        when(scanner.nextLine()).thenReturn("2");
        assertThat(handler.readBase("")).isEqualTo(2);

        when(scanner.nextLine()).thenReturn("16");
        assertThat(handler.readBase("")).isEqualTo(16);
    }

    @Test
    @DisplayName("readBase повторяет запрос несколько раз до корректного ввода")
    void readBaseRetriesMultipleTimes() {
        when(scanner.nextLine()).thenReturn("abc", "0", "99", "10");

        int base = handler.readBase("Введите основание: ");

        assertThat(base).isEqualTo(10);
        verify(scanner, times(4)).nextLine();
    }

    @ParameterizedTest(name = "\"{0}\" -> true")
    @ValueSource(strings = {"да", "д", "yes", "y", "ДА"})
    @DisplayName("readContinue возвращает true для положительных ответов")
    void readContinueReturnsTrueForPositiveAnswers(String input) {
        when(scanner.nextLine()).thenReturn(input);

        assertThat(handler.readContinue()).isTrue();
    }

    @ParameterizedTest(name = "\"{0}\" -> false")
    @ValueSource(strings = {"нет", "no", "n", "", "maybe"})
    @DisplayName("readContinue возвращает false для остальных ответов")
    void readContinueReturnsFalseForOtherAnswers(String input) {
        when(scanner.nextLine()).thenReturn(input);

        assertThat(handler.readContinue()).isFalse();
    }
}
