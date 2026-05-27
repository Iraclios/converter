package com.example.app;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.core.Translator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ConverterServiceTest {

    @Mock
    private Translator translator;

    private ConverterService service;

    @BeforeEach
    void setUp() {
        service = new ConverterService(translator);
    }

    @Test
    void returnsSuccessResultWhenTranslatorSucceeds() {
        when(translator.translate("FF", 16, 10)).thenReturn("255");

        ConversionResult result = service.convert("FF", 16, 10);

        verify(translator).translate("FF", 16, 10);

        assertThat(result.isSuccess()).isTrue();
        assertThat(result.getResult()).isEqualTo("255");
        assertThat(result.getInputNumber()).isEqualTo("FF");
        assertThat(result.getFromBase()).isEqualTo(16);
        assertThat(result.getToBase()).isEqualTo(10);
    }

    @Test
    void returnsFailureWhenTranslatorThrowsNumberFormatException() {
        when(translator.translate("2", 2, 10)).thenThrow(new NumberFormatException("Недопустимый символ: 2"));

        ConversionResult result = service.convert("2", 2, 10);

        verify(translator).translate("2", 2, 10);

        assertThat(result.isSuccess()).isFalse();
        assertThat(result.getErrorMessage()).contains("недопустимые символы");
    }

    @Test
    void returnsFailureWhenTranslatorThrowsIllegalArgumentException() {
        when(translator.translate("10", 1, 10))
                .thenThrow(new IllegalArgumentException("Основание должно быть в диапазоне 2-16"));

        ConversionResult result = service.convert("10", 1, 10);

        verify(translator).translate("10", 1, 10);

        assertThat(result.isSuccess()).isFalse();
        assertThat(result.getErrorMessage()).contains("2-16");
    }
}
