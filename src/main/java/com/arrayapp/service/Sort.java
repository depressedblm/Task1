package com.arrayapp.service;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.Calculation;

public class Sort implements SortOperations {

    @Override
    public int[] sortByBubble(IntArray intArray) throws Calculation {
        if (intArray == null || intArray.getLength() == 0) {
            throw new Calculation("Массив пуст или null");
        }

        int[] result = intArray.getArray();
        int n = result.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (result[j] > result[j + 1]) {
                    int temp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = temp;
                }
            }
        }

        return result;
    }

    @Override
    public int[] sortByInsertion(IntArray intArray) throws Calculation {
        if (intArray == null || intArray.getLength() == 0) {
            throw new Calculation("Массив пуст или null");
        }

        int[] result = intArray.getArray();
        int n = result.length;

        for (int i = 1; i < n; i++) {
            int key = result[i];
            int j = i - 1;

            while (j >= 0 && result[j] > key) {
                result[j + 1] = result[j];
                j = j - 1;
            }

            result[j + 1] = key;
        }

        return result;
    }
}