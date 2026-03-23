package com.arrayapp.service;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.Calculation;

public class Sum implements SumOperations {

    @Override
    public long calculateSum(IntArray intArray) throws Calculation {
        if (intArray == null || intArray.getLength() == 0) {
            throw new Calculation("Массив пуст или null");
        }

        long sum = 0;

        for (int i = 0; i < intArray.getLength(); i++) {
            sum += intArray.getElement(i);
        }

        return sum;
    }
}