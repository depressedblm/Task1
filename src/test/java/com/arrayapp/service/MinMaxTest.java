package com.arrayapp.service;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.ArrayException;
import com.arrayapp.exception.Calculation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MinMaxTest {

    @Test
    void testFindMin() throws ArrayException, Calculation {
        // given
        int[] testData = {5, 2, 8, 1, 9};
        IntArray intArray = IntArray.create(testData);
        MinMax minMax = new MinMax();

        // when
        int result = minMax.findMin(intArray);

        // then
        assertEquals(1, result);
    }

    @Test
    void testFindMax() throws ArrayException, Calculation {
        // given
        int[] testData = {5, 2, 8, 1, 9};
        IntArray intArray = IntArray.create(testData);
        MinMax minMax = new MinMax();

        // when
        int result = minMax.findMax(intArray);

        // then
        assertEquals(9, result);
    }

    @Test
    void testFindMinWithNegativeNumbers() throws ArrayException, Calculation {
        // given
        int[] testData = {-5, 10, -20, 3};
        IntArray intArray = IntArray.create(testData);
        MinMax minMax = new MinMax();

        // when
        int result = minMax.findMin(intArray);

        // then
        assertEquals(-20, result);
    }

    @Test
    void testFindMinWithNullArray() {
        // given
        MinMax minMax = new MinMax();

        // when & then
        assertThrows(Calculation.class, () -> minMax.findMin(null));
    }
}