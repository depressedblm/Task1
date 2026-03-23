package com.arrayapp.service;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.Calculation;

public interface SortOperations {
    int[] sortByBubble(IntArray intArray) throws Calculation;
    int[] sortByInsertion(IntArray intArray) throws Calculation;
}