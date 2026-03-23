package com.arrayapp.entity;

import com.arrayapp.exception.ArrayException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IntArrayTest {

    @Test
    void testCreateValidArray() throws ArrayException {
        // given
        int[] testData = {1, 2, 3};

        // when
        IntArray result = IntArray.create(testData);

        // then
        assertNotNull(result);
        assertEquals(3, result.getLength());
    }

    @Test
    void testCreateWithNull() {
        // given
        int[] testData = null;

        // when & then
        assertThrows(ArrayException.class, () -> IntArray.create(testData));
    }

    @Test
    void testCreateWithEmptyArray() {
        // given
        int[] testData = {};

        // when & then
        assertThrows(ArrayException.class, () -> IntArray.create(testData));
    }

    @Test
    void testGetArrayReturnsCopy() throws ArrayException {
        // given
        int[] testData = {1, 2, 3};
        IntArray intArray = IntArray.create(testData);

        // when
        int[] copy = intArray.getArray();
        copy[0] = 999;

        // then
        assertEquals(1, intArray.getElement(0));
    }

    @Test
    void testGetId() throws ArrayException {
        // given
        int[] testData = {1, 2, 3};

        // when
        IntArray intArray = IntArray.create(testData);

        // then
        assertTrue(intArray.getId() >= 0);
    }
}