package com.arrayapp.validation;

import com.arrayapp.exception.Validation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DataParserTest {

    @Test
    void testParseValidData() throws Validation {
        // given
        String testData = "1, 2, 3";

        // when
        int[] result = DataParser.parseAndValidate(testData);

        // then
        assertArrayEquals(new int[]{1, 2, 3}, result);
    }

    @Test
    void testParseWithSemicolon() throws Validation {
        // given
        String testData = "1; 2; 3";

        // when
        int[] result = DataParser.parseAndValidate(testData);

        // then
        assertArrayEquals(new int[]{1, 2, 3}, result);
    }

    @Test
    void testParseWithNegativeNumbers() throws Validation {
        // given
        String testData = "-5, 10, -3";

        // when
        int[] result = DataParser.parseAndValidate(testData);

        // then
        assertArrayEquals(new int[]{-5, 10, -3}, result);
    }

    @Test
    void testParseInvalidData() {
        // given
        String testData = "1, 2, abc";

        // when & then
        assertThrows(Validation.class, () -> DataParser.parseAndValidate(testData));
    }

    @Test
    void testParseEmptyString() {
        // given
        String testData = "";

        // when & then
        assertThrows(Validation.class, () -> DataParser.parseAndValidate(testData));
    }

    @Test
    void testParseNullString() {
        // given
        String testData = null;

        // when & then
        assertThrows(Validation.class, () -> DataParser.parseAndValidate(testData));
    }
}