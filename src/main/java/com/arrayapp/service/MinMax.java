package com.arrayapp.service;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.Calculation;

public class MinMax implements MinMaxOperations {

    @Override
    public int findMin(IntArray intArray) throws Calculation {
        if (intArray == null || intArray.getLength() == 0) {
            throw new Calculation("Массив пуст или null");
        }

        int min = intArray.getElement(0);

        for (int i = 1; i < intArray.getLength(); i++) {
            int current = intArray.getElement(i);
            if (current < min) {
                min = current;
            }
        }

        return min;
    }

    @Override
    public int findMax(IntArray intArray) throws Calculation {
        if (intArray == null || intArray.getLength() == 0) {
            throw new Calculation("Массив пуст или null");
        }

        int max = intArray.getElement(0);

        for (int i = 1; i < intArray.getLength(); i++) {
            int current = intArray.getElement(i);
            if (current > max) {
                max = current;
            }
        }

        return max;
    }
}