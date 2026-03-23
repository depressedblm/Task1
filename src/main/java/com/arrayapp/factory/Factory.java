package com.arrayapp.factory;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.ArrayException;
import com.arrayapp.validation.DataParser;

public class Factory {

    public static IntArray createFromArray(int[] array) throws ArrayException {
        return IntArray.create(array);
    }

    public static IntArray createFromString(String data) throws ArrayException, com.arrayapp.exception.Validation {
        int[] array = DataParser.parseAndValidate(data);
        return IntArray.create(array);
    }
}