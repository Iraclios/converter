package com.example.app;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ConversionResultTest {

    @Test
    void successResultHasCorrectFields() {
        ConversionResult r = ConversionResult.success("FF", 16, 10, "255");

        assertThat(r.isSuccess()).isTrue();
        assertThat(r.getInputNumber()).isEqualTo("FF");
        assertThat(r.getFromBase()).isEqualTo(16);
        assertThat(r.getToBase()).isEqualTo(10);
        assertThat(r.getResult()).isEqualTo("255");
        assertThat(r.getErrorMessage()).isNull();
    }

    @Test
    void failureResultHasCorrectFields() {
        ConversionResult r = ConversionResult.failure("Z", 16, 10, "Недопустимый символ");

        assertThat(r.isSuccess()).isFalse();
        assertThat(r.getResult()).isNull();
        assertThat(r.getErrorMessage()).isEqualTo("Недопустимый символ");
    }

    @Test
    void toStringOnSuccess() {
        ConversionResult r = ConversionResult.success("FF", 16, 10, "255");
        assertThat(r.toString()).contains("FF").contains("255").contains("16").contains("10");
    }

    @Test
    void toStringOnFailure() {
        ConversionResult r = ConversionResult.failure("Z", 16, 10, "Недопустимый символ");
        assertThat(r.toString()).contains("Ошибка").contains("Недопустимый символ");
    }
}
