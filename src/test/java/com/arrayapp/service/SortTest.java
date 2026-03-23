package com.arrayapp.service;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.ArrayException;
import com.arrayapp.exception.Calculation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class SortTest {

    @Test
    void testSortByBubble() throws ArrayException, Calculation {
        // given
        int[] testData = {5, 2, 8, 1, 9};
        IntArray intArray = IntArray.create(testData);
        Sort sort = new Sort();
        int[] expected = {1, 2, 5, 8, 9};

        // when
        int[] result = sort.sortByBubble(intArray);

        // then
        assertArrayEquals(expected, result);
    }

    @Test
    void testSortByInsertion() throws ArrayException, Calculation {
        // given
        int[] testData = {5, 2, 8, 1, 9};
        IntArray intArray = IntArray.create(testData);
        Sort sort = new Sort();
        int[] expected = {1, 2, 5, 8, 9};

        // when
        int[] result = sort.sortByInsertion(intArray);

        // then
        assertArrayEquals(expected, result);
    }

    @Test
    void testSortWithNegativeNumbers() throws ArrayException, Calculation {
        // given
        int[] testData = {-5, 10, -1, 0};
        IntArray intArray = IntArray.create(testData);
        Sort sort = new Sort();
        int[] expected = {-5, -1, 0, 10};

        // when
        int[] result = sort.sortByBubble(intArray);

        // then
        assertArrayEquals(expected, result);
    }

    @Test
    void testSortAlreadySortedArray() throws ArrayException, Calculation {
        // given
        int[] testData = {1, 2, 3, 4, 5};
        IntArray intArray = IntArray.create(testData);
        Sort sort = new Sort();
        int[] expected = {1, 2, 3, 4, 5};

        // when
        int[] result = sort.sortByInsertion(intArray);

        // then
        assertArrayEquals(expected, result);
    }
}