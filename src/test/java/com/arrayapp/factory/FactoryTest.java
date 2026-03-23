package com.arrayapp.factory;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.ArrayException;
import com.arrayapp.exception.Validation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactoryTest {

    @Test
    void testCreateFromArray() throws ArrayException {
        // given
        int[] testData = {1, 2, 3};

        // when
        IntArray result = Factory.createFromArray(testData);

        // then
        assertNotNull(result);
        assertEquals(3, result.getLength());
    }

    @Test
    void testCreateFromNull() {
        // given
        int[] testData = null;

        // when & then
        assertThrows(ArrayException.class, () -> Factory.createFromArray(testData));
    }

    @Test
    void testCreateFromEmptyArray() {
        // given
        int[] testData = {};

        // when & then
        assertThrows(ArrayException.class, () -> Factory.createFromArray(testData));
    }

    @Test
    void testCreateFromString() throws ArrayException, Validation {
        // given
        String testData = "1, 2, 3";

        // when
        IntArray result = Factory.createFromString(testData);

        // then
        assertNotNull(result);
        assertEquals(3, result.getLength());
    }

    @Test
    void testCreateFromInvalidString() {
        // given
        String testData = "abc, 123";

        // when & then
        assertThrows(Validation.class, () -> Factory.createFromString(testData));
    }
}