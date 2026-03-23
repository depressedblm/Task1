package com.arrayapp.service;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.Calculation;

public interface SumOperations {
    long calculateSum(IntArray intArray) throws Calculation;
}