package com.example.core;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TranslatorTest {

    private Translator translator;

    @BeforeEach
    void setUp() {
        translator = new Translator();
    }

    @DisplayName("Корректная конвертация чисел между системами счисления")
    @ParameterizedTest(name = "{0} из {1} -> {2} = {3}")
    @CsvSource({
        "255, 10, 16, FF",
        "0, 10, 16, 0",
        "10, 10, 16, A",
        "10, 10, 2, 1010",
        "1, 10, 2, 1",
        "1010, 2, 10, 10",
        "11111111, 2, 10, 255",
        "FF, 16, 10, 255",
        "ff, 16, 10, 255",
        "11111111, 2, 16, FF"
    })
    void translatesCorrectly(String input, int fromBase, int toBase, String expected) {
        String result = translator.translate(input, fromBase, toBase);

        assertThat(result).isEqualTo(expected);
    }

    @DisplayName("Выбрасывает IllegalArgumentException при некорректном основании")
    @ParameterizedTest(name = "Основание {1} -> {2}")
    @CsvSource({"10, 1, 10", "10, 10, 17", "10, -1, 2", "10, 2, 100"})
    void throwsOnInvalidBase(String input, int fromBase, int toBase) {
        assertThatThrownBy(() -> translator.translate(input, fromBase, toBase))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("Выбрасывает NumberFormatException при некорректных символах")
    @ParameterizedTest(name = "{0} для основания {1}")
    @CsvSource({"2, 2", "XYZ, 16", "89, 8", "G, 16"})
    void throwsOnInvalidCharacters(String input, int fromBase) {
        assertThatThrownBy(() -> translator.translate(input, fromBase, 10)).isInstanceOf(NumberFormatException.class);
    }

    @Test
    @DisplayName("Конвертация туда-обратно сохраняет значение")
    void preservesValueAfterRoundTripConversion() {
        String original = "101010";

        String hex = translator.translate(original, 2, 16);
        String result = translator.translate(hex, 16, 2);

        assertThat(result).isEqualTo(original);
    }
}
