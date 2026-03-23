package com.arrayapp.service;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.Calculation;

public interface MinMaxOperations {
    int findMin(IntArray intArray) throws Calculation;
    int findMax(IntArray intArray) throws Calculation;
}