package com.arrayapp.entity;

import java.util.Arrays;

public class IntArray {
    private final int id;
    private final String name;
    private int[] array;

    public IntArray(int id, String name, int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        this.id = id;
        this.name = name;
        this.array = Arrays.copyOf(array, array.length);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int[] getArray() {
        return Arrays.copyOf(array, array.length);
    }

    public void setArray(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        this.array = Arrays.copyOf(array, array.length);
    }

    public int size() {
        return array.length;
    }

    public int get(int index) {
        return array[index];
    }

    public void set(int index, int value) {
        array[index] = value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        IntArray that = (IntArray) obj;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "IntArray{id=" + id + ", name='" + name + "', array=" + Arrays.toString(array) + "}";
    }
}