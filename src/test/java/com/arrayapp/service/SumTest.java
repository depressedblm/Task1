package com.arrayapp.service;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.ArrayException;
import com.arrayapp.exception.Calculation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SumTest {

    @Test
    void testCalculateSum() throws ArrayException, Calculation {
        // given
        int[] testData = {1, 2, 3, 4, 5};
        IntArray intArray = IntArray.create(testData);
        Sum sum = new Sum();

        // when
        long result = sum.calculateSum(intArray);

        // then
        assertEquals(15, result);
    }

    @Test
    void testCalculateSumWithNegativeNumbers() throws ArrayException, Calculation {
        // given
        int[] testData = {-5, 10, -3};
        IntArray intArray = IntArray.create(testData);
        Sum sum = new Sum();

        // when
        long result = sum.calculateSum(intArray);

        // then
        assertEquals(2, result);
    }

    @Test
    void testCalculateSumWithSingleElement() throws ArrayException, Calculation {
        // given
        int[] testData = {42};
        IntArray intArray = IntArray.create(testData);
        Sum sum = new Sum();

        // when
        long result = sum.calculateSum(intArray);

        // then
        assertEquals(42, result);
    }
}