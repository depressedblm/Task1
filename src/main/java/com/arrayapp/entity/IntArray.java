package com.arrayapp.entity;

import com.arrayapp.exception.ArrayException;

public class IntArray {

    private final int[] array;
    private final int id;
    private static int idCounter = 0;

    // Приватный конструктор для Factory
    private IntArray(int[] array, int id) {
        this.array = array;
        this.id = id;
    }

    public static IntArray create(int[] array) throws ArrayException {
        if (array == null) {
            throw new ArrayException("Массив не может быть null");
        }

        if (array.length == 0) {
            throw new ArrayException("Массив не может быть пустым");
        }

        int id = idCounter++;
        return new IntArray(array, id);
    }

    public int[] getArray() {
        int[] copy = new int[array.length];
        System.arraycopy(array, 0, copy, 0, array.length);
        return copy;
    }

    public int getId() {
        return id;
    }

    public int getLength() {
        return array.length;
    }

    public int getElement(int index) {
        return array[index];
    }
}