package com.example.app;

import com.example.core.Translator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConverterService {

    private static final Logger logger = LoggerFactory.getLogger(ConverterService.class);
    private final Translator translator;

    public ConverterService(Translator translator) {
        this.translator = translator;
    }

    public ConversionResult convert(String number, int fromBase, int toBase) {
        logger.info("Converting {} from base {} to base {}", number, fromBase, toBase);
        try {
            String result = translator.translate(number, fromBase, toBase);
            return ConversionResult.success(number, fromBase, toBase, result);
        } catch (NumberFormatException e) {
            logger.warn("Invalid number format: {}", e.getMessage());
            return ConversionResult.failure(
                    number, fromBase, toBase, "Число содержит недопустимые символы для основания " + fromBase);
        } catch (IllegalArgumentException e) {
            logger.warn("Invalid base: {}", e.getMessage());
            return ConversionResult.failure(number, fromBase, toBase, e.getMessage());
        }
    }
}
